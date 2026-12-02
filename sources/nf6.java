// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class nf6 extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag6 b;

    public /* synthetic */ nf6(ag6 ag6Var, byte b) {
        this.a = b;
        this.b = ag6Var;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && ag6Var.u0 && ag6Var.v0) {
                    gl.u1(ag6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                ag6Var.N = z;
                if (!z && ag6Var.I != null) {
                    ag6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ag6 ag6Var = this.b;
                ag6Var.N0(false);
                if (ag6Var.I != null) {
                    ag6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
