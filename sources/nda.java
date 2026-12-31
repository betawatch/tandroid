// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nda {
    public static final nda a = new nda();
    public static final bn3 b;

    static {
        h06 h06Var = new h06();
        h06Var.a(mda.class, r90.a);
        h06Var.a(sda.class, s90.a);
        h06Var.a(f73.class, p90.a);
        h06Var.a(ft.class, o90.a);
        h06Var.a(gl.class, n90.a);
        h06Var.a(pt8.class, q90.a);
        h06Var.d = true;
        b = new bn3((Object) h06Var, (byte) 14);
    }

    public static ft a(rk4 rk4Var) {
        rk4Var.a();
        Context context = rk4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        rk4Var.a();
        String str = rk4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        rk4Var.a();
        pt8 g = v4.g(context);
        rk4Var.a();
        return new ft(str, new gl(packageName, str2, valueOf, g, v4.d(context)));
    }
}
