// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class qx4 extends ug9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay4 b;

    public /* synthetic */ qx4(ay4 ay4Var, byte b) {
        this.a = b;
        this.b = ay4Var;
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        ay4 ay4Var = this.b;
        switch (b) {
            case 0:
                ay4Var.invalidate();
                break;
            default:
                t7 t7Var = ay4Var.H;
                if (ay4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.w1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
