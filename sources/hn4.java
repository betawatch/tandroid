// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hn4 {
    public static jb3 a(sha shaVar, kx8 kx8Var, oz2 oz2Var, qv4 qv4Var) {
        x54 x54Var = x54.a;
        byte b = 3;
        qz2 qz2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new jb3(new bh4(shaVar, new gb3(oz2Var, (byte) 1), qv4Var), fo2.a(new uj1(x54Var, qz2Var, b)), kx8Var, oz2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new jb3(new bh4(shaVar, zg4.c, qv4Var), fo2.a(new uj1(x54Var, qz2Var, b)), kx8Var, oz2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && dy5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                vg.f(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                vg.f(parentFile, "Failed to create directory: ");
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
