// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u90 implements s08 {
    public static final u90 a = new u90();
    public static final lf4 b = lf4.c("performance");
    public static final lf4 c = lf4.c("crashlytics");
    public static final lf4 d = lf4.c("sessionSamplingRate");

    @Override // s64
    public final void a(Object obj, Object obj2) {
        u83 u83Var = (u83) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, u83Var.a);
        t08Var.a(c, u83Var.b);
        t08Var.f(d, u83Var.c);
    }
}
