// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n34 extends yb5 {
    public final /* synthetic */ m54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n34(m54 m54Var) {
        super(8);
        this.Q = m54Var;
    }

    @Override // mg9
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        try {
            az3 az3Var = new az3((byte) 2, recyclerView.getContext(), this);
            az3Var.a = i;
            v0(az3Var);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
