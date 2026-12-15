// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q34 extends dc5 {
    public final /* synthetic */ p54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q34(p54 p54Var) {
        super(8);
        this.Q = p54Var;
    }

    @Override // sg9
    public final void u0(RecyclerView recyclerView, eh9 eh9Var, int i) {
        try {
            dz3 dz3Var = new dz3((byte) 2, recyclerView.getContext(), this);
            dz3Var.a = i;
            v0(dz3Var);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
