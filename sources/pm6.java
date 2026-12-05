// default package

import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pm6 extends pbd {
    public final HashMap l;
    public final HashMap m;

    public pm6(qh0 qh0Var) {
        super(new wp6(qh0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // qh0
    public final gy6 c(d47 d47Var, z17 z17Var, long j) {
        return this.k.c(d47Var, z17Var, j);
    }

    @Override // pbd, qh0
    public final nzb h() {
        return new om6(((wp6) this.k).o, (byte) 0);
    }

    @Override // pbd, qh0
    public final boolean j() {
        return false;
    }

    @Override // qh0
    public final void o(gy6 gy6Var) {
        this.k.o(gy6Var);
        d47 d47Var = (d47) this.m.remove(gy6Var);
        if (d47Var != null) {
            this.l.remove(d47Var);
        }
    }

    @Override // pbd
    public final d47 z(d47 d47Var) {
        return d47Var;
    }
}
