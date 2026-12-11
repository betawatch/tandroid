// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class du1 extends nk8 {
    public final /* synthetic */ ca7 a;
    public final /* synthetic */ vt6 b;
    public final /* synthetic */ hw1 c;

    public du1(hw1 hw1Var, ca7 ca7Var, vt6 vt6Var) {
        this.c = hw1Var;
        this.a = ca7Var;
        this.b = vt6Var;
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        hw1 hw1Var = this.c;
        if (hw1Var.H5 != this.a) {
            return;
        }
        vt6 vt6Var = this.b;
        if (vt6Var.w || vt6Var.v || vt6Var.u || wmcVar != null) {
            hw1Var.H(vt6Var, wmcVar, z, i2, z2, 0L);
        } else {
            hw1Var.a0.v0();
        }
    }

    @Override // nk8, uk8
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.d7(this.a, null, i, z, true);
    }

    @Override // nk8, uk8
    public final boolean P() {
        hw1 hw1Var = this.c;
        if (hw1Var.a0 == null || !hw1Var.Y7()) {
            return false;
        }
        hw1Var.a0.V();
        return true;
    }

    @Override // nk8, uk8
    public final ca7 V() {
        ca7 ca7Var = this.c.H5;
        ca7 ca7Var2 = this.a;
        if (ca7Var == ca7Var2) {
            return ca7Var2;
        }
        return null;
    }

    @Override // nk8, uk8
    public final void f(CharSequence charSequence) {
        this.c.a0.P1(charSequence, false);
    }

    @Override // nk8, uk8
    public final boolean h() {
        return false;
    }
}
