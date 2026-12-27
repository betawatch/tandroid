// default package

import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ja0 implements t68 {
    public static final ja0 a = new ja0();
    public static final cj4 b = cj4.c("appId");
    public static final cj4 c = cj4.c("deviceModel");
    public static final cj4 d = cj4.c("sessionSdkVersion");
    public static final cj4 e = cj4.c("osVersion");
    public static final cj4 f = cj4.c("logEnvironment");
    public static final cj4 g = cj4.c("androidAppInfo");

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        rt rtVar = (rt) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, rtVar.a);
        u68Var.a(c, Build.MODEL);
        u68Var.a(d, "3.0.8");
        u68Var.a(e, Build.VERSION.RELEASE);
        u68Var.a(f, dr6.b);
        u68Var.a(g, rtVar.b);
    }
}
