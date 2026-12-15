// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ox4 extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx4 b;

    public /* synthetic */ ox4(yx4 yx4Var, byte b) {
        this.a = b;
        this.b = yx4Var;
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        yx4 yx4Var = this.b;
        switch (b) {
            case 0:
                yx4Var.invalidate();
                break;
            default:
                t7 t7Var = yx4Var.H;
                if (yx4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.w1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
