// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class in4 {
    public static jb3 a(tha thaVar, lx8 lx8Var, oz2 oz2Var, rv4 rv4Var) {
        y54 y54Var = y54.a;
        byte b = 3;
        qz2 qz2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new jb3(new ch4(thaVar, new gb3(oz2Var, (byte) 1), rv4Var), fo2.a(new uj1(y54Var, qz2Var, b)), lx8Var, oz2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new jb3(new ch4(thaVar, ah4.c, rv4Var), fo2.a(new uj1(y54Var, qz2Var, b)), lx8Var, oz2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && ey5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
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
