// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s16 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s26 b;

    public /* synthetic */ s16(s26 s26Var, byte b) {
        this.a = b;
        this.b = s26Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        s26 s26Var = this.b;
        switch (b) {
            case 0:
                if (!s26Var.N0) {
                    s26Var.G0(0);
                    break;
                } else {
                    s26Var.v0(null, true);
                    break;
                }
            case 1:
                int i = s26Var.a1;
                s26Var.G0(1);
                s26Var.postDelayed(new w16(s26Var, b3), 350L);
                g26 g26Var = new g26(s26Var, s26Var.getContext(), s26Var.K1);
                s26Var.U1 = g26Var;
                g26Var.u1 = new z16(s26Var);
                g26Var.E0(new y22(s26Var, (byte) 4));
                g26Var.setOnDismissListener(new b26(s26Var, g26Var, i, b2));
                g26Var.show();
                s26Var.s0(true);
                break;
            case 2:
                s26Var.i0();
                m8 m8Var = s26Var.L1;
                if (m8Var != null && m8Var.isShowing()) {
                    s26Var.L1.d(true);
                    break;
                }
                break;
            case 3:
                s26Var.p0();
                break;
            default:
                s26Var.G0(2);
                if (!(s26Var.M0 instanceof prb)) {
                    s26Var.h0(true);
                    break;
                }
                break;
        }
    }
}
