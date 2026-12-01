// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sea {
    public static final sea a = new sea();
    public static final uh4 b;

    static {
        xz5 xz5Var = new xz5();
        xz5Var.a(rea.class, e80.a);
        xz5Var.a(xea.class, f80.a);
        xz5Var.a(z73.class, c80.a);
        xz5Var.a(rr.class, b80.a);
        xz5Var.a(xj.class, a80.a);
        xz5Var.a(et8.class, d80.a);
        xz5Var.d = true;
        b = new uh4((Object) xz5Var, (byte) 12);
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
        et8 f = t4.f(context);
        ik4Var.a();
        return new rr(str, new xj(packageName, str2, valueOf, f, t4.c(context)));
    }
}
