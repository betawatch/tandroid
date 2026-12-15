// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class rx4 extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by4 b;

    public /* synthetic */ rx4(by4 by4Var, byte b) {
        this.a = b;
        this.b = by4Var;
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        by4 by4Var = this.b;
        switch (b) {
            case 0:
                by4Var.invalidate();
                break;
            default:
                t7 t7Var = by4Var.H;
                if (by4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.w1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
