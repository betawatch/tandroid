// default package

import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ij6 extends f6d {
    public final HashMap l;
    public final HashMap m;

    public ij6(rg0 rg0Var) {
        super(new rm6(rg0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // rg0
    public final bv6 c(z07 z07Var, vy6 vy6Var, long j) {
        return this.k.c(z07Var, vy6Var, j);
    }

    @Override // f6d, rg0
    public final qub h() {
        return new hj6(((rm6) this.k).o, (byte) 0);
    }

    @Override // f6d, rg0
    public final boolean j() {
        return false;
    }

    @Override // rg0
    public final void o(bv6 bv6Var) {
        this.k.o(bv6Var);
        z07 z07Var = (z07) this.m.remove(bv6Var);
        if (z07Var != null) {
            this.l.remove(z07Var);
        }
    }

    @Override // f6d
    public final z07 z(z07 z07Var) {
        return z07Var;
    }
}
