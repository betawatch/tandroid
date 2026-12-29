// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q90 implements s08 {
    public static final q90 a = new q90();
    public static final lf4 b = lf4.c("rolloutId");
    public static final lf4 c = lf4.c("parameterKey");
    public static final lf4 d = lf4.c("parameterValue");
    public static final lf4 e = lf4.c("variantId");
    public static final lf4 f = lf4.c("templateVersion");

    @Override // s64
    public final void a(Object obj, Object obj2) {
        rw9 rw9Var = (rw9) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((mc0) rw9Var).b);
        mc0 mc0Var = (mc0) rw9Var;
        t08Var.a(c, mc0Var.c);
        t08Var.a(d, mc0Var.d);
        t08Var.a(e, mc0Var.e);
        t08Var.g(f, mc0Var.f);
    }
}
