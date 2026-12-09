// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k24 extends gb5 {
    public final /* synthetic */ a54 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k24(a54 a54Var) {
        super(5);
        this.Q = a54Var;
    }

    @Override // gb5, ra6, tf9
    public final int n0(int i, mj2 mj2Var, fg9 fg9Var) {
        int n0 = super.n0(i, mj2Var, fg9Var);
        a54 a54Var = this.Q;
        if (n0 != 0 && a54Var.E0.getScrollState() == 1) {
            a54Var.Y1 = false;
            a54Var.Z();
        }
        if (a54Var.U0 == null) {
            t24 t24Var = new t24(a54Var, a54Var.d1, a54Var.u1.a(), a54Var.u1.f(), (byte) 0);
            a54Var.U0 = t24Var;
            t24Var.a();
        }
        a54Var.U0.b();
        return n0;
    }

    @Override // tf9
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        try {
            ta6 ta6Var = new ta6(recyclerView.getContext(), 2);
            ta6Var.a = i;
            v0(ta6Var);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
