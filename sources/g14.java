// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g14 extends s85 {
    public final /* synthetic */ x34 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g14(x34 x34Var) {
        super(5);
        this.Q = x34Var;
    }

    @Override // s85, b86, jc9
    public final int n0(int i, qi2 qi2Var, vc9 vc9Var) {
        int n0 = super.n0(i, qi2Var, vc9Var);
        x34 x34Var = this.Q;
        if (n0 != 0 && x34Var.E0.getScrollState() == 1) {
            x34Var.Y1 = false;
            x34Var.Z();
        }
        if (x34Var.U0 == null) {
            q14 q14Var = new q14(x34Var, x34Var.d1, x34Var.u1.a(), x34Var.u1.f(), (byte) 0);
            x34Var.U0 = q14Var;
            q14Var.a();
        }
        x34Var.U0.b();
        return n0;
    }

    @Override // jc9
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        try {
            d86 d86Var = new d86(recyclerView.getContext(), 2);
            d86Var.a = i;
            v0(d86Var);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
