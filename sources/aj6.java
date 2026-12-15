// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class aj6 extends ug9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj6 b;

    public /* synthetic */ aj6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && nj6Var.u0 && nj6Var.v0) {
                    bm.w1(nj6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                nj6Var.N = z;
                if (!z && nj6Var.I != null) {
                    nj6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                nj6 nj6Var = this.b;
                nj6Var.O0(false);
                if (nj6Var.I != null) {
                    nj6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
