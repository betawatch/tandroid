// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class sne implements m08 {
    public static final sne a = new sne();
    public static final pe4 b = new pe4("maxMs", o40.o(m0c.q(q3e.class, new i2e(1))));
    public static final pe4 c = new pe4("minMs", o40.o(m0c.q(q3e.class, new i2e(2))));
    public static final pe4 d = new pe4("avgMs", o40.o(m0c.q(q3e.class, new i2e(3))));
    public static final pe4 e = new pe4("firstQuartileMs", o40.o(m0c.q(q3e.class, new i2e(4))));
    public static final pe4 f = new pe4("medianMs", o40.o(m0c.q(q3e.class, new i2e(5))));
    public static final pe4 g = new pe4("thirdQuartileMs", o40.o(m0c.q(q3e.class, new i2e(6))));

    @Override // k64
    public final void a(Object obj, Object obj2) {
        w8f w8fVar = (w8f) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, w8fVar.a);
        n08Var.a(c, w8fVar.b);
        n08Var.a(d, w8fVar.c);
        n08Var.a(e, w8fVar.d);
        n08Var.a(f, w8fVar.e);
        n08Var.a(g, w8fVar.f);
    }
}
