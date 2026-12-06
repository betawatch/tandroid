// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uie implements nx7 {
    public static final uie a = new uie();
    public static final yd4 b = new yd4("imageFormat", f10.n(pvb.q(oxd.class, new gwd(1))));
    public static final yd4 c = new yd4("originalImageSize", f10.n(pvb.q(oxd.class, new gwd(2))));
    public static final yd4 d = new yd4("compressedImageSize", f10.n(pvb.q(oxd.class, new gwd(3))));
    public static final yd4 e = new yd4("isOdmlImage", f10.n(pvb.q(oxd.class, new gwd(4))));

    @Override // t54
    public final void a(Object obj, Object obj2) {
        v3f v3fVar = (v3f) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, v3fVar.a);
        ox7Var.a(c, v3fVar.b);
        ox7Var.a(d, null);
        ox7Var.a(e, null);
    }
}
