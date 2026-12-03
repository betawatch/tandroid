// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jg6 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg6 b;

    public /* synthetic */ jg6(wg6 wg6Var, byte b) {
        this.a = b;
        this.b = wg6Var;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && wg6Var.u0 && wg6Var.v0) {
                    pl.v1(wg6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                wg6Var.N = z;
                if (!z && wg6Var.I != null) {
                    wg6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                wg6 wg6Var = this.b;
                wg6Var.N0(false);
                if (wg6Var.I != null) {
                    wg6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
