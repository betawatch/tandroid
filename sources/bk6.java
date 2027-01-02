// default package

import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bk6 extends icg {
    public final HashMap l;
    public final HashMap m;

    public bk6(ki0 ki0Var) {
        super(new mn6(ki0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // ki0
    public final hv6 c(c17 c17Var, qg2 qg2Var, long j) {
        return this.k.c(c17Var, qg2Var, j);
    }

    @Override // icg, ki0
    public final dze h() {
        return new ak6(((mn6) this.k).o, (byte) 0);
    }

    @Override // icg, ki0
    public final boolean j() {
        return false;
    }

    @Override // ki0
    public final void o(hv6 hv6Var) {
        this.k.o(hv6Var);
        c17 c17Var = (c17) this.m.remove(hv6Var);
        if (c17Var != null) {
            this.l.remove(c17Var);
        }
    }

    @Override // icg
    public final c17 z(c17 c17Var) {
        return c17Var;
    }
}
