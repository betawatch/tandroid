// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i24 extends gb5 {
    public final /* synthetic */ y44 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i24(y44 y44Var) {
        super(5);
        this.Q = y44Var;
    }

    @Override // gb5, pa6, kf9
    public final int n0(int i, mj2 mj2Var, wf9 wf9Var) {
        int n0 = super.n0(i, mj2Var, wf9Var);
        y44 y44Var = this.Q;
        if (n0 != 0 && y44Var.E0.getScrollState() == 1) {
            y44Var.Y1 = false;
            y44Var.Z();
        }
        if (y44Var.U0 == null) {
            r24 r24Var = new r24(y44Var, y44Var.d1, y44Var.u1.a(), y44Var.u1.f(), (byte) 0);
            y44Var.U0 = r24Var;
            r24Var.a();
        }
        y44Var.U0.b();
        return n0;
    }

    @Override // kf9
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        try {
            ra6 ra6Var = new ra6(recyclerView.getContext(), 2);
            ra6Var.a = i;
            v0(ra6Var);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
