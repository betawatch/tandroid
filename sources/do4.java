// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class do4 {
    public static pa3 a(sia siaVar, xa8 xa8Var, uy2 uy2Var, vw4 vw4Var) {
        d64 d64Var = d64.a;
        byte b = 3;
        wy2 wy2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new pa3(new wh4(siaVar, new ma3(uy2Var, (byte) 1), vw4Var), on2.a(new xj1(d64Var, wy2Var, b)), xa8Var, uy2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new pa3(new wh4(siaVar, uh4.c, vw4Var), on2.a(new xj1(d64Var, wy2Var, b)), xa8Var, uy2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && vy5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                jz.f(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                jz.f(parentFile, "Failed to create directory: ");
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
