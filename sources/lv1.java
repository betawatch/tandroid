// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lv1 extends ss8 {
    public final /* synthetic */ hh7 a;
    public final /* synthetic */ f17 b;
    public final /* synthetic */ qx1 c;

    public lv1(qx1 qx1Var, hh7 hh7Var, f17 f17Var) {
        this.c = qx1Var;
        this.a = hh7Var;
        this.b = f17Var;
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        qx1 qx1Var = this.c;
        if (qx1Var.M5 != this.a) {
            return;
        }
        f17 f17Var = this.b;
        if (f17Var.w || f17Var.v || f17Var.u || dieVar != null) {
            qx1Var.K(f17Var, dieVar, z, i2, z2, 0L);
        } else {
            qx1Var.e0.x0();
        }
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.m7(this.a, null, i, z, true);
    }

    @Override // ss8, ys8
    public final boolean P() {
        qx1 qx1Var = this.c;
        if (qx1Var.e0 == null || !qx1Var.g8()) {
            return false;
        }
        qx1Var.e0.W();
        return true;
    }

    @Override // ss8, ys8
    public final hh7 V() {
        hh7 hh7Var = this.c.M5;
        hh7 hh7Var2 = this.a;
        if (hh7Var == hh7Var2) {
            return hh7Var2;
        }
        return null;
    }

    @Override // ss8, ys8
    public final void f(CharSequence charSequence) {
        this.c.e0.W1(charSequence, false);
    }

    @Override // ss8, ys8
    public final boolean h() {
        return false;
    }
}
