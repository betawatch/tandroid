// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a24 extends l95 {
    public final /* synthetic */ r44 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a24(r44 r44Var) {
        super(5);
        this.Q = r44Var;
    }

    @Override // l95, u86, zc9
    public final int n0(int i, dj2 dj2Var, ld9 ld9Var) {
        int n0 = super.n0(i, dj2Var, ld9Var);
        r44 r44Var = this.Q;
        if (n0 != 0 && r44Var.E0.getScrollState() == 1) {
            r44Var.Y1 = false;
            r44Var.Z();
        }
        if (r44Var.U0 == null) {
            k24 k24Var = new k24(r44Var, r44Var.d1, r44Var.u1.a(), r44Var.u1.f(), (byte) 0);
            r44Var.U0 = k24Var;
            k24Var.a();
        }
        r44Var.U0.b();
        return n0;
    }

    @Override // zc9
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        try {
            w86 w86Var = new w86(recyclerView.getContext(), 2);
            w86Var.a = i;
            v0(w86Var);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
