// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class oda {
    public static final oda a = new oda();
    public static final bj4 b;

    static {
        zy5 zy5Var = new zy5();
        zy5Var.a(nda.class, u70.a);
        zy5Var.a(tda.class, v70.a);
        zy5Var.a(f73.class, s70.a);
        zy5Var.a(sr.class, r70.a);
        zy5Var.a(yj.class, q70.a);
        zy5Var.a(as8.class, t70.a);
        zy5Var.d = true;
        b = new bj4((Object) zy5Var, (byte) 10);
    }

    public static sr a(mj4 mj4Var) {
        mj4Var.a();
        Context context = mj4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        mj4Var.a();
        String str = mj4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        mj4Var.a();
        as8 f = t4.f(context);
        mj4Var.a();
        return new sr(str, new yj(packageName, str2, valueOf, f, t4.c(context)));
    }
}
