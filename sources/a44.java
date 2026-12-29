// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a44 extends t54 {
    public final /* synthetic */ u54 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a44(u54 u54Var) {
        super(u54Var, 1);
        this.d = u54Var;
    }

    @Override // t54, sh9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.j0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // t54, sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        u54 u54Var = this.d;
        n34 n34Var = u54Var.U;
        u54Var.U(n34Var.H0());
        super.b(recyclerView, i, i2);
        v44 v44Var = u54Var.W;
        if (v44Var == null || u54Var.T.getAdapter() != v44Var) {
            return;
        }
        v44 v44Var2 = v44Var.y.a;
        if (v44Var2.J.c0.J || v44Var2.I) {
            return;
        }
        if (n34Var.M0() + 20 > v44Var.b()) {
            u44 u44Var = v44Var.y;
            Objects.requireNonNull(u44Var);
            nm.h3(new xy3(u44Var, (byte) 11));
        }
    }
}
