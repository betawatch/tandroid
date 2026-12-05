// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d26 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d36 b;

    public /* synthetic */ d26(d36 d36Var, byte b) {
        this.a = b;
        this.b = d36Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        d36 d36Var = this.b;
        switch (b) {
            case 0:
                if (!d36Var.N0) {
                    d36Var.G0(0);
                    break;
                } else {
                    d36Var.v0(null, true);
                    break;
                }
            case 1:
                int i = d36Var.a1;
                d36Var.G0(1);
                d36Var.postDelayed(new h26(d36Var, b3), 350L);
                r26 r26Var = new r26(d36Var, d36Var.getContext(), d36Var.K1);
                d36Var.U1 = r26Var;
                r26Var.u1 = new k26(d36Var);
                r26Var.E0(new y22(d36Var, (byte) 4));
                r26Var.setOnDismissListener(new m26(d36Var, r26Var, i, b2));
                r26Var.show();
                d36Var.s0(true);
                break;
            case 2:
                d36Var.i0();
                n8 n8Var = d36Var.L1;
                if (n8Var != null && n8Var.isShowing()) {
                    d36Var.L1.d(true);
                    break;
                }
                break;
            case 3:
                d36Var.p0();
                break;
            default:
                d36Var.G0(2);
                if (!(d36Var.M0 instanceof dtb)) {
                    d36Var.h0(true);
                    break;
                }
                break;
        }
    }
}
