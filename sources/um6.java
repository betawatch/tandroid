// default package

import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class um6 extends vbd {
    public final HashMap l;
    public final HashMap m;

    public um6(uh0 uh0Var) {
        super(new cq6(uh0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // uh0
    public final ly6 c(j47 j47Var, f27 f27Var, long j) {
        return this.k.c(j47Var, f27Var, j);
    }

    @Override // vbd, uh0
    public final uzb h() {
        return new tm6(((cq6) this.k).o, (byte) 0);
    }

    @Override // vbd, uh0
    public final boolean j() {
        return false;
    }

    @Override // uh0
    public final void o(ly6 ly6Var) {
        this.k.o(ly6Var);
        j47 j47Var = (j47) this.m.remove(ly6Var);
        if (j47Var != null) {
            this.l.remove(j47Var);
        }
    }

    @Override // vbd
    public final j47 z(j47 j47Var) {
        return j47Var;
    }
}
