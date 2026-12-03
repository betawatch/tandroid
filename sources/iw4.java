// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class iw4 extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw4 b;

    public /* synthetic */ iw4(rw4 rw4Var, byte b) {
        this.a = b;
        this.b = rw4Var;
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        rw4 rw4Var = this.b;
        switch (b) {
            case 0:
                rw4Var.invalidate();
                break;
            default:
                r7 r7Var = rw4Var.H;
                if (rw4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    ol.u1(r7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
