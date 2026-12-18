// default package

import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gu6 extends xod {
    public final HashMap l;
    public final HashMap m;

    public gu6(ni0 ni0Var) {
        super(new by6(ni0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // ni0
    public final x57 c(sb7 sb7Var, re3 re3Var, long j) {
        return this.k.c(sb7Var, re3Var, j);
    }

    @Override // xod, ni0
    public final uac h() {
        return new fu6(((by6) this.k).o, (byte) 0);
    }

    @Override // xod, ni0
    public final boolean j() {
        return false;
    }

    @Override // ni0
    public final void o(x57 x57Var) {
        this.k.o(x57Var);
        sb7 sb7Var = (sb7) this.m.remove(x57Var);
        if (sb7Var != null) {
            this.l.remove(sb7Var);
        }
    }

    @Override // xod
    public final sb7 z(sb7 sb7Var) {
        return sb7Var;
    }
}
