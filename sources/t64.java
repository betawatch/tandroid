// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t64 extends ph5 {
    public final /* synthetic */ i94 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t64(i94 i94Var) {
        super(5);
        this.Q = i94Var;
    }

    @Override // ph5, vh6, bo9
    public final int n0(int i, ul2 ul2Var, no9 no9Var) {
        int n0 = super.n0(i, ul2Var, no9Var);
        i94 i94Var = this.Q;
        if (n0 != 0 && i94Var.H0.getScrollState() == 1) {
            i94Var.b2 = false;
            i94Var.Y();
        }
        if (i94Var.X0 == null) {
            c74 c74Var = new c74(i94Var, i94Var.g1, i94Var.x1.a(), i94Var.x1.f(), (byte) 0);
            i94Var.X0 = c74Var;
            c74Var.a();
        }
        i94Var.X0.b();
        return n0;
    }

    @Override // bo9
    public final void u0(RecyclerView recyclerView, no9 no9Var, int i) {
        try {
            xh6 xh6Var = new xh6(recyclerView.getContext(), 2);
            xh6Var.a = i;
            v0(xh6Var);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
