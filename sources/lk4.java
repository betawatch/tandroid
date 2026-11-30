// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lk4 {
    public static a93 a(lca lcaVar, eb9 eb9Var, ix2 ix2Var, us4 us4Var) {
        j34 j34Var = j34.a;
        byte b = 3;
        kx2 kx2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new a93(new de4(lcaVar, new x83(ix2Var, (byte) 1), us4Var), dm2.a(new ki1(j34Var, kx2Var, b)), eb9Var, ix2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new a93(new de4(lcaVar, be4.c, us4Var), dm2.a(new ki1(j34Var, kx2Var, b)), eb9Var, ix2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && xt5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                bg.f(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                bg.f(parentFile, "Failed to create directory: ");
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
