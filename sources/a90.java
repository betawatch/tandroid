// default package

import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a90 implements cz7 {
    public static final a90 a = new a90();
    public static final pe4 b = pe4.c("appId");
    public static final pe4 c = pe4.c("deviceModel");
    public static final pe4 d = pe4.c("sessionSdkVersion");
    public static final pe4 e = pe4.c("osVersion");
    public static final pe4 f = pe4.c("logEnvironment");
    public static final pe4 g = pe4.c("androidAppInfo");

    @Override // j64
    public final void a(Object obj, Object obj2) {
        rs rsVar = (rs) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, rsVar.a);
        dz7Var.a(c, Build.MODEL);
        dz7Var.a(d, "3.0.8");
        dz7Var.a(e, Build.VERSION.RELEASE);
        dz7Var.a(f, rk6.b);
        dz7Var.a(g, rsVar.b);
    }
}
