// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f46 extends sn9 {
    public final /* synthetic */ ug6 a;
    public final /* synthetic */ r46 b;

    public f46(r46 r46Var, ug6 ug6Var) {
        this.b = r46Var;
        this.a = ug6Var;
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        r46 r46Var = this.b;
        r46Var.D0();
        if (!r46Var.K1 || r46Var.J1) {
            return;
        }
        if (r46Var.L1 - this.a.M0() < 10) {
            r46Var.y0();
        }
    }
}
