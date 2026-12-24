// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p34 extends jc5 {
    public final /* synthetic */ n54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p34(n54 n54Var) {
        super(8);
        this.Q = n54Var;
    }

    @Override // ni9
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        try {
            dz3 dz3Var = new dz3((byte) 2, recyclerView.getContext(), this);
            dz3Var.a = i;
            v0(dz3Var);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
