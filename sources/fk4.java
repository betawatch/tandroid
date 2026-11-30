// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fk4 {
    public static x83 a(fba fbaVar, r29 r29Var, gx2 gx2Var, ps4 ps4Var) {
        g34 g34Var = g34.a;
        byte b = 3;
        ix2 ix2Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new x83(new xd4(fbaVar, new u83(gx2Var, (byte) 1), ps4Var), cm2.a(new ki1(g34Var, ix2Var, b)), r29Var, gx2Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new x83(new xd4(fbaVar, vd4.c, ps4Var), cm2.a(new ki1(g34Var, ix2Var, b)), r29Var, gx2Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && us5.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                ag.e(parentFile, "Failed to delete conflicting file: ");
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                ag.e(parentFile, "Failed to create directory: ");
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
