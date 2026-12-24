// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o56 extends lp9 {
    public final /* synthetic */ di6 a;
    public final /* synthetic */ a66 b;

    public o56(a66 a66Var, di6 di6Var) {
        this.b = a66Var;
        this.a = di6Var;
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a66 a66Var = this.b;
        a66Var.E0();
        if (!a66Var.K1 || a66Var.J1) {
            return;
        }
        if (a66Var.L1 - this.a.M0() < 10) {
            a66Var.A0();
        }
    }
}
