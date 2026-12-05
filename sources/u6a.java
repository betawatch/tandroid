// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u6a extends v95 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ g8a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u6a(g8a g8aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = g8aVar;
    }

    @Override // fe9
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    gy3 gy3Var = new gy3((byte) 3, recyclerView.getContext(), this);
                    gy3Var.a = i;
                    v0(gy3Var);
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            default:
                try {
                    gy3 gy3Var2 = new gy3((byte) 5, recyclerView.getContext(), this);
                    gy3Var2.a = i;
                    v0(gy3Var2);
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
        }
    }
}
