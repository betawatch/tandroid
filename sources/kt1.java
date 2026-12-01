// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kt1 extends kh8 {
    public final /* synthetic */ a87 a;
    public final /* synthetic */ sr6 b;
    public final /* synthetic */ ov1 c;

    public kt1(ov1 ov1Var, a87 a87Var, sr6 sr6Var) {
        this.c = ov1Var;
        this.a = a87Var;
        this.b = sr6Var;
    }

    @Override // kh8, qh8
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        ov1 ov1Var = this.c;
        if (ov1Var.H5 != this.a) {
            return;
        }
        sr6 sr6Var = this.b;
        if (sr6Var.w || sr6Var.v || sr6Var.u || sjcVar != null) {
            ov1Var.G(sr6Var, sjcVar, z, i2, z2, 0L);
        } else {
            ov1Var.a0.w0();
        }
    }

    @Override // kh8, qh8
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.b7(this.a, null, i, z, true);
    }

    @Override // kh8, qh8
    public final boolean P() {
        ov1 ov1Var = this.c;
        if (ov1Var.a0 == null || !ov1Var.W7()) {
            return false;
        }
        ov1Var.a0.V();
        return true;
    }

    @Override // kh8, qh8
    public final a87 V() {
        a87 a87Var = this.c.H5;
        a87 a87Var2 = this.a;
        if (a87Var == a87Var2) {
            return a87Var2;
        }
        return null;
    }

    @Override // kh8, qh8
    public final void f(CharSequence charSequence) {
        this.c.a0.Q1(charSequence, false);
    }

    @Override // kh8, qh8
    public final boolean h() {
        return false;
    }
}
