// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class g1h implements s08 {
    public static final g1h a = new g1h();
    public static final lf4 b = new lf4("logEventKey", h50.o(zkg.i(kqg.class, new cpg(1))));
    public static final lf4 c = new lf4("eventCount", h50.o(zkg.i(kqg.class, new cpg(2))));
    public static final lf4 d = new lf4("inferenceDurationStats", h50.o(zkg.i(kqg.class, new cpg(3))));

    @Override // s64
    public final void a(Object obj, Object obj2) {
        mvg mvgVar = (mvg) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, mvgVar.a);
        t08Var.a(c, mvgVar.b);
        t08Var.a(d, mvgVar.c);
    }
}
