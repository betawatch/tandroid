// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g24 extends v34 {
    public final /* synthetic */ w34 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g24(w34 w34Var) {
        super(w34Var, 1);
        this.d = w34Var;
    }

    @Override // v34, hc9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.j0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // v34, hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        w34 w34Var = this.d;
        t14 t14Var = w34Var.U;
        w34Var.U(t14Var.H0());
        super.b(recyclerView, i, i2);
        z24 z24Var = w34Var.W;
        if (z24Var == null || w34Var.T.getAdapter() != z24Var) {
            return;
        }
        z24 z24Var2 = z24Var.y.a;
        if (z24Var2.J.c0.J || z24Var2.I) {
            return;
        }
        if (t14Var.M0() + 20 > z24Var.b()) {
            y24 y24Var = z24Var.y;
            Objects.requireNonNull(y24Var);
            pm.h3(new xx3((Object) y24Var, (byte) 8));
        }
    }
}
