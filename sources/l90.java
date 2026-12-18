// default package

import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l90 implements j58 {
    public static final l90 a = new l90();
    public static final fi4 b = fi4.c("appId");
    public static final fi4 c = fi4.c("deviceModel");
    public static final fi4 d = fi4.c("sessionSdkVersion");
    public static final fi4 e = fi4.c("osVersion");
    public static final fi4 f = fi4.c("logEnvironment");
    public static final fi4 g = fi4.c("androidAppInfo");

    @Override // g94
    public final void a(Object obj, Object obj2) {
        ss ssVar = (ss) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, ssVar.a);
        k58Var.a(c, Build.MODEL);
        k58Var.a(d, "3.0.8");
        k58Var.a(e, Build.VERSION.RELEASE);
        k58Var.a(f, bq6.b);
        k58Var.a(g, ssVar.b);
    }
}
