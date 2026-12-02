// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kw5 extends fd9 {
    public final /* synthetic */ v86 a;
    public final /* synthetic */ xw5 b;

    public kw5(xw5 xw5Var, v86 v86Var) {
        this.b = xw5Var;
        this.a = v86Var;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xw5 xw5Var = this.b;
        xw5Var.D0();
        if (!xw5Var.H1 || xw5Var.G1) {
            return;
        }
        if (xw5Var.I1 - this.a.M0() < 10) {
            xw5Var.z0();
        }
    }
}
