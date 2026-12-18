// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uo5 implements hca {
    public final /* synthetic */ vo5 a;

    public uo5(vo5 vo5Var) {
        this.a = vo5Var;
    }

    @Override // hca
    public final cu6 A0() {
        return this.a.x.X1;
    }

    @Override // hca
    public final boolean B1(int i) {
        return true;
    }

    @Override // hca
    public final cu6 c1() {
        return null;
    }

    @Override // hca
    public final void o(int i) {
        vo5 vo5Var = this.a;
        wo5 wo5Var = vo5Var.x;
        if (i < 0 || i != vo5Var.n || vo5Var.h) {
            return;
        }
        int i2 = vo5Var.f - 1;
        boolean z = wo5Var.s1.getVisibility() == 0;
        vo5Var.f();
        if (vo5Var.f > i2) {
            wo5Var.E0(i2);
        }
        if (vo5Var.d.e() || !wo5Var.m1.Y0()) {
            return;
        }
        wo5Var.s1.e(false, z);
    }

    @Override // hca
    public final void V1(ArrayList arrayList) {
    }
}
