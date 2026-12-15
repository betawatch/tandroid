// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fn4 {
    public static jb3 a(pha phaVar, hx8 hx8Var, oz2 oz2Var, ov4 ov4Var) {
        v54 v54Var = v54.a;
        byte b = 3;
        qz2 qz2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new jb3(new zg4(phaVar, new gb3(oz2Var, (byte) 1), ov4Var), fo2.a(new uj1(v54Var, qz2Var, b)), hx8Var, oz2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new jb3(new zg4(phaVar, xg4.c, ov4Var), fo2.a(new uj1(v54Var, qz2Var, b)), hx8Var, oz2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && by5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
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
