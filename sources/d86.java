// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d86 extends b86 {
    public final l86 e;
    public final e86 f;
    public final el2 h;
    public final Object n;

    public d86(l86 l86Var, e86 e86Var, el2 el2Var, Object obj) {
        this.e = l86Var;
        this.f = e86Var;
        this.h = el2Var;
        this.n = obj;
    }

    @Override // b86
    public final boolean k() {
        return false;
    }

    @Override // b86
    public final void l(Throwable th) {
        el2 el2Var = this.h;
        el2 E = l86.E(el2Var);
        l86 l86Var = this.e;
        e86 e86Var = this.f;
        Object obj = this.n;
        if (E == null || !l86Var.O(e86Var, E, obj)) {
            e86Var.a.c(new ek6(2), 2);
            el2 E2 = l86.E(el2Var);
            if (E2 == null || !l86Var.O(e86Var, E2, obj)) {
                l86Var.f(l86Var.p(e86Var, obj));
            }
        }
    }
}
