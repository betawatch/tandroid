// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class m80 implements xv7 {
    public static final m80 a = new m80();
    public static final ld4 b = ld4.c("rolloutId");
    public static final ld4 c = ld4.c("parameterKey");
    public static final ld4 d = ld4.c("parameterValue");
    public static final ld4 e = ld4.c("variantId");
    public static final ld4 f = ld4.c("templateVersion");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        ks9 ks9Var = (ks9) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((ib0) ks9Var).b);
        ib0 ib0Var = (ib0) ks9Var;
        yv7Var.a(c, ib0Var.c);
        yv7Var.a(d, ib0Var.d);
        yv7Var.a(e, ib0Var.e);
        yv7Var.g(f, ib0Var.f);
    }
}
