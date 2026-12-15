// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dja {
    public static final dja a = new dja();
    public static final xl4 b;

    static {
        k36 k36Var = new k36();
        k36Var.a(cja.class, d90.a);
        k36Var.a(ija.class, e90.a);
        k36Var.a(o93.class, b90.a);
        k36Var.a(rs.class, a90.a);
        k36Var.a(sk.class, z80.a);
        k36Var.a(jx8.class, c90.a);
        k36Var.d = true;
        b = new xl4((Object) k36Var, (byte) 12);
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
        jx8 g = t4.g(context);
        jm4Var.a();
        return new rs(str, new sk(packageName, str2, valueOf, g, t4.d(context)));
    }
}
