// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dy5 extends yf9 {
    public final /* synthetic */ ra6 a;
    public final /* synthetic */ py5 b;

    public dy5(py5 py5Var, ra6 ra6Var) {
        this.b = py5Var;
        this.a = ra6Var;
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        py5 py5Var = this.b;
        py5Var.D0();
        if (!py5Var.H1 || py5Var.G1) {
            return;
        }
        if (py5Var.I1 - this.a.M0() < 10) {
            py5Var.z0();
        }
    }
}
