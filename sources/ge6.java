// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ge6 extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te6 b;

    public /* synthetic */ ge6(te6 te6Var, byte b) {
        this.a = b;
        this.b = te6Var;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        te6 te6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && te6Var.u0 && te6Var.v0) {
                    hm.t1(te6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                te6Var.N = z;
                if (!z && te6Var.I != null) {
                    te6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                te6 te6Var = this.b;
                te6Var.N0(false);
                if (te6Var.I != null) {
                    te6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
