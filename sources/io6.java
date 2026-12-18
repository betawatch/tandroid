// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class io6 extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo6 b;

    public /* synthetic */ io6(vo6 vo6Var, byte b) {
        this.a = b;
        this.b = vo6Var;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        vo6 vo6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && vo6Var.x0 && vo6Var.y0) {
                    cm.w1(vo6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                vo6Var.Q = z;
                if (!z && vo6Var.L != null) {
                    vo6Var.L = null;
                    break;
                }
                break;
        }
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                vo6 vo6Var = this.b;
                vo6Var.V0(false);
                if (vo6Var.L != null) {
                    vo6Var.N += i2;
                    break;
                }
                break;
        }
    }
}
