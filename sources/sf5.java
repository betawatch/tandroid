// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sf5 implements iz9 {
    public final /* synthetic */ tf5 a;

    public sf5(tf5 tf5Var) {
        this.a = tf5Var;
    }

    @Override // iz9
    public final boolean C1(int i) {
        return true;
    }

    @Override // iz9
    public final ik6 D0() {
        return this.a.x.Y1;
    }

    @Override // iz9
    public final ik6 Z0() {
        return null;
    }

    @Override // iz9
    public final void p(int i) {
        tf5 tf5Var = this.a;
        uf5 uf5Var = tf5Var.x;
        if (i < 0 || i != tf5Var.n || tf5Var.h) {
            return;
        }
        int i2 = tf5Var.f - 1;
        boolean z = uf5Var.t1.getVisibility() == 0;
        tf5Var.f();
        if (tf5Var.f > i2) {
            uf5Var.K0(i2);
        }
        if (tf5Var.d.e() || !uf5Var.n1.V0()) {
            return;
        }
        uf5Var.t1.e(false, z);
    }

    @Override // iz9
    public final void X1(ArrayList arrayList) {
    }
}
