// default package

import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class jl6 extends c9d {
    public final HashMap l;
    public final HashMap m;

    public jl6(ch0 ch0Var) {
        super(new ro6(ch0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // ch0
    public final bx6 c(y27 y27Var, u07 u07Var, long j) {
        return this.k.c(y27Var, u07Var, j);
    }

    @Override // c9d, ch0
    public final exb h() {
        return new il6(((ro6) this.k).o, (byte) 0);
    }

    @Override // c9d, ch0
    public final boolean j() {
        return false;
    }

    @Override // ch0
    public final void o(bx6 bx6Var) {
        this.k.o(bx6Var);
        y27 y27Var = (y27) this.m.remove(bx6Var);
        if (y27Var != null) {
            this.l.remove(y27Var);
        }
    }

    @Override // c9d
    public final y27 z(y27 y27Var) {
        return y27Var;
    }
}
