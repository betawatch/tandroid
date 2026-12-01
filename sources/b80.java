// default package

import android.os.Build;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
