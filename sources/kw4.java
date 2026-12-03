// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class kw4 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw4 b;

    public /* synthetic */ kw4(tw4 tw4Var, byte b) {
        this.a = b;
        this.b = tw4Var;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        tw4 tw4Var = this.b;
        switch (b) {
            case 0:
                tw4Var.invalidate();
                break;
            default:
                r7 r7Var = tw4Var.H;
                if (tw4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    pl.v1(r7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
