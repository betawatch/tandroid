// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class s25 extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b35 b;

    public /* synthetic */ s25(b35 b35Var, byte b) {
        this.a = b;
        this.b = b35Var;
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        b35 b35Var = this.b;
        switch (b) {
            case 0:
                b35Var.invalidate();
                break;
            default:
                t7 t7Var = b35Var.K;
                if (b35Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    an.x1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
