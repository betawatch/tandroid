// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class dx4 extends yf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx4 b;

    public /* synthetic */ dx4(mx4 mx4Var, byte b) {
        this.a = b;
        this.b = mx4Var;
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        mx4 mx4Var = this.b;
        switch (b) {
            case 0:
                mx4Var.invalidate();
                break;
            default:
                t7 t7Var = mx4Var.H;
                if (mx4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.w1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
