// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class tu4 extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv4 b;

    public /* synthetic */ tu4(cv4 cv4Var, byte b) {
        this.a = b;
        this.b = cv4Var;
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        cv4 cv4Var = this.b;
        switch (b) {
            case 0:
                cv4Var.invalidate();
                break;
            default:
                r7 r7Var = cv4Var.H;
                if (cv4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    hl.u1(r7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
