// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cu1 extends qj8 {
    public final /* synthetic */ k97 a;
    public final /* synthetic */ ct6 b;
    public final /* synthetic */ gw1 c;

    public cu1(gw1 gw1Var, k97 k97Var, ct6 ct6Var) {
        this.c = gw1Var;
        this.a = k97Var;
        this.b = ct6Var;
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        gw1 gw1Var = this.c;
        if (gw1Var.H5 != this.a) {
            return;
        }
        ct6 ct6Var = this.b;
        if (ct6Var.w || ct6Var.v || ct6Var.u || lmcVar != null) {
            gw1Var.H(ct6Var, lmcVar, z, i2, z2, 0L);
        } else {
            gw1Var.a0.v0();
        }
    }

    @Override // qj8, wj8
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.c7(this.a, null, i, z, true);
    }

    @Override // qj8, wj8
    public final boolean P() {
        gw1 gw1Var = this.c;
        if (gw1Var.a0 == null || !gw1Var.X7()) {
            return false;
        }
        gw1Var.a0.V();
        return true;
    }

    @Override // qj8, wj8
    public final k97 V() {
        k97 k97Var = this.c.H5;
        k97 k97Var2 = this.a;
        if (k97Var == k97Var2) {
            return k97Var2;
        }
        return null;
    }

    @Override // qj8, wj8
    public final void f(CharSequence charSequence) {
        this.c.a0.P1(charSequence, false);
    }

    @Override // qj8, wj8
    public final boolean h() {
        return false;
    }
}
