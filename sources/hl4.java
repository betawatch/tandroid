// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class hl4 {
    public static u93 a(qda qdaVar, bc9 bc9Var, by2 by2Var, qt4 qt4Var) {
        f44 f44Var = f44.a;
        byte b = 3;
        dy2 dy2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new u93(new ye4(qdaVar, new r93(by2Var, (byte) 1), qt4Var), wm2.a(new wi1(f44Var, dy2Var, b)), bc9Var, by2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new u93(new ye4(qdaVar, we4.c, qt4Var), wm2.a(new wi1(f44Var, dy2Var, b)), bc9Var, by2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && uu5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                ag.f(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                ag.f(parentFile, "Failed to create directory: ");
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
