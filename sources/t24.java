// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t24 extends v95 {
    public final /* synthetic */ s44 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t24(s44 s44Var) {
        super(8);
        this.Q = s44Var;
    }

    @Override // fe9
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
        try {
            gy3 gy3Var = new gy3((byte) 2, recyclerView.getContext(), this);
            gy3Var.a = i;
            v0(gy3Var);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
