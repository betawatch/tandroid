// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u4f implements k68 {
    public static final u4f a = new u4f();
    public static final hj4 b = new hj4("imageFormat", y50.o(u9e.h(o9e.class, new j7e(1))));
    public static final hj4 c = new hj4("originalImageSize", y50.o(u9e.h(o9e.class, new j7e(2))));
    public static final hj4 d = new hj4("compressedImageSize", y50.o(u9e.h(o9e.class, new j7e(3))));
    public static final hj4 e = new hj4("isOdmlImage", y50.o(u9e.h(o9e.class, new j7e(4))));

    @Override // la4
    public final void a(Object obj, Object obj2) {
        uuf uufVar = (uuf) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, uufVar.a);
        l68Var.a(c, uufVar.b);
        l68Var.a(d, null);
        l68Var.a(e, null);
    }
}
