// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s80 implements f68 {
    public static final s80 a = new s80();
    public static final bj4 b = bj4.c("arch");
    public static final bj4 c = bj4.c("model");
    public static final bj4 d = bj4.c("cores");
    public static final bj4 e = bj4.c("ram");
    public static final bj4 f = bj4.c("diskSpace");
    public static final bj4 g = bj4.c("simulator");
    public static final bj4 h = bj4.c("state");
    public static final bj4 i = bj4.c("manufacturer");
    public static final bj4 j = bj4.c("modelClass");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        z33 z33Var = (z33) obj;
        g68 g68Var = (g68) obj2;
        g68Var.e(b, ((jb0) z33Var).a);
        jb0 jb0Var = (jb0) z33Var;
        g68Var.a(c, jb0Var.b);
        g68Var.e(d, jb0Var.c);
        g68Var.g(e, jb0Var.d);
        g68Var.g(f, jb0Var.e);
        g68Var.d(g, jb0Var.f);
        g68Var.e(h, jb0Var.g);
        g68Var.a(i, jb0Var.h);
        g68Var.a(j, jb0Var.i);
    }
}
