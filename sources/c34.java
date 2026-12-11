// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c34 extends x44 {
    public final /* synthetic */ y44 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c34(y44 y44Var) {
        super(y44Var, 1);
        this.d = y44Var;
    }

    @Override // x44, pf9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // x44, pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        y44 y44Var = this.d;
        z24 z24Var = y44Var.R;
        y44Var.V(z24Var.H0());
        super.b(recyclerView, i, i2);
        y34 y34Var = y44Var.T;
        if (y34Var == null || y44Var.Q.getAdapter() != y34Var) {
            return;
        }
        y34 y34Var2 = y34Var.y.a;
        if (y34Var2.G.W.G || y34Var2.F) {
            return;
        }
        if (z24Var.M0() + 20 > y34Var.b()) {
            x34 x34Var = y34Var.y;
            Objects.requireNonNull(x34Var);
            am.f3(new fy3(x34Var, (byte) 7));
        }
    }
}
