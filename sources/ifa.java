// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ifa {
    public static final ifa a = new ifa();
    public static final do4 b;

    static {
        s06 s06Var = new s06();
        s06Var.a(hfa.class, s80.a);
        s06Var.a(nfa.class, t80.a);
        s06Var.a(t83.class, q80.a);
        s06Var.a(fs.class, p80.a);
        s06Var.a(gk.class, o80.a);
        s06Var.a(ut8.class, r80.a);
        s06Var.d = true;
        b = new do4((Object) s06Var, (byte) 10);
    }

    public static fs a(cl4 cl4Var) {
        cl4Var.a();
        Context context = cl4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        cl4Var.a();
        String str = cl4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        cl4Var.a();
        ut8 f = t4.f(context);
        cl4Var.a();
        return new fs(str, new gk(packageName, str2, valueOf, f, t4.c(context)));
    }
}
