// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bm4 {
    public static na3 a(eea eeaVar, fw8 fw8Var, uy2 uy2Var, ju4 ju4Var) {
        a54 a54Var = a54.a;
        byte b = 3;
        wy2 wy2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new na3(new tf4(eeaVar, new ka3(uy2Var, (byte) 1), ju4Var), kn2.a(new jj1(a54Var, wy2Var, b)), fw8Var, uy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new na3(new tf4(eeaVar, rf4.c, ju4Var), kn2.a(new jj1(a54Var, wy2Var, b)), fw8Var, uy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && ov5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                ig.f(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                ig.f(parentFile, "Failed to create directory: ");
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
