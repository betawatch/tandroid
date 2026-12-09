// default package

import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ao6 extends ocd {
    public final HashMap l;
    public final HashMap m;

    public ao6(ai0 ai0Var) {
        super(new jr6(ai0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // ai0
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        return this.k.c(n57Var, j37Var, j);
    }

    @Override // ocd, ai0
    public final o0c h() {
        return new zn6(((jr6) this.k).o, (byte) 0);
    }

    @Override // ocd, ai0
    public final boolean j() {
        return false;
    }

    @Override // ai0
    public final void o(qz6 qz6Var) {
        this.k.o(qz6Var);
        n57 n57Var = (n57) this.m.remove(qz6Var);
        if (n57Var != null) {
            this.l.remove(n57Var);
        }
    }

    @Override // ocd
    public final n57 z(n57 n57Var) {
        return n57Var;
    }
}
