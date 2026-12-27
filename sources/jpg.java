// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jpg implements t68 {
    public static final jpg a = new jpg();
    public static final cj4 b = new cj4("imageFormat", w50.o(kuf.h(euf.class, new zrf(1))));
    public static final cj4 c = new cj4("originalImageSize", w50.o(kuf.h(euf.class, new zrf(2))));
    public static final cj4 d = new cj4("compressedImageSize", w50.o(kuf.h(euf.class, new zrf(3))));
    public static final cj4 e = new cj4("isOdmlImage", w50.o(kuf.h(euf.class, new zrf(4))));

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        jfh jfhVar = (jfh) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, jfhVar.a);
        u68Var.a(c, jfhVar.b);
        u68Var.a(d, null);
        u68Var.a(e, null);
    }
}
