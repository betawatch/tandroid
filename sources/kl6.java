// default package

import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kl6 extends b9d {
    public final HashMap l;
    public final HashMap m;

    public kl6(ch0 ch0Var) {
        super(new so6(ch0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // ch0
    public final cx6 c(z27 z27Var, v07 v07Var, long j) {
        return this.k.c(z27Var, v07Var, j);
    }

    @Override // b9d, ch0
    public final cxb h() {
        return new jl6(((so6) this.k).o, (byte) 0);
    }

    @Override // b9d, ch0
    public final boolean j() {
        return false;
    }

    @Override // ch0
    public final void o(cx6 cx6Var) {
        this.k.o(cx6Var);
        z27 z27Var = (z27) this.m.remove(cx6Var);
        if (z27Var != null) {
            this.l.remove(z27Var);
        }
    }

    @Override // b9d
    public final z27 z(z27 z27Var) {
        return z27Var;
    }
}
