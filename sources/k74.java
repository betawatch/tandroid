// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k74 extends ph5 {
    public final /* synthetic */ i94 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k74(i94 i94Var) {
        super(8);
        this.Q = i94Var;
    }

    @Override // bo9
    public final void u0(RecyclerView recyclerView, no9 no9Var, int i) {
        try {
            z24 z24Var = new z24((byte) 2, recyclerView.getContext(), this);
            z24Var.a = i;
            v0(z24Var);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
