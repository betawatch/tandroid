// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mpe implements fy7 {
    public static final mpe a = new mpe();
    public static final be4 b = new be4("maxMs", j10.n(gwb.p(wvd.class, new rtd(1))));
    public static final be4 c = new be4("minMs", j10.n(gwb.p(wvd.class, new rtd(2))));
    public static final be4 d = new be4("avgMs", j10.n(gwb.p(wvd.class, new rtd(3))));
    public static final be4 e = new be4("firstQuartileMs", j10.n(gwb.p(wvd.class, new rtd(4))));
    public static final be4 f = new be4("medianMs", j10.n(gwb.p(wvd.class, new rtd(5))));
    public static final be4 g = new be4("thirdQuartileMs", j10.n(gwb.p(wvd.class, new rtd(6))));

    @Override // v54
    public final void a(Object obj, Object obj2) {
        rgf rgfVar = (rgf) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.a(b, rgfVar.a);
        gy7Var.a(c, rgfVar.b);
        gy7Var.a(d, rgfVar.c);
        gy7Var.a(e, rgfVar.d);
        gy7Var.a(f, rgfVar.e);
        gy7Var.a(g, rgfVar.f);
    }
}
