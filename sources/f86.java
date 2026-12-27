// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f86 extends d86 {
    public final n86 e;
    public final g86 f;
    public final fl2 h;
    public final Object n;

    public f86(n86 n86Var, g86 g86Var, fl2 fl2Var, Object obj) {
        this.e = n86Var;
        this.f = g86Var;
        this.h = fl2Var;
        this.n = obj;
    }

    @Override // d86
    public final boolean k() {
        return false;
    }

    @Override // d86
    public final void l(Throwable th) {
        fl2 fl2Var = this.h;
        fl2 E = n86.E(fl2Var);
        n86 n86Var = this.e;
        g86 g86Var = this.f;
        Object obj = this.n;
        if (E == null || !n86Var.O(g86Var, E, obj)) {
            g86Var.a.c(new gk6(2), 2);
            fl2 E2 = n86.E(fl2Var);
            if (E2 == null || !n86Var.O(g86Var, E2, obj)) {
                n86Var.f(n86Var.p(g86Var, obj));
            }
        }
    }
}
