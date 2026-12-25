// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lha extends wh5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ xia R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lha(xia xiaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = xiaVar;
    }

    @Override // go9
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    d34 d34Var = new d34((byte) 3, recyclerView.getContext(), this);
                    d34Var.a = i;
                    v0(d34Var);
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            default:
                try {
                    d34 d34Var2 = new d34((byte) 5, recyclerView.getContext(), this);
                    d34Var2.a = i;
                    v0(d34Var2);
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }
}
