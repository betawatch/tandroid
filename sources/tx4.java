// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class tx4 extends xg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy4 b;

    public /* synthetic */ tx4(dy4 dy4Var, byte b) {
        this.a = b;
        this.b = dy4Var;
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        dy4 dy4Var = this.b;
        switch (b) {
            case 0:
                dy4Var.invalidate();
                break;
            default:
                t7 t7Var = dy4Var.H;
                if (dy4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.w1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
