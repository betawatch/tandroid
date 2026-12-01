// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class f14 extends r85 {
    public final /* synthetic */ w34 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f14(w34 w34Var) {
        super(5);
        this.Q = w34Var;
    }

    @Override // r85, a86, kc9
    public final int n0(int i, qi2 qi2Var, wc9 wc9Var) {
        int n0 = super.n0(i, qi2Var, wc9Var);
        w34 w34Var = this.Q;
        if (n0 != 0 && w34Var.E0.getScrollState() == 1) {
            w34Var.Y1 = false;
            w34Var.Z();
        }
        if (w34Var.U0 == null) {
            p14 p14Var = new p14(w34Var, w34Var.d1, w34Var.u1.a(), w34Var.u1.f(), (byte) 0);
            w34Var.U0 = p14Var;
            p14Var.a();
        }
        w34Var.U0.b();
        return n0;
    }

    @Override // kc9
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        try {
            c86 c86Var = new c86(recyclerView.getContext(), 2);
            c86Var.a = i;
            v0(c86Var);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
