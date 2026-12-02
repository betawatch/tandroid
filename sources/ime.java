// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ime implements hv7 {
    public static final ime a = new ime();
    public static final pc4 b = new pc4("maxMs", m00.n(psb.q(rsd.class, new lqd(1))));
    public static final pc4 c = new pc4("minMs", m00.n(psb.q(rsd.class, new lqd(2))));
    public static final pc4 d = new pc4("avgMs", m00.n(psb.q(rsd.class, new lqd(3))));
    public static final pc4 e = new pc4("firstQuartileMs", m00.n(psb.q(rsd.class, new lqd(4))));
    public static final pc4 f = new pc4("medianMs", m00.n(psb.q(rsd.class, new lqd(5))));
    public static final pc4 g = new pc4("thirdQuartileMs", m00.n(psb.q(rsd.class, new lqd(6))));

    @Override // t44
    public final void a(Object obj, Object obj2) {
        mdf mdfVar = (mdf) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, mdfVar.a);
        iv7Var.a(c, mdfVar.b);
        iv7Var.a(d, mdfVar.c);
        iv7Var.a(e, mdfVar.d);
        iv7Var.a(f, mdfVar.e);
        iv7Var.a(g, mdfVar.f);
    }
}
