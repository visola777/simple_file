import java.nio.file.*;

public class FileBackup {
    public static void main(String[] args) throws Exception {
        Path src = Path.of("source.txt");
        Path dst = Path.of("backup.txt");
        Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Backup done");
    }
}
