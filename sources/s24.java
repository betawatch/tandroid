// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s24 extends l95 {
    public final /* synthetic */ r44 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s24(r44 r44Var) {
        super(8);
        this.Q = r44Var;
    }

    @Override // zc9
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        try {
            ey3 ey3Var = new ey3((byte) 2, recyclerView.getContext(), this);
            ey3Var.a = i;
            v0(ey3Var);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
