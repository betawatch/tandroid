// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class by5 extends pf9 {
    public final /* synthetic */ pa6 a;
    public final /* synthetic */ ny5 b;

    public by5(ny5 ny5Var, pa6 pa6Var) {
        this.b = ny5Var;
        this.a = pa6Var;
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ny5 ny5Var = this.b;
        ny5Var.D0();
        if (!ny5Var.H1 || ny5Var.G1) {
            return;
        }
        if (ny5Var.I1 - this.a.M0() < 10) {
            ny5Var.z0();
        }
    }
}
