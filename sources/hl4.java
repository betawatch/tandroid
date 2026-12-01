// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hl4 {
    public static u93 a(pda pdaVar, ac9 ac9Var, by2 by2Var, rt4 rt4Var) {
        g44 g44Var = g44.a;
        byte b = 3;
        dy2 dy2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new u93(new ze4(pdaVar, new r93(by2Var, (byte) 1), rt4Var), wm2.a(new wi1(g44Var, dy2Var, b)), ac9Var, by2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new u93(new ze4(pdaVar, xe4.c, rt4Var), wm2.a(new wi1(g44Var, dy2Var, b)), ac9Var, by2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && vu5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                ag.g(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                ag.g(parentFile, "Failed to create directory: ");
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
