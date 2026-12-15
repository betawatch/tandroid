// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cz5 extends xg9 {
    public final /* synthetic */ qb6 a;
    public final /* synthetic */ oz5 b;

    public cz5(oz5 oz5Var, qb6 qb6Var) {
        this.b = oz5Var;
        this.a = qb6Var;
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        oz5 oz5Var = this.b;
        oz5Var.D0();
        if (!oz5Var.H1 || oz5Var.G1) {
            return;
        }
        if (oz5Var.I1 - this.a.M0() < 10) {
            oz5Var.z0();
        }
    }
}
