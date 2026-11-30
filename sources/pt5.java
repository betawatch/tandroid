// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pt5 extends da9 {
    public final /* synthetic */ a66 a;
    public final /* synthetic */ bu5 b;

    public pt5(bu5 bu5Var, a66 a66Var) {
        this.b = bu5Var;
        this.a = a66Var;
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bu5 bu5Var = this.b;
        bu5Var.J0();
        if (!bu5Var.L1 || bu5Var.K1) {
            return;
        }
        if (bu5Var.M1 - this.a.M0() < 10) {
            bu5Var.F0();
        }
    }
}
