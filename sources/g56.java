// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g56 extends fp9 {
    public final /* synthetic */ xh6 a;
    public final /* synthetic */ s56 b;

    public g56(s56 s56Var, xh6 xh6Var) {
        this.b = s56Var;
        this.a = xh6Var;
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        s56 s56Var = this.b;
        s56Var.E0();
        if (!s56Var.K1 || s56Var.J1) {
            return;
        }
        if (s56Var.L1 - this.a.M0() < 10) {
            s56Var.A0();
        }
    }
}
