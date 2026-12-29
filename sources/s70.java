// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s70 implements s08 {
    public static final s70 a = new s70();
    public static final lf4 b = lf4.c("arch");
    public static final lf4 c = lf4.c("libraryName");
    public static final lf4 d = lf4.c("buildId");

    @Override // s64
    public final void a(Object obj, Object obj2) {
        x03 x03Var = (x03) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((ia0) x03Var).a);
        ia0 ia0Var = (ia0) x03Var;
        t08Var.a(c, ia0Var.b);
        t08Var.a(d, ia0Var.c);
    }
}
