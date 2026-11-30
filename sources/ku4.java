// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ku4 extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu4 b;

    public /* synthetic */ ku4(tu4 tu4Var, byte b) {
        this.a = b;
        this.b = tu4Var;
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        tu4 tu4Var = this.b;
        switch (b) {
            case 0:
                tu4Var.invalidate();
                break;
            default:
                r7 r7Var = tu4Var.H;
                if (tu4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    gl.u1(r7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
