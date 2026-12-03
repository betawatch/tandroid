// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class cm4 {
    public static na3 a(fea feaVar, gw8 gw8Var, uy2 uy2Var, ku4 ku4Var) {
        a54 a54Var = a54.a;
        byte b = 3;
        wy2 wy2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new na3(new uf4(feaVar, new ka3(uy2Var, (byte) 1), ku4Var), kn2.a(new jj1(a54Var, wy2Var, b)), gw8Var, uy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new na3(new uf4(feaVar, sf4.c, ku4Var), kn2.a(new jj1(a54Var, wy2Var, b)), gw8Var, uy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && pv5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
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
