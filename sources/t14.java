// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t14 extends va5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ w34 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t14(w34 w34Var, byte b) {
        super(5);
        this.Q = b;
        switch (b) {
            case 1:
                this.R = w34Var;
                super(8);
                break;
            default:
                this.R = w34Var;
                break;
        }
    }

    @Override // va5, l86, cc9
    public final int n0(int i, xh2 xh2Var, oc9 oc9Var) {
        switch (this.Q) {
            case 0:
                int n0 = super.n0(i, xh2Var, oc9Var);
                w34 w34Var = this.R;
                if (n0 != 0 && w34Var.H0.getScrollState() == 1) {
                    w34Var.b2 = false;
                    w34Var.Y();
                }
                if (w34Var.X0 == null) {
                    z14 z14Var = new z14(w34Var, w34Var.g1, w34Var.x1.a(), w34Var.x1.d(), (byte) 0);
                    w34Var.X0 = z14Var;
                    z14Var.a();
                }
                w34Var.X0.b();
                return n0;
            default:
                return super.n0(i, xh2Var, oc9Var);
        }
    }

    @Override // cc9
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    n86 n86Var = new n86(recyclerView.getContext(), 2);
                    n86Var.a = i;
                    v0(n86Var);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            default:
                try {
                    iy3 iy3Var = new iy3((byte) 2, recyclerView.getContext(), this);
                    iy3Var.a = i;
                    v0(iy3Var);
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
