// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hg6 extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug6 b;

    public /* synthetic */ hg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && ug6Var.u0 && ug6Var.v0) {
                    ol.u1(ug6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                ug6Var.N = z;
                if (!z && ug6Var.I != null) {
                    ug6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ug6 ug6Var = this.b;
                ug6Var.N0(false);
                if (ug6Var.I != null) {
                    ug6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
