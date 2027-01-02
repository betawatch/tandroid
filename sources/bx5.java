// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bx5 extends zw5 {
    public final jx5 e;
    public final cx5 f;
    public final lg2 h;
    public final Object n;

    public bx5(jx5 jx5Var, cx5 cx5Var, lg2 lg2Var, Object obj) {
        this.e = jx5Var;
        this.f = cx5Var;
        this.h = lg2Var;
        this.n = obj;
    }

    @Override // zw5
    public final boolean k() {
        return false;
    }

    @Override // zw5
    public final void l(Throwable th) {
        lg2 lg2Var = this.h;
        lg2 E = jx5.E(lg2Var);
        jx5 jx5Var = this.e;
        cx5 cx5Var = this.f;
        Object obj = this.n;
        if (E == null || !jx5Var.O(cx5Var, E, obj)) {
            cx5Var.a.c(new o86(2), 2);
            lg2 E2 = jx5.E(lg2Var);
            if (E2 == null || !jx5Var.O(cx5Var, E2, obj)) {
                jx5Var.f(jx5Var.p(cx5Var, obj));
            }
        }
    }
}
