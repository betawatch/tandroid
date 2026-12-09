// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b34 extends gb5 {
    public final /* synthetic */ a54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b34(a54 a54Var) {
        super(8);
        this.Q = a54Var;
    }

    @Override // tf9
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        try {
            oy3 oy3Var = new oy3((byte) 2, recyclerView.getContext(), this);
            oy3Var.a = i;
            v0(oy3Var);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
