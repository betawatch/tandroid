// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class q34 extends bc5 {
    public final /* synthetic */ p54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q34(p54 p54Var) {
        super(8);
        this.Q = p54Var;
    }

    @Override // qg9
    public final void u0(RecyclerView recyclerView, ch9 ch9Var, int i) {
        try {
            dz3 dz3Var = new dz3((byte) 2, recyclerView.getContext(), this);
            dz3Var.a = i;
            v0(dz3Var);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
