// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ku4 extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu4 b;

    public /* synthetic */ ku4(tu4 tu4Var, byte b) {
        this.a = b;
        this.b = tu4Var;
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        tu4 tu4Var = this.b;
        switch (b) {
            case 0:
                tu4Var.invalidate();
                break;
            default:
                t7 t7Var = tu4Var.K;
                if (tu4Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    pm.x1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
