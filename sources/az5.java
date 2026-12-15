// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class az5 extends vg9 {
    public final /* synthetic */ ob6 a;
    public final /* synthetic */ mz5 b;

    public az5(mz5 mz5Var, ob6 ob6Var) {
        this.b = mz5Var;
        this.a = ob6Var;
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        mz5 mz5Var = this.b;
        mz5Var.D0();
        if (!mz5Var.H1 || mz5Var.G1) {
            return;
        }
        if (mz5Var.I1 - this.a.M0() < 10) {
            mz5Var.z0();
        }
    }
}
