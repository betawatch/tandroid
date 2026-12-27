// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u64 extends rh5 {
    public final /* synthetic */ j94 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u64(j94 j94Var) {
        super(5);
        this.Q = j94Var;
    }

    @Override // rh5, xh6, ap9
    public final int n0(int i, vl2 vl2Var, mp9 mp9Var) {
        int n0 = super.n0(i, vl2Var, mp9Var);
        j94 j94Var = this.Q;
        if (n0 != 0 && j94Var.H0.getScrollState() == 1) {
            j94Var.b2 = false;
            j94Var.Y();
        }
        if (j94Var.X0 == null) {
            d74 d74Var = new d74(j94Var, j94Var.g1, j94Var.x1.a(), j94Var.x1.f(), (byte) 0);
            j94Var.X0 = d74Var;
            d74Var.a();
        }
        j94Var.X0.b();
        return n0;
    }

    @Override // ap9
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        try {
            zh6 zh6Var = new zh6(recyclerView.getContext(), 2);
            zh6Var.a = i;
            v0(zh6Var);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
