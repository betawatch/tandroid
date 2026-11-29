// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nk4 {
    public static w93 a(lba lbaVar, ha9 ha9Var, dy2 dy2Var, us4 us4Var) {
        c44 c44Var = c44.a;
        byte b = 3;
        fy2 fy2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new w93(new ee4(lbaVar, new t93(dy2Var, (byte) 1), us4Var), an2.a(new ij1(c44Var, fy2Var, b)), ha9Var, dy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new w93(new ee4(lbaVar, ce4.c, us4Var), an2.a(new ij1(c44Var, fy2Var, b)), ha9Var, dy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && pt5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                bh.f(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                bh.f(parentFile, "Failed to create directory: ");
                return;
            }
            try {
                Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
            } catch (Exception e) {
                throw new IOException("Failed to create directory: " + parentFile, e);
            }
        }
    }
}
