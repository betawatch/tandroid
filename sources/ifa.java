// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ifa {
    public static final ifa a = new ifa();
    public static final co4 b;

    static {
        r06 r06Var = new r06();
        r06Var.a(hfa.class, r80.a);
        r06Var.a(nfa.class, s80.a);
        r06Var.a(s83.class, p80.a);
        r06Var.a(es.class, o80.a);
        r06Var.a(fk.class, n80.a);
        r06Var.a(ut8.class, q80.a);
        r06Var.d = true;
        b = new co4((Object) r06Var, (byte) 10);
    }

    public static es a(cl4 cl4Var) {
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
        return new es(str, new fk(packageName, str2, valueOf, f, t4.c(context)));
    }
}
