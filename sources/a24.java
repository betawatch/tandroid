// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class a24 extends m95 {
    public final /* synthetic */ r44 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a24(r44 r44Var) {
        super(5);
        this.Q = r44Var;
    }

    @Override // m95, v86, ad9
    public final int n0(int i, dj2 dj2Var, md9 md9Var) {
        int n0 = super.n0(i, dj2Var, md9Var);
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

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        try {
            x86 x86Var = new x86(recyclerView.getContext(), 2);
            x86Var.a = i;
            v0(x86Var);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
