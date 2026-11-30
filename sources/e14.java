// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e14 extends z24 {
    public final /* synthetic */ a34 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e14(a34 a34Var) {
        super(a34Var, 1);
        this.d = a34Var;
    }

    @Override // z24, kb9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // z24, kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a34 a34Var = this.d;
        b14 b14Var = a34Var.R;
        a34Var.U(b14Var.H0());
        super.b(recyclerView, i, i2);
        a24 a24Var = a34Var.T;
        if (a24Var == null || a34Var.Q.getAdapter() != a24Var) {
            return;
        }
        a24 a24Var2 = a24Var.y.a;
        if (a24Var2.G.W.G || a24Var2.F) {
            return;
        }
        if (b14Var.M0() + 20 > a24Var.b()) {
            z14 z14Var = a24Var.y;
            Objects.requireNonNull(z14Var);
            hl.d3(new xw3(z14Var, (byte) 5));
        }
    }
}
