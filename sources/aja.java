// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class aja {
    public static final aja a = new aja();
    public static final wl4 b;

    static {
        h36 h36Var = new h36();
        h36Var.a(zia.class, d90.a);
        h36Var.a(fja.class, e90.a);
        h36Var.a(o93.class, b90.a);
        h36Var.a(rs.class, a90.a);
        h36Var.a(sk.class, z80.a);
        h36Var.a(gx8.class, c90.a);
        h36Var.d = true;
        b = new wl4((Object) h36Var, (byte) 12);
    }

    public static rs a(im4 im4Var) {
        im4Var.a();
        Context context = im4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        im4Var.a();
        String str = im4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        im4Var.a();
        gx8 g = t4.g(context);
        im4Var.a();
        return new rs(str, new sk(packageName, str2, valueOf, g, t4.d(context)));
    }
}
