// default package

import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ia0 implements f68 {
    public static final ia0 a = new ia0();
    public static final bj4 b = bj4.c("packageName");
    public static final bj4 c = bj4.c("versionName");
    public static final bj4 d = bj4.c("appBuildVersion");
    public static final bj4 e = bj4.c("deviceManufacturer");
    public static final bj4 f = bj4.c("currentProcessDetails");
    public static final bj4 g = bj4.c("appProcessDetails");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        rl rlVar = (rl) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, rlVar.a);
        g68Var.a(c, rlVar.b);
        g68Var.a(d, rlVar.c);
        g68Var.a(e, Build.MANUFACTURER);
        g68Var.a(f, rlVar.d);
        g68Var.a(g, rlVar.e);
    }
}
