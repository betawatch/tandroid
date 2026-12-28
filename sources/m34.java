// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m34 extends nd5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ t54 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m34(t54 t54Var, byte b) {
        super(5);
        this.Q = b;
        switch (b) {
            case 1:
                this.R = t54Var;
                super(8);
                break;
            default:
                this.R = t54Var;
                break;
        }
    }

    @Override // nd5, tb6, vf9
    public final int n0(int i, ij2 ij2Var, hg9 hg9Var) {
        switch (this.Q) {
            case 0:
                int n0 = super.n0(i, ij2Var, hg9Var);
                t54 t54Var = this.R;
                if (n0 != 0 && t54Var.H0.getScrollState() == 1) {
                    t54Var.b2 = false;
                    t54Var.Y();
                }
                if (t54Var.X0 == null) {
                    s34 s34Var = new s34(t54Var, t54Var.g1, t54Var.x1.a(), t54Var.x1.d(), (byte) 0);
                    t54Var.X0 = s34Var;
                    s34Var.a();
                }
                t54Var.X0.b();
                return n0;
            default:
                return super.n0(i, ij2Var, hg9Var);
        }
    }

    @Override // vf9
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    vb6 vb6Var = new vb6(recyclerView.getContext(), 2);
                    vb6Var.a = i;
                    v0(vb6Var);
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            default:
                try {
                    yz3 yz3Var = new yz3((byte) 2, recyclerView.getContext(), this);
                    yz3Var.a = i;
                    v0(yz3Var);
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
