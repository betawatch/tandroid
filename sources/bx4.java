// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class bx4 extends pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx4 b;

    public /* synthetic */ bx4(kx4 kx4Var, byte b) {
        this.a = b;
        this.b = kx4Var;
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        kx4 kx4Var = this.b;
        switch (b) {
            case 0:
                kx4Var.invalidate();
                break;
            default:
                t7 t7Var = kx4Var.H;
                if (kx4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    am.w1(t7Var.getSearchContainer());
                    break;
                }
                break;
        }
    }
}
