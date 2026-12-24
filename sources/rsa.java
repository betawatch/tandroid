// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rsa {
    public static final rsa a = new rsa();
    public static final ei3 b;

    static {
        w96 w96Var = new w96();
        w96Var.c(qsa.class, oa0.a);
        w96Var.c(wsa.class, pa0.a);
        w96Var.c(yb3.class, ma0.a);
        w96Var.c(tt.class, la0.a);
        w96Var.c(tl.class, ka0.a);
        w96Var.c(r59.class, na0.a);
        w96Var.d = true;
        b = new ei3(w96Var);
    }

    public static tt a(hr4 hr4Var) {
        hr4Var.a();
        Context context = hr4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        hr4Var.a();
        String str = hr4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        hr4Var.a();
        r59 f = t4.f(context);
        hr4Var.a();
        return new tt(str, new tl(packageName, str2, valueOf, f, t4.c(context)));
    }
}
