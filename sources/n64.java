// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n64 extends h84 {
    public final /* synthetic */ i84 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n64(i84 i84Var) {
        super(i84Var, 1);
        this.d = i84Var;
    }

    @Override // h84, sn9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.j0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // h84, sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i84 i84Var = this.d;
        k64 k64Var = i84Var.U;
        i84Var.U(k64Var.H0());
        super.b(recyclerView, i, i2);
        i74 i74Var = i84Var.W;
        if (i74Var == null || i84Var.T.getAdapter() != i74Var || i74Var.y.a() || i74Var.y.a.I) {
            return;
        }
        if (k64Var.M0() + 20 > i74Var.b()) {
            h74 h74Var = i74Var.y;
            Objects.requireNonNull(h74Var);
            cm.f3(new b24(h74Var, (byte) 6));
        }
    }
}
