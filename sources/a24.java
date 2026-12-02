// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class a24 extends v34 {
    public final /* synthetic */ w34 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a24(w34 w34Var) {
        super(w34Var, 1);
        this.d = w34Var;
    }

    @Override // v34, pc9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // v34, pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        w34 w34Var = this.d;
        x14 x14Var = w34Var.R;
        w34Var.V(x14Var.H0());
        super.b(recyclerView, i, i2);
        w24 w24Var = w34Var.T;
        if (w24Var == null || w34Var.Q.getAdapter() != w24Var) {
            return;
        }
        w24 w24Var2 = w24Var.y.a;
        if (w24Var2.G.W.G || w24Var2.F) {
            return;
        }
        if (x14Var.M0() + 20 > w24Var.b()) {
            v24 v24Var = w24Var.y;
            Objects.requireNonNull(v24Var);
            gl.d3(new zw3(v24Var, (byte) 8));
        }
    }
}
