// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bia {
    public static final bia a = new bia();
    public static final yd3 b;

    static {
        r36 r36Var = new r36();
        r36Var.a(aia.class, w90.a);
        r36Var.a(gia.class, x90.a);
        r36Var.a(t83.class, u90.a);
        r36Var.a(dt.class, t90.a);
        r36Var.a(el.class, s90.a);
        r36Var.a(yw8.class, v90.a);
        r36Var.d = true;
        b = new yd3((Object) r36Var, (byte) 21);
    }

    public static dt a(dn4 dn4Var) {
        dn4Var.a();
        Context context = dn4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        dn4Var.a();
        String str = dn4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        dn4Var.a();
        yw8 g = t4.g(context);
        dn4Var.a();
        return new dt(str, new el(packageName, str2, valueOf, g, t4.d(context)));
    }
}
