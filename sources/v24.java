// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v24 extends q44 {
    public final /* synthetic */ r44 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v24(r44 r44Var) {
        super(r44Var, 1);
        this.d = r44Var;
    }

    @Override // q44, ed9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // q44, ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        r44 r44Var = this.d;
        s24 s24Var = r44Var.R;
        r44Var.V(s24Var.H0());
        super.b(recyclerView, i, i2);
        r34 r34Var = r44Var.T;
        if (r34Var == null || r44Var.Q.getAdapter() != r34Var) {
            return;
        }
        r34 r34Var2 = r34Var.y.a;
        if (r34Var2.G.W.G || r34Var2.F) {
            return;
        }
        if (s24Var.M0() + 20 > r34Var.b()) {
            q34 q34Var = r34Var.y;
            Objects.requireNonNull(q34Var);
            ol.d3(new xx3(q34Var, (byte) 7));
        }
    }
}
