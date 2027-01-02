// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a9a {
    public static final a9a a = new a9a();
    public static final kg4 b;

    static {
        fy5 fy5Var = new fy5();
        fy5Var.a(z8a.class, q90.a);
        fy5Var.a(f9a.class, r90.a);
        fy5Var.a(b63.class, o90.a);
        fy5Var.a(ft.class, n90.a);
        fy5Var.a(gl.class, m90.a);
        fy5Var.a(mq8.class, p90.a);
        fy5Var.d = true;
        b = new kg4(fy5Var);
    }

    public static ft a(xi4 xi4Var) {
        xi4Var.a();
        Context context = xi4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        xi4Var.a();
        String str = xi4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        xi4Var.a();
        mq8 g = v4.g(context);
        xi4Var.a();
        return new ft(str, new gl(packageName, str2, valueOf, g, v4.d(context)));
    }
}
