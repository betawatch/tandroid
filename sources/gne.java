// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gne implements wv7 {
    public static final gne a = new gne();
    public static final kd4 b = new kd4("maxMs", z00.n(ttb.p(ptd.class, new krd(1))));
    public static final kd4 c = new kd4("minMs", z00.n(ttb.p(ptd.class, new krd(2))));
    public static final kd4 d = new kd4("avgMs", z00.n(ttb.p(ptd.class, new krd(3))));
    public static final kd4 e = new kd4("firstQuartileMs", z00.n(ttb.p(ptd.class, new krd(4))));
    public static final kd4 f = new kd4("medianMs", z00.n(ttb.p(ptd.class, new krd(5))));
    public static final kd4 g = new kd4("thirdQuartileMs", z00.n(ttb.p(ptd.class, new krd(6))));

    @Override // o54
    public final void a(Object obj, Object obj2) {
        lef lefVar = (lef) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, lefVar.a);
        xv7Var.a(c, lefVar.b);
        xv7Var.a(d, lefVar.c);
        xv7Var.a(e, lefVar.d);
        xv7Var.a(f, lefVar.e);
        xv7Var.a(g, lefVar.f);
    }
}
