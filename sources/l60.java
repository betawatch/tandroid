// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class l60 implements wv7 {
    public static final l60 a = new l60();
    public static final kd4 b = kd4.c("requestTimeMs");
    public static final kd4 c = kd4.c("requestUptimeMs");
    public static final kd4 d = kd4.c("clientInfo");
    public static final kd4 e = kd4.c("logSource");
    public static final kd4 f = kd4.c("logSourceName");
    public static final kd4 g = kd4.c("logEvent");
    public static final kd4 h = kd4.c("qosTier");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        ei6 ei6Var = (ei6) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.g(b, ((ab0) ei6Var).a);
        ab0 ab0Var = (ab0) ei6Var;
        xv7Var.g(c, ab0Var.b);
        xv7Var.a(d, ab0Var.c);
        xv7Var.a(e, ab0Var.d);
        xv7Var.a(f, ab0Var.e);
        xv7Var.a(g, ab0Var.f);
        xv7Var.a(h, x39.a);
    }
}
