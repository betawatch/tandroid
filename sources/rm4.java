// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rm4 {
    public static xa3 a(sga sgaVar, wl8 wl8Var, ez2 ez2Var, dv4 dv4Var) {
        j54 j54Var = j54.a;
        byte b = 3;
        gz2 gz2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new xa3(new mg4(sgaVar, new ua3(ez2Var, (byte) 1), dv4Var), tn2.a(new tj1(j54Var, gz2Var, b)), wl8Var, ez2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new xa3(new mg4(sgaVar, kg4.c, dv4Var), tn2.a(new tj1(j54Var, gz2Var, b)), wl8Var, ez2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && hx5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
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
