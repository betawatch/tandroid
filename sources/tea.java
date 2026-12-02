// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tea {
    public static final tea a = new tea();
    public static final th4 b;

    static {
        wz5 wz5Var = new wz5();
        wz5Var.a(sea.class, e80.a);
        wz5Var.a(yea.class, f80.a);
        wz5Var.a(z73.class, c80.a);
        wz5Var.a(rr.class, b80.a);
        wz5Var.a(xj.class, a80.a);
        wz5Var.a(ft8.class, d80.a);
        wz5Var.d = true;
        b = new th4((Object) wz5Var, (byte) 12);
    }

    public static rr a(ik4 ik4Var) {
        ik4Var.a();
        Context context = ik4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        ik4Var.a();
        String str = ik4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        ik4Var.a();
        ft8 f = t4.f(context);
        ik4Var.a();
        return new rr(str, new xj(packageName, str2, valueOf, f, t4.c(context)));
    }
}
