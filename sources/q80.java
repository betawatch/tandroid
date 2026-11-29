// default package

import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q80 implements et7 {
    public static final q80 a = new q80();
    public static final vb4 b = vb4.c("packageName");
    public static final vb4 c = vb4.c("versionName");
    public static final vb4 d = vb4.c("appBuildVersion");
    public static final vb4 e = vb4.c("deviceManufacturer");
    public static final vb4 f = vb4.c("currentProcessDetails");
    public static final vb4 g = vb4.c("appProcessDetails");

    @Override // q44
    public final void a(Object obj, Object obj2) {
        yk ykVar = (yk) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ykVar.a);
        ft7Var.a(c, ykVar.b);
        ft7Var.a(d, ykVar.c);
        ft7Var.a(e, Build.MANUFACTURER);
        ft7Var.a(f, ykVar.d);
        ft7Var.a(g, ykVar.e);
    }
}
