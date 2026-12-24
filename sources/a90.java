// default package

import android.os.Build;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class a90 implements m08 {
    public static final a90 a = new a90();
    public static final pe4 b = pe4.c("appId");
    public static final pe4 c = pe4.c("deviceModel");
    public static final pe4 d = pe4.c("sessionSdkVersion");
    public static final pe4 e = pe4.c("osVersion");
    public static final pe4 f = pe4.c("logEnvironment");
    public static final pe4 g = pe4.c("androidAppInfo");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        rs rsVar = (rs) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, rsVar.a);
        n08Var.a(c, Build.MODEL);
        n08Var.a(d, "3.0.8");
        n08Var.a(e, Build.VERSION.RELEASE);
        n08Var.a(f, il6.b);
        n08Var.a(g, rsVar.b);
    }
}
