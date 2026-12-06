// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rhe implements nx7 {
    public static final rhe a = new rhe();
    public static final yd4 b = new yd4("maxMs", f10.n(pvb.q(oxd.class, new gwd(1))));
    public static final yd4 c = new yd4("minMs", f10.n(pvb.q(oxd.class, new gwd(2))));
    public static final yd4 d = new yd4("avgMs", f10.n(pvb.q(oxd.class, new gwd(3))));
    public static final yd4 e = new yd4("firstQuartileMs", f10.n(pvb.q(oxd.class, new gwd(4))));
    public static final yd4 f = new yd4("medianMs", f10.n(pvb.q(oxd.class, new gwd(5))));
    public static final yd4 g = new yd4("thirdQuartileMs", f10.n(pvb.q(oxd.class, new gwd(6))));

    @Override // t54
    public final void a(Object obj, Object obj2) {
        v2f v2fVar = (v2f) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, v2fVar.a);
        ox7Var.a(c, v2fVar.b);
        ox7Var.a(d, v2fVar.c);
        ox7Var.a(e, v2fVar.d);
        ox7Var.a(f, v2fVar.e);
        ox7Var.a(g, v2fVar.f);
    }
}
