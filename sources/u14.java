// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u14 extends m75 {
    public final /* synthetic */ t34 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u14(t34 t34Var) {
        super(8);
        this.Q = t34Var;
    }

    @Override // ia9
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        try {
            gx3 gx3Var = new gx3((byte) 2, recyclerView.getContext(), this);
            gx3Var.a = i;
            v0(gx3Var);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
