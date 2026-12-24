// default package

import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class la0 implements y68 {
    public static final la0 a = new la0();
    public static final jj4 b = jj4.c("appId");
    public static final jj4 c = jj4.c("deviceModel");
    public static final jj4 d = jj4.c("sessionSdkVersion");
    public static final jj4 e = jj4.c("osVersion");
    public static final jj4 f = jj4.c("logEnvironment");
    public static final jj4 g = jj4.c("androidAppInfo");

    @Override // na4
    public final void a(Object obj, Object obj2) {
        tt ttVar = (tt) obj;
        z68 z68Var = (z68) obj2;
        z68Var.a(b, ttVar.a);
        z68Var.a(c, Build.MODEL);
        z68Var.a(d, "3.0.8");
        z68Var.a(e, Build.VERSION.RELEASE);
        z68Var.a(f, kr6.b);
        z68Var.a(g, ttVar.b);
    }
}
