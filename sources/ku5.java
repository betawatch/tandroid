// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ku5 extends na9 {
    public final /* synthetic */ v66 a;
    public final /* synthetic */ wu5 b;

    public ku5(wu5 wu5Var, v66 v66Var) {
        this.b = wu5Var;
        this.a = v66Var;
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wu5 wu5Var = this.b;
        wu5Var.J0();
        if (!wu5Var.L1 || wu5Var.K1) {
            return;
        }
        if (wu5Var.M1 - this.a.M0() < 10) {
            wu5Var.F0();
        }
    }
}
