// default package

import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fm6 extends aad {
    public final HashMap l;
    public final HashMap m;

    public fm6(qh0 qh0Var) {
        super(new mp6(qh0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // qh0
    public final vx6 c(t37 t37Var, p17 p17Var, long j) {
        return this.k.c(t37Var, p17Var, j);
    }

    @Override // aad, qh0
    public final wxb h() {
        return new em6(((mp6) this.k).o, (byte) 0);
    }

    @Override // aad, qh0
    public final boolean j() {
        return false;
    }

    @Override // qh0
    public final void o(vx6 vx6Var) {
        this.k.o(vx6Var);
        t37 t37Var = (t37) this.m.remove(vx6Var);
        if (t37Var != null) {
            this.l.remove(t37Var);
        }
    }

    @Override // aad
    public final t37 z(t37 t37Var) {
        return t37Var;
    }
}
