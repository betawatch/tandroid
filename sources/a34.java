// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a34 extends v44 {
    public final /* synthetic */ w44 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a34(w44 w44Var) {
        super(w44Var, 1);
        this.d = w44Var;
    }

    @Override // v44, ue9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // v44, ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        w44 w44Var = this.d;
        x24 x24Var = w44Var.R;
        w44Var.V(x24Var.H0());
        super.b(recyclerView, i, i2);
        w34 w34Var = w44Var.T;
        if (w34Var == null || w44Var.Q.getAdapter() != w34Var) {
            return;
        }
        w34 w34Var2 = w34Var.y.a;
        if (w34Var2.G.W.G || w34Var2.F) {
            return;
        }
        if (x24Var.M0() + 20 > w34Var.b()) {
            v34 v34Var = w34Var.y;
            Objects.requireNonNull(v34Var);
            ul.e3(new dy3(v34Var, (byte) 7));
        }
    }
}
