// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ew4 extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw4 b;

    public /* synthetic */ ew4(nw4 nw4Var, byte b) {
        this.a = b;
        this.b = nw4Var;
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        nw4 nw4Var = this.b;
        switch (b) {
            case 0:
                nw4Var.invalidate();
                break;
            default:
                t7 t7Var = nw4Var.K;
                if (nw4Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    pm.x1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
