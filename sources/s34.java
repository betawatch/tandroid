// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s34 extends n54 {
    public final /* synthetic */ o54 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s34(o54 o54Var) {
        super(o54Var, 1);
        this.d = o54Var;
    }

    @Override // n54, ug9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // n54, ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o54 o54Var = this.d;
        p34 p34Var = o54Var.R;
        o54Var.V(p34Var.H0());
        super.b(recyclerView, i, i2);
        o44 o44Var = o54Var.T;
        if (o44Var == null || o54Var.Q.getAdapter() != o44Var) {
            return;
        }
        o44 o44Var2 = o44Var.y.a;
        if (o44Var2.G.W.G || o44Var2.F) {
            return;
        }
        if (p34Var.M0() + 20 > o44Var.b()) {
            n44 n44Var = o44Var.y;
            Objects.requireNonNull(n44Var);
            bm.f3(new vy3(n44Var, (byte) 7));
        }
    }
}
