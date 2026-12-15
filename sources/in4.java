// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class in4 {
    public static jb3 a(vha vhaVar, nx8 nx8Var, oz2 oz2Var, tv4 tv4Var) {
        y54 y54Var = y54.a;
        byte b = 3;
        qz2 qz2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new jb3(new ch4(vhaVar, new gb3(oz2Var, (byte) 1), tv4Var), fo2.a(new uj1(y54Var, qz2Var, b)), nx8Var, oz2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new jb3(new ch4(vhaVar, ah4.c, tv4Var), fo2.a(new uj1(y54Var, qz2Var, b)), nx8Var, oz2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && gy5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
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
