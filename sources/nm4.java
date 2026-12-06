// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nm4 {
    public static sa3 a(xfa xfaVar, n59 n59Var, zy2 zy2Var, yu4 yu4Var) {
        f54 f54Var = f54.a;
        byte b = 3;
        bz2 bz2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new sa3(new ig4(xfaVar, new pa3(zy2Var, (byte) 1), yu4Var), on2.a(new pj1(f54Var, bz2Var, b)), n59Var, zy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new sa3(new ig4(xfaVar, gg4.c, yu4Var), on2.a(new pj1(f54Var, bz2Var, b)), n59Var, zy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && dw5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                pg.e(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                pg.e(parentFile, "Failed to create directory: ");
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
