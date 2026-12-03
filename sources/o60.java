// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o60 implements wv7 {
    public static final o60 a = new o60();
    public static final kd4 b = kd4.c("pid");
    public static final kd4 c = kd4.c("processName");
    public static final kd4 d = kd4.c("reasonCode");
    public static final kd4 e = kd4.c("importance");
    public static final kd4 f = kd4.c("pss");
    public static final kd4 g = kd4.c("rss");
    public static final kd4 h = kd4.c("timestamp");
    public static final kd4 i = kd4.c("traceFile");
    public static final kd4 j = kd4.c("buildIdMappingForArch");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        y03 y03Var = (y03) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.e(b, ((c90) y03Var).a);
        c90 c90Var = (c90) y03Var;
        xv7Var.a(c, c90Var.b);
        xv7Var.e(d, c90Var.c);
        xv7Var.e(e, c90Var.d);
        xv7Var.g(f, c90Var.e);
        xv7Var.g(g, c90Var.f);
        xv7Var.g(h, c90Var.g);
        xv7Var.a(i, c90Var.h);
        xv7Var.a(j, c90Var.i);
    }
}
