// default package

import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dm6 extends aad {
    public final HashMap l;
    public final HashMap m;

    public dm6(ph0 ph0Var) {
        super(new kp6(ph0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // ph0
    public final tx6 c(r37 r37Var, n17 n17Var, long j) {
        return this.k.c(r37Var, n17Var, j);
    }

    @Override // aad, ph0
    public final wxb h() {
        return new cm6(((kp6) this.k).o, (byte) 0);
    }

    @Override // aad, ph0
    public final boolean j() {
        return false;
    }

    @Override // ph0
    public final void o(tx6 tx6Var) {
        this.k.o(tx6Var);
        r37 r37Var = (r37) this.m.remove(tx6Var);
        if (r37Var != null) {
            this.l.remove(r37Var);
        }
    }

    @Override // aad
    public final r37 z(r37 r37Var) {
        return r37Var;
    }
}
