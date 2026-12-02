// default package

import android.os.Build;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class b80 implements hv7 {
    public static final b80 a = new b80();
    public static final pc4 b = pc4.c("appId");
    public static final pc4 c = pc4.c("deviceModel");
    public static final pc4 d = pc4.c("sessionSdkVersion");
    public static final pc4 e = pc4.c("osVersion");
    public static final pc4 f = pc4.c("logEnvironment");
    public static final pc4 g = pc4.c("androidAppInfo");

    @Override // t44
    public final void a(Object obj, Object obj2) {
        rr rrVar = (rr) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, rrVar.a);
        iv7Var.a(c, Build.MODEL);
        iv7Var.a(d, "3.0.8");
        iv7Var.a(e, Build.VERSION.RELEASE);
        iv7Var.a(f, gh6.b);
        iv7Var.a(g, rrVar.b);
    }
}
