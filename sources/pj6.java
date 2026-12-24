// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class pj6 extends si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck6 b;

    public /* synthetic */ pj6(ck6 ck6Var, byte b) {
        this.a = b;
        this.b = ck6Var;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && ck6Var.u0 && ck6Var.v0) {
                    bm.x1(ck6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                ck6Var.N = z;
                if (!z && ck6Var.I != null) {
                    ck6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ck6 ck6Var = this.b;
                ck6Var.O0(false);
                if (ck6Var.I != null) {
                    ck6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
