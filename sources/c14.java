// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c14 extends m75 {
    public final /* synthetic */ t34 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(t34 t34Var) {
        super(5);
        this.Q = t34Var;
    }

    @Override // m75, v66, ia9
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        int n0 = super.n0(i, vi2Var, ua9Var);
        t34 t34Var = this.Q;
        if (n0 != 0 && t34Var.E0.getScrollState() == 1) {
            t34Var.Y1 = false;
            t34Var.Z();
        }
        if (t34Var.U0 == null) {
            m14 m14Var = new m14(t34Var, t34Var.d1, t34Var.u1.a(), t34Var.u1.f(), (byte) 0);
            t34Var.U0 = m14Var;
            m14Var.a();
        }
        t34Var.U0.b();
        return n0;
    }

    @Override // ia9
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        try {
            x66 x66Var = new x66(recyclerView.getContext(), 2);
            x66Var.a = i;
            v0(x66Var);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
