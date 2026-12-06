// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aha {
    public static final aha a = new aha();
    public static final kt4 b;

    static {
        g16 g16Var = new g16();
        g16Var.a(zga.class, x80.a);
        g16Var.a(fha.class, y80.a);
        g16Var.a(x83.class, v80.a);
        g16Var.a(ks.class, u80.a);
        g16Var.a(mk.class, t80.a);
        g16Var.a(iv8.class, w80.a);
        g16Var.d = true;
        b = new kt4((Object) g16Var, (byte) 8);
    }

    public static ks a(ol4 ol4Var) {
        ol4Var.a();
        Context context = ol4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        ol4Var.a();
        String str = ol4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        ol4Var.a();
        iv8 g = t4.g(context);
        ol4Var.a();
        return new ks(str, new mk(packageName, str2, valueOf, g, t4.d(context)));
    }
}
