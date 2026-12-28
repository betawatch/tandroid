// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ty4 extends ag9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cz4 b;

    public /* synthetic */ ty4(cz4 cz4Var, byte b) {
        this.a = b;
        this.b = cz4Var;
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        cz4 cz4Var = this.b;
        switch (b) {
            case 0:
                cz4Var.invalidate();
                break;
            default:
                r7 r7Var = cz4Var.K;
                if (cz4Var.n.M1 && r7Var != null && r7Var.getSearchField() != null) {
                    nm.x1(r7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
