// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class die implements fy7 {
    public static final die a = new die();
    public static final be4 b = new be4("maxMs", j10.n(gwb.q(ayd.class, new swd(1))));
    public static final be4 c = new be4("minMs", j10.n(gwb.q(ayd.class, new swd(2))));
    public static final be4 d = new be4("avgMs", j10.n(gwb.q(ayd.class, new swd(3))));
    public static final be4 e = new be4("firstQuartileMs", j10.n(gwb.q(ayd.class, new swd(4))));
    public static final be4 f = new be4("medianMs", j10.n(gwb.q(ayd.class, new swd(5))));
    public static final be4 g = new be4("thirdQuartileMs", j10.n(gwb.q(ayd.class, new swd(6))));

    @Override // v54
    public final void a(Object obj, Object obj2) {
        g3f g3fVar = (g3f) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.a(b, g3fVar.a);
        gy7Var.a(c, g3fVar.b);
        gy7Var.a(d, g3fVar.c);
        gy7Var.a(e, g3fVar.d);
        gy7Var.a(f, g3fVar.e);
        gy7Var.a(g, g3fVar.f);
    }
}
