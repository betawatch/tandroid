// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ara {
    public static final ara a = new ara();
    public static final ah3 b;

    static {
        o86 o86Var = new o86();
        o86Var.a(zqa.class, o90.a);
        o86Var.a(fra.class, p90.a);
        o86Var.a(ua3.class, m90.a);
        o86Var.a(ss.class, l90.a);
        o86Var.a(tk.class, k90.a);
        o86Var.a(c49.class, n90.a);
        o86Var.d = true;
        b = new ah3(o86Var);
    }

    public static ss a(aq4 aq4Var) {
        aq4Var.a();
        Context context = aq4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        aq4Var.a();
        String str = aq4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        aq4Var.a();
        c49 g = t4.g(context);
        aq4Var.a();
        return new ss(str, new tk(packageName, str2, valueOf, g, t4.d(context)));
    }
}
