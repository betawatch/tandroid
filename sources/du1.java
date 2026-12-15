// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class du1 extends sl8 {
    public final /* synthetic */ bb7 a;
    public final /* synthetic */ uu6 b;
    public final /* synthetic */ gw1 c;

    public du1(gw1 gw1Var, bb7 bb7Var, uu6 uu6Var) {
        this.c = gw1Var;
        this.a = bb7Var;
        this.b = uu6Var;
    }

    @Override // sl8, yl8
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        gw1 gw1Var = this.c;
        if (gw1Var.H5 != this.a) {
            return;
        }
        uu6 uu6Var = this.b;
        if (uu6Var.w || uu6Var.v || uu6Var.u || zocVar != null) {
            gw1Var.I(uu6Var, zocVar, z, i2, z2, 0L);
        } else {
            gw1Var.a0.v0();
        }
    }

    @Override // sl8, yl8
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.b7(this.a, null, i, z, true);
    }

    @Override // sl8, yl8
    public final boolean P() {
        gw1 gw1Var = this.c;
        if (gw1Var.a0 == null || !gw1Var.U7()) {
            return false;
        }
        gw1Var.a0.V();
        return true;
    }

    @Override // sl8, yl8
    public final bb7 V() {
        bb7 bb7Var = this.c.H5;
        bb7 bb7Var2 = this.a;
        if (bb7Var == bb7Var2) {
            return bb7Var2;
        }
        return null;
    }

    @Override // sl8, yl8
    public final void f(CharSequence charSequence) {
        this.c.a0.P1(charSequence, false);
    }

    @Override // sl8, yl8
    public final boolean h() {
        return false;
    }
}
