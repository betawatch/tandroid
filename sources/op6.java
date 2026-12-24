// default package

import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class op6 extends whd {
    public final HashMap l;
    public final HashMap m;

    public op6(bi0 bi0Var) {
        super(new kt6(bi0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // bi0
    public final h17 c(f77 f77Var, ue3 ue3Var, long j) {
        return this.k.c(f77Var, ue3Var, j);
    }

    @Override // whd, bi0
    public final y4c h() {
        return new np6(((kt6) this.k).o, (byte) 0);
    }

    @Override // whd, bi0
    public final boolean j() {
        return false;
    }

    @Override // bi0
    public final void o(h17 h17Var) {
        this.k.o(h17Var);
        f77 f77Var = (f77) this.m.remove(h17Var);
        if (f77Var != null) {
            this.l.remove(f77Var);
        }
    }

    @Override // whd
    public final f77 z(f77 f77Var) {
        return f77Var;
    }
}
