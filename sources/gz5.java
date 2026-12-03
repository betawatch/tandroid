// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gz5 extends ez5 {
    public final oz5 e;
    public final hz5 f;
    public final ni2 h;
    public final Object n;

    public gz5(oz5 oz5Var, hz5 hz5Var, ni2 ni2Var, Object obj) {
        this.e = oz5Var;
        this.f = hz5Var;
        this.h = ni2Var;
        this.n = obj;
    }

    @Override // ez5
    public final boolean k() {
        return false;
    }

    @Override // ez5
    public final void l(Throwable th) {
        ni2 ni2Var = this.h;
        ni2 E = oz5.E(ni2Var);
        oz5 oz5Var = this.e;
        hz5 hz5Var = this.f;
        Object obj = this.n;
        if (E == null || !oz5Var.O(hz5Var, E, obj)) {
            hz5Var.a.c(new db6(2), 2);
            ni2 E2 = oz5.E(ni2Var);
            if (E2 == null || !oz5Var.O(hz5Var, E2, obj)) {
                oz5Var.f(oz5Var.p(hz5Var, obj));
            }
        }
    }
}
