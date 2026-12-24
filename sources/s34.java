// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s34 extends m54 {
    public final /* synthetic */ n54 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s34(n54 n54Var) {
        super(n54Var, 1);
        this.d = n54Var;
    }

    @Override // m54, si9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // m54, si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        n54 n54Var = this.d;
        p34 p34Var = n54Var.R;
        n54Var.U(p34Var.H0());
        super.b(recyclerView, i, i2);
        n44 n44Var = n54Var.T;
        if (n44Var == null || n54Var.Q.getAdapter() != n44Var) {
            return;
        }
        n44 n44Var2 = n44Var.y.a;
        if (n44Var2.G.W.G || n44Var2.F) {
            return;
        }
        if (p34Var.M0() + 20 > n44Var.b()) {
            m44 m44Var = n44Var.y;
            Objects.requireNonNull(m44Var);
            bm.g3(new nz3((Object) m44Var, (byte) 5));
        }
    }
}
