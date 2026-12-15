// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bja {
    public static final bja a = new bja();
    public static final xl4 b;

    static {
        i36 i36Var = new i36();
        i36Var.a(aja.class, d90.a);
        i36Var.a(gja.class, e90.a);
        i36Var.a(o93.class, b90.a);
        i36Var.a(rs.class, a90.a);
        i36Var.a(sk.class, z80.a);
        i36Var.a(hx8.class, c90.a);
        i36Var.d = true;
        b = new xl4((Object) i36Var, (byte) 12);
    }

    public static rs a(jm4 jm4Var) {
        jm4Var.a();
        Context context = jm4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        jm4Var.a();
        String str = jm4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        jm4Var.a();
        hx8 g = t4.g(context);
        jm4Var.a();
        return new rs(str, new sk(packageName, str2, valueOf, g, t4.d(context)));
    }
}
