// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d04 extends z85 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ d24 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d04(d24 d24Var, byte b) {
        super(5);
        this.Q = b;
        switch (b) {
            case 1:
                this.R = d24Var;
                super(8);
                break;
            default:
                this.R = d24Var;
                break;
        }
    }

    @Override // z85, h66, k89
    public final int n0(int i, bh2 bh2Var, w89 w89Var) {
        switch (this.Q) {
            case 0:
                int n0 = super.n0(i, bh2Var, w89Var);
                d24 d24Var = this.R;
                if (n0 != 0 && d24Var.H0.getScrollState() == 1) {
                    d24Var.b2 = false;
                    d24Var.Y();
                }
                if (d24Var.X0 == null) {
                    j04 j04Var = new j04(d24Var, d24Var.g1, d24Var.x1.a(), d24Var.x1.G(), (byte) 0);
                    d24Var.X0 = j04Var;
                    j04Var.a();
                }
                d24Var.X0.b();
                return n0;
            default:
                return super.n0(i, bh2Var, w89Var);
        }
    }

    @Override // k89
    public final void u0(RecyclerView recyclerView, w89 w89Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    j66 j66Var = new j66(recyclerView.getContext(), 2);
                    j66Var.a = i;
                    v0(j66Var);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            default:
                try {
                    vw3 vw3Var = new vw3((byte) 2, recyclerView.getContext(), this);
                    vw3Var.a = i;
                    v0(vw3Var);
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
        }
    }
}
