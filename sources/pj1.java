// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj1 b;

    public /* synthetic */ pj1(vj1 vj1Var, byte b) {
        this.a = b;
        this.b = vj1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        vj1 vj1Var = this.b;
        switch (b) {
            case 0:
                vj1Var.n0(view);
                break;
            case 1:
                vj1Var.w.n(vj1Var.y != null, new mj1(vj1Var, b2), new n1(vj1Var, (byte) 11), 0);
                vj1Var.N.I(0);
                vj1Var.N.L(43);
                vj1Var.h.d();
                break;
            case 2:
                if (!vj1Var.n0) {
                    vj1Var.s0();
                    break;
                } else if (vj1Var.e0) {
                    vj1Var.e0 = false;
                    vj1Var.u0();
                    break;
                }
                break;
            default:
                if (!vj1Var.e0) {
                    vj1Var.e0 = true;
                    vj1Var.u0();
                    break;
                }
                break;
        }
    }
}
