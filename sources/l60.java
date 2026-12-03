// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class l60 implements xv7 {
    public static final l60 a = new l60();
    public static final ld4 b = ld4.c("requestTimeMs");
    public static final ld4 c = ld4.c("requestUptimeMs");
    public static final ld4 d = ld4.c("clientInfo");
    public static final ld4 e = ld4.c("logSource");
    public static final ld4 f = ld4.c("logSourceName");
    public static final ld4 g = ld4.c("logEvent");
    public static final ld4 h = ld4.c("qosTier");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        fi6 fi6Var = (fi6) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((ab0) fi6Var).a);
        ab0 ab0Var = (ab0) fi6Var;
        yv7Var.g(c, ab0Var.b);
        yv7Var.a(d, ab0Var.c);
        yv7Var.a(e, ab0Var.d);
        yv7Var.a(f, ab0Var.e);
        yv7Var.a(g, ab0Var.f);
        yv7Var.a(h, y39.a);
    }
}
