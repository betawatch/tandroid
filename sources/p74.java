// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p74 extends wh5 {
    public final /* synthetic */ n94 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p74(n94 n94Var) {
        super(8);
        this.Q = n94Var;
    }

    @Override // go9
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        try {
            d34 d34Var = new d34((byte) 2, recyclerView.getContext(), this);
            d34Var.a = i;
            v0(d34Var);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
