// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jsa {
    public static final jsa a = new jsa();
    public static final bl3 b;

    static {
        o96 o96Var = new o96();
        o96Var.c(isa.class, ma0.a);
        o96Var.c(osa.class, na0.a);
        o96Var.c(qb3.class, ka0.a);
        o96Var.c(rt.class, ja0.a);
        o96Var.c(rl.class, ia0.a);
        o96Var.c(m59.class, la0.a);
        o96Var.d = true;
        b = new bl3((Object) o96Var, (byte) 14);
    }

    public static rt a(yq4 yq4Var) {
        yq4Var.a();
        Context context = yq4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        yq4Var.a();
        String str = yq4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        yq4Var.a();
        m59 f = t4.f(context);
        yq4Var.a();
        return new rt(str, new rl(packageName, str2, valueOf, f, t4.c(context)));
    }
}
