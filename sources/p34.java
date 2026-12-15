// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class p34 extends ac5 {
    public final /* synthetic */ o54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p34(o54 o54Var) {
        super(8);
        this.Q = o54Var;
    }

    @Override // pg9
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        try {
            cz3 cz3Var = new cz3((byte) 2, recyclerView.getContext(), this);
            cz3Var.a = i;
            v0(cz3Var);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
