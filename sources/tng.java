// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tng implements t68 {
    public static final tng a = new tng();
    public static final cj4 b = new cj4("maxMs", w50.o(kuf.h(euf.class, new zrf(1))));
    public static final cj4 c = new cj4("minMs", w50.o(kuf.h(euf.class, new zrf(2))));
    public static final cj4 d = new cj4("avgMs", w50.o(kuf.h(euf.class, new zrf(3))));
    public static final cj4 e = new cj4("firstQuartileMs", w50.o(kuf.h(euf.class, new zrf(4))));
    public static final cj4 f = new cj4("medianMs", w50.o(kuf.h(euf.class, new zrf(5))));
    public static final cj4 g = new cj4("thirdQuartileMs", w50.o(kuf.h(euf.class, new zrf(6))));

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        weh wehVar = (weh) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, wehVar.a);
        u68Var.a(c, wehVar.b);
        u68Var.a(d, wehVar.c);
        u68Var.a(e, wehVar.d);
        u68Var.a(f, wehVar.e);
        u68Var.a(g, wehVar.f);
    }
}
