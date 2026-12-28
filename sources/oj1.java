// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uj1 b;

    public /* synthetic */ oj1(uj1 uj1Var, byte b) {
        this.a = b;
        this.b = uj1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        uj1 uj1Var = this.b;
        switch (b) {
            case 0:
                uj1Var.n0(view);
                break;
            case 1:
                uj1Var.w.n(uj1Var.y != null, new lj1(uj1Var, b2), new n1(uj1Var, (byte) 11), 0);
                uj1Var.N.I(0);
                uj1Var.N.L(43);
                uj1Var.h.d();
                break;
            case 2:
                if (!uj1Var.n0) {
                    uj1Var.s0();
                    break;
                } else if (uj1Var.e0) {
                    uj1Var.e0 = false;
                    uj1Var.u0();
                    break;
                }
                break;
            default:
                if (!uj1Var.e0) {
                    uj1Var.e0 = true;
                    uj1Var.u0();
                    break;
                }
                break;
        }
    }
}
