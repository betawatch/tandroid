// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kra {
    public static final kra a = new kra();
    public static final al3 b;

    static {
        m96 m96Var = new m96();
        m96Var.c(jra.class, ma0.a);
        m96Var.c(pra.class, na0.a);
        m96Var.c(pb3.class, ka0.a);
        m96Var.c(rt.class, ja0.a);
        m96Var.c(rl.class, ia0.a);
        m96Var.c(n49.class, la0.a);
        m96Var.d = true;
        b = new al3((Object) m96Var, (byte) 14);
    }

    public static rt a(xq4 xq4Var) {
        xq4Var.a();
        Context context = xq4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        xq4Var.a();
        String str = xq4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        xq4Var.a();
        n49 f = t4.f(context);
        xq4Var.a();
        return new rt(str, new rl(packageName, str2, valueOf, f, t4.c(context)));
    }
}
