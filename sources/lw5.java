// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lw5 extends fd9 {
    public final /* synthetic */ w86 a;
    public final /* synthetic */ yw5 b;

    public lw5(yw5 yw5Var, w86 w86Var) {
        this.b = yw5Var;
        this.a = w86Var;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        yw5 yw5Var = this.b;
        yw5Var.D0();
        if (!yw5Var.H1 || yw5Var.G1) {
            return;
        }
        if (yw5Var.I1 - this.a.M0() < 10) {
            yw5Var.z0();
        }
    }
}
