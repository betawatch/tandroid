// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bq5 implements vda {
    public final /* synthetic */ cq5 a;

    public bq5(cq5 cq5Var) {
        this.a = cq5Var;
    }

    @Override // vda
    public final mv6 H0() {
        return null;
    }

    @Override // vda
    public final boolean i1(int i) {
        return true;
    }

    @Override // vda
    public final void l(int i) {
        cq5 cq5Var = this.a;
        dq5 dq5Var = cq5Var.x;
        if (i < 0 || i != cq5Var.n || cq5Var.h) {
            return;
        }
        int i2 = cq5Var.f - 1;
        boolean z = dq5Var.s1.getVisibility() == 0;
        cq5Var.f();
        if (cq5Var.f > i2) {
            dq5Var.F0(i2);
        }
        if (cq5Var.d.e() || !dq5Var.m1.Z0()) {
            return;
        }
        dq5Var.s1.e(false, z);
    }

    @Override // vda
    public final mv6 u0() {
        return this.a.x.X1;
    }

    @Override // vda
    public final void l1(ArrayList arrayList) {
    }
}
