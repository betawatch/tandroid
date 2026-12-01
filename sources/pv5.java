// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pv5 extends pc9 {
    public final /* synthetic */ a86 a;
    public final /* synthetic */ cw5 b;

    public pv5(cw5 cw5Var, a86 a86Var) {
        this.b = cw5Var;
        this.a = a86Var;
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        cw5 cw5Var = this.b;
        cw5Var.D0();
        if (!cw5Var.H1 || cw5Var.G1) {
            return;
        }
        if (cw5Var.I1 - this.a.M0() < 10) {
            cw5Var.z0();
        }
    }
}
