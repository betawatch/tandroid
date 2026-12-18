// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class v15 extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e25 b;

    public /* synthetic */ v15(e25 e25Var, byte b) {
        this.a = b;
        this.b = e25Var;
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        e25 e25Var = this.b;
        switch (b) {
            case 0:
                e25Var.invalidate();
                break;
            default:
                t7 t7Var = e25Var.K;
                if (e25Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    cm.w1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
