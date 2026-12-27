// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n74 extends h94 {
    public final /* synthetic */ i94 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n74(i94 i94Var) {
        super(i94Var, 1);
        this.d = i94Var;
    }

    @Override // h94, go9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.j0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // h94, go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i94 i94Var = this.d;
        k74 k74Var = i94Var.U;
        i94Var.U(k74Var.H0());
        super.b(recyclerView, i, i2);
        i84 i84Var = i94Var.W;
        if (i84Var == null || i94Var.T.getAdapter() != i84Var) {
            return;
        }
        i84 i84Var2 = i84Var.y.a;
        if (i84Var2.J.c0.J || i84Var2.I) {
            return;
        }
        if (k74Var.M0() + 20 > i84Var.b()) {
            h84 h84Var = i84Var.y;
            Objects.requireNonNull(h84Var);
            an.h3(new f24((Object) h84Var, (byte) 9));
        }
    }
}
