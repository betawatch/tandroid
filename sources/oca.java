// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oca {
    public static final oca a = new oca();
    public static final dj4 b;

    static {
        ry5 ry5Var = new ry5();
        ry5Var.a(nca.class, u80.a);
        ry5Var.a(tca.class, v80.a);
        ry5Var.a(b83.class, s80.a);
        ry5Var.a(ss.class, r80.a);
        ry5Var.a(yk.class, q80.a);
        ry5Var.a(zq8.class, t80.a);
        ry5Var.d = true;
        b = new dj4((Object) ry5Var, (byte) 10);
    }

    public static ss a(oj4 oj4Var) {
        oj4Var.a();
        Context context = oj4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        oj4Var.a();
        String str = oj4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        oj4Var.a();
        zq8 f = t4.f(context);
        oj4Var.a();
        return new ss(str, new yk(packageName, str2, valueOf, f, t4.c(context)));
    }
}
