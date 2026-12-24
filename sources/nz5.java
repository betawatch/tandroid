// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nz5 extends si9 {
    public final /* synthetic */ cc6 a;
    public final /* synthetic */ a06 b;

    public nz5(a06 a06Var, cc6 cc6Var) {
        this.b = a06Var;
        this.a = cc6Var;
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a06 a06Var = this.b;
        a06Var.E0();
        if (!a06Var.H1 || a06Var.G1) {
            return;
        }
        if (a06Var.I1 - this.a.M0() < 10) {
            a06Var.A0();
        }
    }
}
