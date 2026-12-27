// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class b90 implements t68 {
    public static final b90 a = new b90();
    public static final cj4 b = cj4.c("processName");
    public static final cj4 c = cj4.c("pid");
    public static final cj4 d = cj4.c("importance");
    public static final cj4 e = cj4.c("defaultProcess");

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        h43 h43Var = (h43) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, ((vb0) h43Var).a);
        vb0 vb0Var = (vb0) h43Var;
        u68Var.e(c, vb0Var.b);
        u68Var.e(d, vb0Var.c);
        u68Var.d(e, vb0Var.d);
    }
}
