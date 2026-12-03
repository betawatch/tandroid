// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hfa {
    public static final hfa a = new hfa();
    public static final bo4 b;

    static {
        q06 q06Var = new q06();
        q06Var.a(gfa.class, r80.a);
        q06Var.a(mfa.class, s80.a);
        q06Var.a(s83.class, p80.a);
        q06Var.a(es.class, o80.a);
        q06Var.a(fk.class, n80.a);
        q06Var.a(tt8.class, q80.a);
        q06Var.d = true;
        b = new bo4((Object) q06Var, (byte) 10);
    }

    public static es a(bl4 bl4Var) {
        bl4Var.a();
        Context context = bl4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        bl4Var.a();
        String str = bl4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        bl4Var.a();
        tt8 f = t4.f(context);
        bl4Var.a();
        return new es(str, new fk(packageName, str2, valueOf, f, t4.c(context)));
    }
}
