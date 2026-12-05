// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pga {
    public static final pga a = new pga();
    public static final yi4 b;

    static {
        b16 b16Var = new b16();
        b16Var.a(oga.class, s80.a);
        b16Var.a(uga.class, t80.a);
        b16Var.a(s83.class, q80.a);
        b16Var.a(fs.class, p80.a);
        b16Var.a(gk.class, o80.a);
        b16Var.a(dv8.class, r80.a);
        b16Var.d = true;
        b = new yi4((Object) b16Var, (byte) 12);
    }

    public static fs a(ml4 ml4Var) {
        ml4Var.a();
        Context context = ml4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        ml4Var.a();
        String str = ml4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        ml4Var.a();
        dv8 f = t4.f(context);
        ml4Var.a();
        return new fs(str, new gk(packageName, str2, valueOf, f, t4.c(context)));
    }
}
