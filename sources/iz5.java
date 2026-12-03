// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class iz5 extends gz5 {
    public final qz5 e;
    public final jz5 f;
    public final oi2 h;
    public final Object n;

    public iz5(qz5 qz5Var, jz5 jz5Var, oi2 oi2Var, Object obj) {
        this.e = qz5Var;
        this.f = jz5Var;
        this.h = oi2Var;
        this.n = obj;
    }

    @Override // gz5
    public final boolean k() {
        return false;
    }

    @Override // gz5
    public final void l(Throwable th) {
        oi2 oi2Var = this.h;
        oi2 E = qz5.E(oi2Var);
        qz5 qz5Var = this.e;
        jz5 jz5Var = this.f;
        Object obj = this.n;
        if (E == null || !qz5Var.O(jz5Var, E, obj)) {
            jz5Var.a.c(new fb6(2), 2);
            oi2 E2 = qz5.E(oi2Var);
            if (E2 == null || !qz5Var.O(jz5Var, E2, obj)) {
                qz5Var.f(qz5Var.p(jz5Var, obj));
            }
        }
    }
}
