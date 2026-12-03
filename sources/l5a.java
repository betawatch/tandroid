// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l5a extends l95 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ x6a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l5a(x6a x6aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = x6aVar;
    }

    @Override // zc9
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    ey3 ey3Var = new ey3((byte) 3, recyclerView.getContext(), this);
                    ey3Var.a = i;
                    v0(ey3Var);
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            default:
                try {
                    ey3 ey3Var2 = new ey3((byte) 5, recyclerView.getContext(), this);
                    ey3Var2.a = i;
                    v0(ey3Var2);
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
        }
    }
}
