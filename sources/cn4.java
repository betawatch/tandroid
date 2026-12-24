// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cn4 {
    public static eb3 a(rja rjaVar, wh8 wh8Var, lz2 lz2Var, yv4 yv4Var) {
        w54 w54Var = w54.a;
        byte b = 3;
        nz2 nz2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new eb3(new zg4(rjaVar, new bb3(lz2Var, (byte) 1), yv4Var), do2.a(new rj1(w54Var, nz2Var, b)), wh8Var, lz2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new eb3(new zg4(rjaVar, xg4.c, yv4Var), do2.a(new rj1(w54Var, nz2Var, b)), wh8Var, lz2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && ry5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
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
