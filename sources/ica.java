// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ica {
    public static final ica a = new ica();
    public static final hk4 b;

    static {
        wx5 wx5Var = new wx5();
        wx5Var.a(hca.class, u70.a);
        wx5Var.a(nca.class, v70.a);
        wx5Var.a(c73.class, s70.a);
        wx5Var.a(sr.class, r70.a);
        wx5Var.a(xj.class, q70.a);
        wx5Var.a(sq8.class, t70.a);
        wx5Var.d = true;
        b = new hk4((Object) wx5Var, (byte) 10);
    }

    public static sr a(gj4 gj4Var) {
        gj4Var.a();
        Context context = gj4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        gj4Var.a();
        String str = gj4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        gj4Var.a();
        sq8 f = t4.f(context);
        gj4Var.a();
        return new sr(str, new xj(packageName, str2, valueOf, f, t4.c(context)));
    }
}
