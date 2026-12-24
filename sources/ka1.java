// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ka1 implements io9 {
    public final /* synthetic */ uo9 a;
    public final /* synthetic */ la1 b;

    public ka1(la1 la1Var, uo9 uo9Var) {
        this.b = la1Var;
        this.a = uo9Var;
    }

    @Override // io9
    public final void d(int i, View view) {
        ab1 ab1Var = this.b.f;
        uo9 uo9Var = this.a;
        ma1 ma1Var = (ma1) uo9Var.getAdapter();
        ta1 ta1Var = (ta1) ma1Var.e.get(i);
        if (view instanceof d2b) {
            int i2 = ab1.K;
            ab1Var.c(ta1Var, (va1) ma1Var, uo9Var);
        } else {
            pa1 pa1Var = ab1Var.J;
            if (pa1Var != null) {
                pa1Var.h(ta1Var.c, ta1Var.d, false);
            }
        }
    }
}
