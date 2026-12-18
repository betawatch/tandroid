// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t54 extends tg5 {
    public final /* synthetic */ i84 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t54(i84 i84Var) {
        super(5);
        this.Q = i84Var;
    }

    @Override // tg5, ug6, nn9
    public final int n0(int i, bl2 bl2Var, zn9 zn9Var) {
        int n0 = super.n0(i, bl2Var, zn9Var);
        i84 i84Var = this.Q;
        if (n0 != 0 && i84Var.H0.getScrollState() == 1) {
            i84Var.b2 = false;
            i84Var.Y();
        }
        if (i84Var.X0 == null) {
            c64 c64Var = new c64(i84Var, i84Var.g1, i84Var.x1.a(), i84Var.x1.f(), (byte) 0);
            i84Var.X0 = c64Var;
            c64Var.a();
        }
        i84Var.X0.b();
        return n0;
    }

    @Override // nn9
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        try {
            wg6 wg6Var = new wg6(recyclerView.getContext(), 2);
            wg6Var.a = i;
            v0(wg6Var);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
