// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tw5 extends ke9 {
    public final /* synthetic */ g96 a;
    public final /* synthetic */ gx5 b;

    public tw5(gx5 gx5Var, g96 g96Var) {
        this.b = gx5Var;
        this.a = g96Var;
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        gx5 gx5Var = this.b;
        gx5Var.D0();
        if (!gx5Var.H1 || gx5Var.G1) {
            return;
        }
        if (gx5Var.I1 - this.a.M0() < 10) {
            gx5Var.z0();
        }
    }
}
