// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hme implements gv7 {
    public static final hme a = new hme();
    public static final qc4 b = new qc4("maxMs", m00.n(nsb.q(qsd.class, new kqd(1))));
    public static final qc4 c = new qc4("minMs", m00.n(nsb.q(qsd.class, new kqd(2))));
    public static final qc4 d = new qc4("avgMs", m00.n(nsb.q(qsd.class, new kqd(3))));
    public static final qc4 e = new qc4("firstQuartileMs", m00.n(nsb.q(qsd.class, new kqd(4))));
    public static final qc4 f = new qc4("medianMs", m00.n(nsb.q(qsd.class, new kqd(5))));
    public static final qc4 g = new qc4("thirdQuartileMs", m00.n(nsb.q(qsd.class, new kqd(6))));

    @Override // u44
    public final void a(Object obj, Object obj2) {
        ldf ldfVar = (ldf) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ldfVar.a);
        hv7Var.a(c, ldfVar.b);
        hv7Var.a(d, ldfVar.c);
        hv7Var.a(e, ldfVar.d);
        hv7Var.a(f, ldfVar.e);
        hv7Var.a(g, ldfVar.f);
    }
}
