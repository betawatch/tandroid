// default package

import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ja0 implements f68 {
    public static final ja0 a = new ja0();
    public static final bj4 b = bj4.c("appId");
    public static final bj4 c = bj4.c("deviceModel");
    public static final bj4 d = bj4.c("sessionSdkVersion");
    public static final bj4 e = bj4.c("osVersion");
    public static final bj4 f = bj4.c("logEnvironment");
    public static final bj4 g = bj4.c("androidAppInfo");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        rt rtVar = (rt) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, rtVar.a);
        g68Var.a(c, Build.MODEL);
        g68Var.a(d, "3.0.8");
        g68Var.a(e, Build.VERSION.RELEASE);
        g68Var.a(f, br6.b);
        g68Var.a(g, rtVar.b);
    }
}
