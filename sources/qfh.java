// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qfh implements mz7 {
    public static final qfh a = new qfh();
    public static final kf4 b = new kf4("imageFormat", h50.o(fhg.h(mkg.class, new hig(1))));
    public static final kf4 c = new kf4("originalImageSize", h50.o(fhg.h(mkg.class, new hig(2))));
    public static final kf4 d = new kf4("compressedImageSize", h50.o(fhg.h(mkg.class, new hig(3))));
    public static final kf4 e = new kf4("isOdmlImage", h50.o(fhg.h(mkg.class, new hig(4))));

    @Override // r64
    public final void a(Object obj, Object obj2) {
        s5i s5iVar = (s5i) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, s5iVar.a);
        nz7Var.a(c, s5iVar.b);
        nz7Var.a(d, null);
        nz7Var.a(e, null);
    }
}
