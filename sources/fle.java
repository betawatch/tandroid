// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fle implements cu7 {
    public static final fle a = new fle();
    public static final ub4 b = new ub4("maxMs", b00.n(irb.q(mrd.class, new hpd(1))));
    public static final ub4 c = new ub4("minMs", b00.n(irb.q(mrd.class, new hpd(2))));
    public static final ub4 d = new ub4("avgMs", b00.n(irb.q(mrd.class, new hpd(3))));
    public static final ub4 e = new ub4("firstQuartileMs", b00.n(irb.q(mrd.class, new hpd(4))));
    public static final ub4 f = new ub4("medianMs", b00.n(irb.q(mrd.class, new hpd(5))));
    public static final ub4 g = new ub4("thirdQuartileMs", b00.n(irb.q(mrd.class, new hpd(6))));

    @Override // x34
    public final void a(Object obj, Object obj2) {
        jcf jcfVar = (jcf) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, jcfVar.a);
        du7Var.a(c, jcfVar.b);
        du7Var.a(d, jcfVar.c);
        du7Var.a(e, jcfVar.d);
        du7Var.a(f, jcfVar.e);
        du7Var.a(g, jcfVar.f);
    }
}
