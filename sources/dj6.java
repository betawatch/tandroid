// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dj6 extends xg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj6 b;

    public /* synthetic */ dj6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && qj6Var.u0 && qj6Var.v0) {
                    bm.w1(qj6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                qj6Var.N = z;
                if (!z && qj6Var.I != null) {
                    qj6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                qj6 qj6Var = this.b;
                qj6Var.O0(false);
                if (qj6Var.I != null) {
                    qj6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
