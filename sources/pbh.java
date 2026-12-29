// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pbh implements s08 {
    public static final pbh a = new pbh();
    public static final lf4 b = new lf4("imageFormat", h50.o(zkg.i(kqg.class, new cpg(1))));
    public static final lf4 c = new lf4("originalImageSize", h50.o(zkg.i(kqg.class, new cpg(2))));
    public static final lf4 d = new lf4("compressedImageSize", h50.o(zkg.i(kqg.class, new cpg(3))));
    public static final lf4 e = new lf4("isOdmlImage", h50.o(zkg.i(kqg.class, new cpg(4))));

    @Override // s64
    public final void a(Object obj, Object obj2) {
        owh owhVar = (owh) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, owhVar.a);
        t08Var.a(c, owhVar.b);
        t08Var.a(d, null);
        t08Var.a(e, null);
    }
}
