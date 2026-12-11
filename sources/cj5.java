// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cj5 implements f3a {
    public final /* synthetic */ dj5 a;

    public cj5(dj5 dj5Var) {
        this.a = dj5Var;
    }

    @Override // f3a
    public final boolean A1(int i) {
        return true;
    }

    @Override // f3a
    public final vn6 D0() {
        return this.a.x.U1;
    }

    @Override // f3a
    public final vn6 W0() {
        return null;
    }

    @Override // f3a
    public final void o(int i) {
        dj5 dj5Var = this.a;
        ej5 ej5Var = dj5Var.x;
        if (i < 0 || i != dj5Var.n || dj5Var.h) {
            return;
        }
        int i2 = dj5Var.f - 1;
        boolean z = ej5Var.p1.getVisibility() == 0;
        dj5Var.f();
        if (dj5Var.f > i2) {
            ej5Var.E0(i2);
        }
        if (dj5Var.d.e() || !ej5Var.j1.X0()) {
            return;
        }
        ej5Var.p1.e(false, z);
    }

    @Override // f3a
    public final void X1(ArrayList arrayList) {
    }
}
