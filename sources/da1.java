// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class da1 implements dn9 {
    public final /* synthetic */ pn9 a;
    public final /* synthetic */ ea1 b;

    public da1(ea1 ea1Var, pn9 pn9Var) {
        this.b = ea1Var;
        this.a = pn9Var;
    }

    @Override // dn9
    public final void e(int i, View view) {
        ta1 ta1Var = this.b.f;
        pn9 pn9Var = this.a;
        fa1 fa1Var = (fa1) pn9Var.getAdapter();
        ma1 ma1Var = (ma1) fa1Var.e.get(i);
        if (view instanceof w0b) {
            int i2 = ta1.K;
            ta1Var.c(ma1Var, (oa1) fa1Var, pn9Var);
        } else {
            ia1 ia1Var = ta1Var.J;
            if (ia1Var != null) {
                ia1Var.f(ma1Var.c, ma1Var.d, false);
            }
        }
    }
}
