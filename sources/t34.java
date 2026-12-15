// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class t34 extends o54 {
    public final /* synthetic */ p54 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t34(p54 p54Var) {
        super(p54Var, 1);
        this.d = p54Var;
    }

    @Override // o54, vg9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // o54, vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        p54 p54Var = this.d;
        q34 q34Var = p54Var.R;
        p54Var.V(q34Var.H0());
        super.b(recyclerView, i, i2);
        p44 p44Var = p54Var.T;
        if (p44Var == null || p54Var.Q.getAdapter() != p44Var) {
            return;
        }
        p44 p44Var2 = p44Var.y.a;
        if (p44Var2.G.W.G || p44Var2.F) {
            return;
        }
        if (q34Var.M0() + 20 > p44Var.b()) {
            o44 o44Var = p44Var.y;
            Objects.requireNonNull(o44Var);
            bm.f3(new wy3(o44Var, (byte) 7));
        }
    }
}
