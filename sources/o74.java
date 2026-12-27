// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o74 extends i94 {
    public final /* synthetic */ j94 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o74(j94 j94Var) {
        super(j94Var, 1);
        this.d = j94Var;
    }

    @Override // i94, fp9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.j0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // i94, fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        j94 j94Var = this.d;
        l74 l74Var = j94Var.U;
        j94Var.U(l74Var.H0());
        super.b(recyclerView, i, i2);
        j84 j84Var = j94Var.W;
        if (j84Var == null || j94Var.T.getAdapter() != j84Var) {
            return;
        }
        j84 j84Var2 = j84Var.y.a;
        if (j84Var2.J.c0.J || j84Var2.I) {
            return;
        }
        if (l74Var.M0() + 20 > j84Var.b()) {
            i84 i84Var = j84Var.y;
            Objects.requireNonNull(i84Var);
            an.h3(new g24((Object) i84Var, (byte) 9));
        }
    }
}
