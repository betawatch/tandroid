// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bj6 extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj6 b;

    public /* synthetic */ bj6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override // vg9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && oj6Var.u0 && oj6Var.v0) {
                    bm.w1(oj6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                oj6Var.N = z;
                if (!z && oj6Var.I != null) {
                    oj6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                oj6 oj6Var = this.b;
                oj6Var.O0(false);
                if (oj6Var.I != null) {
                    oj6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
