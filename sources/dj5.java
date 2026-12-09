// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dj5 implements o3a {
    public final /* synthetic */ ej5 a;

    public dj5(ej5 ej5Var) {
        this.a = ej5Var;
    }

    @Override // o3a
    public final boolean D1(int i) {
        return true;
    }

    @Override // o3a
    public final wn6 E0() {
        return this.a.x.U1;
    }

    @Override // o3a
    public final wn6 Z0() {
        return null;
    }

    @Override // o3a
    public final void p(int i) {
        ej5 ej5Var = this.a;
        fj5 fj5Var = ej5Var.x;
        if (i < 0 || i != ej5Var.n || ej5Var.h) {
            return;
        }
        int i2 = ej5Var.f - 1;
        boolean z = fj5Var.p1.getVisibility() == 0;
        ej5Var.f();
        if (ej5Var.f > i2) {
            fj5Var.E0(i2);
        }
        if (ej5Var.d.e() || !fj5Var.j1.X0()) {
            return;
        }
        fj5Var.p1.e(false, z);
    }

    @Override // o3a
    public final void Y1(ArrayList arrayList) {
    }
}
