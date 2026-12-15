// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mle implements iz7 {
    public static final mle a = new mle();
    public static final se4 b = new se4("imageFormat", o40.o(n4c.q(g0e.class, new yyd(1))));
    public static final se4 c = new se4("originalImageSize", o40.o(n4c.q(g0e.class, new yyd(2))));
    public static final se4 d = new se4("compressedImageSize", o40.o(n4c.q(g0e.class, new yyd(3))));
    public static final se4 e = new se4("isOdmlImage", o40.o(n4c.q(g0e.class, new yyd(4))));

    @Override // m64
    public final void a(Object obj, Object obj2) {
        n6f n6fVar = (n6f) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, n6fVar.a);
        jz7Var.a(c, n6fVar.b);
        jz7Var.a(d, null);
        jz7Var.a(e, null);
    }
}
