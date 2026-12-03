// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
