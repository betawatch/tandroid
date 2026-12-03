// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jw5 extends ed9 {
    public final /* synthetic */ u86 a;
    public final /* synthetic */ ww5 b;

    public jw5(ww5 ww5Var, u86 u86Var) {
        this.b = ww5Var;
        this.a = u86Var;
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ww5 ww5Var = this.b;
        ww5Var.D0();
        if (!ww5Var.H1 || ww5Var.G1) {
            return;
        }
        if (ww5Var.I1 - this.a.M0() < 10) {
            ww5Var.z0();
        }
    }
}
