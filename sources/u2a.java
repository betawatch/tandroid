// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u2a extends m75 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ g4a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u2a(g4a g4aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = g4aVar;
    }

    @Override // ia9
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    gx3 gx3Var = new gx3((byte) 3, recyclerView.getContext(), this);
                    gx3Var.a = i;
                    v0(gx3Var);
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            default:
                try {
                    gx3 gx3Var2 = new gx3((byte) 5, recyclerView.getContext(), this);
                    gx3Var2.a = i;
                    v0(gx3Var2);
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
        }
    }
}
