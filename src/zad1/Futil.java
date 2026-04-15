package zad1;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

public class Futil {
    public static void processDir(String dirName, String resultFileName) {

        Path start = Paths.get(dirName);
        System.out.println(start);
        List<Path> pathList = new ArrayList<>();
        try {


        Files.walkFileTree(start,new SimpleFileVisitor<>(){
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {

                if(file.getFileName().toString().endsWith(".txt")){
                    pathList.add(file);
                }
                return FileVisitResult.CONTINUE;
            }
        });}
        catch (Exception e) {
            e.printStackTrace();
        }
        Charset cp1250 = Charset.forName("Cp1250");
        Charset utf8 = StandardCharsets.UTF_8;

        for(Path path : pathList){
            System.out.println(path.toString());

            FileChannel fc;
            try {
                fc= FileChannel.open(path, StandardOpenOption.READ);
            }catch (Exception e){
                throw new RuntimeException();
            }
            MappedByteBuffer byteBuffer;
            try {
                byteBuffer = fc.map(FileChannel.MapMode.READ_ONLY, 0, fc.size());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            CharBuffer charBuffer = cp1250.decode(byteBuffer);
            ByteBuffer outputBuffer = utf8.encode(charBuffer);

        }


    }
}
