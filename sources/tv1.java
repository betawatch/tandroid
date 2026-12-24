// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tv1 extends wt8 {
    public final /* synthetic */ fi7 a;
    public final /* synthetic */ a27 b;
    public final /* synthetic */ yx1 c;

    public tv1(yx1 yx1Var, fi7 fi7Var, a27 a27Var) {
        this.c = yx1Var;
        this.a = fi7Var;
        this.b = a27Var;
    }

    @Override // wt8, cu8
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        yx1 yx1Var = this.c;
        if (yx1Var.L5 != this.a) {
            return;
        }
        a27 a27Var = this.b;
        if (a27Var.w || a27Var.v || a27Var.u || n0dVar != null) {
            yx1Var.L(a27Var, n0dVar, z, i2, z2, 0L);
        } else {
            yx1Var.e0.x0();
        }
    }

    @Override // wt8, cu8
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.j7(this.a, null, i, z, true);
    }

    @Override // wt8, cu8
    public final boolean P() {
        yx1 yx1Var = this.c;
        if (yx1Var.e0 == null || !yx1Var.c8()) {
            return false;
        }
        yx1Var.e0.W();
        return true;
    }

    @Override // wt8, cu8
    public final fi7 V() {
        fi7 fi7Var = this.c.L5;
        fi7 fi7Var2 = this.a;
        if (fi7Var == fi7Var2) {
            return fi7Var2;
        }
        return null;
    }

    @Override // wt8, cu8
    public final void f(CharSequence charSequence) {
        this.c.e0.W1(charSequence, false);
    }

    @Override // wt8, cu8
    public final boolean h() {
        return false;
    }
}
