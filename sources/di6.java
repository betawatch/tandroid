// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class di6 extends yf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qi6 b;

    public /* synthetic */ di6(qi6 qi6Var, byte b) {
        this.a = b;
        this.b = qi6Var;
    }

    @Override // yf9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        qi6 qi6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && qi6Var.u0 && qi6Var.v0) {
                    bm.w1(qi6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                qi6Var.N = z;
                if (!z && qi6Var.I != null) {
                    qi6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                qi6 qi6Var = this.b;
                qi6Var.N0(false);
                if (qi6Var.I != null) {
                    qi6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
