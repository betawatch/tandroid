// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nha {
    public static final nha a = new nha();
    public static final dd3 b;

    static {
        j26 j26Var = new j26();
        j26Var.a(mha.class, c90.a);
        j26Var.a(sha.class, d90.a);
        j26Var.a(a93.class, a90.a);
        j26Var.a(qs.class, z80.a);
        j26Var.a(rk.class, y80.a);
        j26Var.a(ew8.class, b90.a);
        j26Var.d = true;
        b = new dd3((Object) j26Var, (byte) 16);
    }

    public static qs a(sl4 sl4Var) {
        sl4Var.a();
        Context context = sl4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        sl4Var.a();
        String str = sl4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        sl4Var.a();
        ew8 g = t4.g(context);
        sl4Var.a();
        return new qs(str, new rk(packageName, str2, valueOf, g, t4.d(context)));
    }
}
