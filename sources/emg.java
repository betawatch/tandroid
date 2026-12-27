// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class emg implements f68 {
    public static final emg a = new emg();
    public static final bj4 b = new bj4("maxMs", w50.o(vsf.h(psf.class, new kqf(1))));
    public static final bj4 c = new bj4("minMs", w50.o(vsf.h(psf.class, new kqf(2))));
    public static final bj4 d = new bj4("avgMs", w50.o(vsf.h(psf.class, new kqf(3))));
    public static final bj4 e = new bj4("firstQuartileMs", w50.o(vsf.h(psf.class, new kqf(4))));
    public static final bj4 f = new bj4("medianMs", w50.o(vsf.h(psf.class, new kqf(5))));
    public static final bj4 g = new bj4("thirdQuartileMs", w50.o(vsf.h(psf.class, new kqf(6))));

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        idh idhVar = (idh) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, idhVar.a);
        g68Var.a(c, idhVar.b);
        g68Var.a(d, idhVar.c);
        g68Var.a(e, idhVar.d);
        g68Var.a(f, idhVar.e);
        g68Var.a(g, idhVar.f);
    }
}
