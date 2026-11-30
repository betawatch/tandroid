// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ld6 extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd6 b;

    public /* synthetic */ ld6(yd6 yd6Var, byte b) {
        this.a = b;
        this.b = yd6Var;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        yd6 yd6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && yd6Var.u0 && yd6Var.v0) {
                    gl.u1(yd6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                yd6Var.N = z;
                if (!z && yd6Var.I != null) {
                    yd6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                yd6 yd6Var = this.b;
                yd6Var.M0(false);
                if (yd6Var.I != null) {
                    yd6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
