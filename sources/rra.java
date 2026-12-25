// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rra {
    public static final rra a = new rra();
    public static final ci3 b;

    static {
        t96 t96Var = new t96();
        t96Var.c(qra.class, oa0.a);
        t96Var.c(wra.class, pa0.a);
        t96Var.c(wb3.class, ma0.a);
        t96Var.c(tt.class, la0.a);
        t96Var.c(tl.class, ka0.a);
        t96Var.c(s49.class, na0.a);
        t96Var.d = true;
        b = new ci3(t96Var);
    }

    public static tt a(fr4 fr4Var) {
        fr4Var.a();
        Context context = fr4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        fr4Var.a();
        String str = fr4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        fr4Var.a();
        s49 f = t4.f(context);
        fr4Var.a();
        return new tt(str, new tl(packageName, str2, valueOf, f, t4.c(context)));
    }
}
