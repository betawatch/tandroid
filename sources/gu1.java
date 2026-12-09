// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gu1 extends xk8 {
    public final /* synthetic */ pa7 a;
    public final /* synthetic */ hu6 b;
    public final /* synthetic */ kw1 c;

    public gu1(kw1 kw1Var, pa7 pa7Var, hu6 hu6Var) {
        this.c = kw1Var;
        this.a = pa7Var;
        this.b = hu6Var;
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        kw1 kw1Var = this.c;
        if (kw1Var.H5 != this.a) {
            return;
        }
        hu6 hu6Var = this.b;
        if (hu6Var.w || hu6Var.v || hu6Var.u || gncVar != null) {
            kw1Var.I(hu6Var, gncVar, z, i2, z2, 0L);
        } else {
            kw1Var.a0.v0();
        }
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.c7(this.a, null, i, z, true);
    }

    @Override // xk8, dl8
    public final boolean P() {
        kw1 kw1Var = this.c;
        if (kw1Var.a0 == null || !kw1Var.X7()) {
            return false;
        }
        kw1Var.a0.V();
        return true;
    }

    @Override // xk8, dl8
    public final pa7 V() {
        pa7 pa7Var = this.c.H5;
        pa7 pa7Var2 = this.a;
        if (pa7Var == pa7Var2) {
            return pa7Var2;
        }
        return null;
    }

    @Override // xk8, dl8
    public final void f(CharSequence charSequence) {
        this.c.a0.P1(charSequence, false);
    }

    @Override // xk8, dl8
    public final boolean h() {
        return false;
    }
}
