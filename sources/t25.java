// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class t25 extends fp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c35 b;

    public /* synthetic */ t25(c35 c35Var, byte b) {
        this.a = b;
        this.b = c35Var;
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        c35 c35Var = this.b;
        switch (b) {
            case 0:
                c35Var.invalidate();
                break;
            default:
                t7 t7Var = c35Var.K;
                if (c35Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    an.x1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
