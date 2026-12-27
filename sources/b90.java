// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b90 implements f68 {
    public static final b90 a = new b90();
    public static final bj4 b = bj4.c("processName");
    public static final bj4 c = bj4.c("pid");
    public static final bj4 d = bj4.c("importance");
    public static final bj4 e = bj4.c("defaultProcess");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        g43 g43Var = (g43) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, ((vb0) g43Var).a);
        vb0 vb0Var = (vb0) g43Var;
        g68Var.e(c, vb0Var.b);
        g68Var.e(d, vb0Var.c);
        g68Var.d(e, vb0Var.d);
    }
}
