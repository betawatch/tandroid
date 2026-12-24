// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u74 extends o94 {
    public final /* synthetic */ p94 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u74(p94 p94Var) {
        super(p94Var, 1);
        this.d = p94Var;
    }

    @Override // o94, lp9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.j0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // o94, lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        p94 p94Var = this.d;
        r74 r74Var = p94Var.U;
        p94Var.U(r74Var.H0());
        super.b(recyclerView, i, i2);
        p84 p84Var = p94Var.W;
        if (p84Var == null || p94Var.T.getAdapter() != p84Var) {
            return;
        }
        p84 p84Var2 = p84Var.y.a;
        if (p84Var2.J.c0.J || p84Var2.I) {
            return;
        }
        if (r74Var.M0() + 20 > p84Var.b()) {
            o84 o84Var = p84Var.y;
            Objects.requireNonNull(o84Var);
            cn.g3(new j24((Object) o84Var, (byte) 10));
        }
    }
}
