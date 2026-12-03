// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jh5 implements a1a {
    public final /* synthetic */ kh5 a;

    public jh5(kh5 kh5Var) {
        this.a = kh5Var;
    }

    @Override // a1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // a1a
    public final zl6 D0() {
        return this.a.x.U1;
    }

    @Override // a1a
    public final zl6 a1() {
        return null;
    }

    @Override // a1a
    public final void o(int i) {
        kh5 kh5Var = this.a;
        lh5 lh5Var = kh5Var.x;
        if (i < 0 || i != kh5Var.n || kh5Var.h) {
            return;
        }
        int i2 = kh5Var.f - 1;
        boolean z = lh5Var.p1.getVisibility() == 0;
        kh5Var.f();
        if (kh5Var.f > i2) {
            lh5Var.E0(i2);
        }
        if (kh5Var.d.e() || !lh5Var.j1.W0()) {
            return;
        }
        lh5Var.p1.e(false, z);
    }

    @Override // a1a
    public final void X1(ArrayList arrayList) {
    }
}
