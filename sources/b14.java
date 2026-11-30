// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b14 extends w24 {
    public final /* synthetic */ x24 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b14(x24 x24Var) {
        super(x24Var, 1);
        this.d = x24Var;
    }

    @Override // w24, da9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // w24, da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        x24 x24Var = this.d;
        y04 y04Var = x24Var.R;
        x24Var.U(y04Var.H0());
        super.b(recyclerView, i, i2);
        x14 x14Var = x24Var.T;
        if (x14Var == null || x24Var.Q.getAdapter() != x14Var) {
            return;
        }
        x14 x14Var2 = x14Var.y.a;
        if (x14Var2.G.W.G || x14Var2.F) {
            return;
        }
        if (y04Var.M0() + 20 > x14Var.b()) {
            w14 w14Var = x14Var.y;
            Objects.requireNonNull(w14Var);
            gl.d3(new uw3(w14Var, (byte) 5));
        }
    }
}
