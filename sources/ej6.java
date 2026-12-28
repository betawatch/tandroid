// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ej6 extends ag9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj6 b;

    public /* synthetic */ ej6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override // ag9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && qj6Var.x0 && qj6Var.y0) {
                    nm.x1(qj6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                qj6Var.Q = z;
                if (!z && qj6Var.L != null) {
                    qj6Var.L = null;
                    break;
                }
                break;
        }
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                qj6 qj6Var = this.b;
                qj6Var.V0(false);
                if (qj6Var.L != null) {
                    qj6Var.N += i2;
                    break;
                }
                break;
        }
    }
}
