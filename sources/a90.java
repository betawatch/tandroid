// default package

import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a90 implements fz7 {
    public static final a90 a = new a90();
    public static final re4 b = re4.c("appId");
    public static final re4 c = re4.c("deviceModel");
    public static final re4 d = re4.c("sessionSdkVersion");
    public static final re4 e = re4.c("osVersion");
    public static final re4 f = re4.c("logEnvironment");
    public static final re4 g = re4.c("androidAppInfo");

    @Override // l64
    public final void a(Object obj, Object obj2) {
        rs rsVar = (rs) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, rsVar.a);
        gz7Var.a(c, Build.MODEL);
        gz7Var.a(d, "3.0.8");
        gz7Var.a(e, Build.VERSION.RELEASE);
        gz7Var.a(f, tk6.b);
        gz7Var.a(g, rsVar.b);
    }
}
