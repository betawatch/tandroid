// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oe5 implements by9 {
    public final /* synthetic */ pe5 a;

    public oe5(pe5 pe5Var) {
        this.a = pe5Var;
    }

    @Override // by9
    public final boolean C1(int i) {
        return true;
    }

    @Override // by9
    public final ej6 D0() {
        return this.a.x.Y1;
    }

    @Override // by9
    public final ej6 Z0() {
        return null;
    }

    @Override // by9
    public final void p(int i) {
        pe5 pe5Var = this.a;
        qe5 qe5Var = pe5Var.x;
        if (i < 0 || i != pe5Var.n || pe5Var.h) {
            return;
        }
        int i2 = pe5Var.f - 1;
        boolean z = qe5Var.t1.getVisibility() == 0;
        pe5Var.f();
        if (pe5Var.f > i2) {
            qe5Var.K0(i2);
        }
        if (pe5Var.d.e() || !qe5Var.n1.V0()) {
            return;
        }
        qe5Var.t1.e(false, z);
    }

    @Override // by9
    public final void X1(ArrayList arrayList) {
    }
}
