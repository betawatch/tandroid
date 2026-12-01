// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qv5 extends oc9 {
    public final /* synthetic */ b86 a;
    public final /* synthetic */ dw5 b;

    public qv5(dw5 dw5Var, b86 b86Var) {
        this.b = dw5Var;
        this.a = b86Var;
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dw5 dw5Var = this.b;
        dw5Var.D0();
        if (!dw5Var.H1 || dw5Var.G1) {
            return;
        }
        if (dw5Var.I1 - this.a.M0() < 10) {
            dw5Var.z0();
        }
    }
}
