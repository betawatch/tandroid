// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n34 extends pd5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ u54 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n34(u54 u54Var, byte b) {
        super(5);
        this.Q = b;
        switch (b) {
            case 1:
                this.R = u54Var;
                super(8);
                break;
            default:
                this.R = u54Var;
                break;
        }
    }

    @Override // pd5, xb6, nh9
    public final int n0(int i, jj2 jj2Var, zh9 zh9Var) {
        switch (this.Q) {
            case 0:
                int n0 = super.n0(i, jj2Var, zh9Var);
                u54 u54Var = this.R;
                if (n0 != 0 && u54Var.H0.getScrollState() == 1) {
                    u54Var.b2 = false;
                    u54Var.Z();
                }
                if (u54Var.X0 == null) {
                    t34 t34Var = new t34(u54Var, u54Var.g1, u54Var.x1.a(), u54Var.x1.d(), (byte) 0);
                    u54Var.X0 = t34Var;
                    t34Var.a();
                }
                u54Var.X0.b();
                return n0;
            default:
                return super.n0(i, jj2Var, zh9Var);
        }
    }

    @Override // nh9
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    zb6 zb6Var = new zb6(recyclerView.getContext(), 2);
                    zb6Var.a = i;
                    v0(zb6Var);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            default:
                try {
                    zz3 zz3Var = new zz3((byte) 2, recyclerView.getContext(), this);
                    zz3Var.a = i;
                    v0(zz3Var);
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}
