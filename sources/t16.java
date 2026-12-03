// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t16 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t26 b;

    public /* synthetic */ t16(t26 t26Var, byte b) {
        this.a = b;
        this.b = t26Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        t26 t26Var = this.b;
        switch (b) {
            case 0:
                if (!t26Var.N0) {
                    t26Var.G0(0);
                    break;
                } else {
                    t26Var.v0(null, true);
                    break;
                }
            case 1:
                int i = t26Var.a1;
                t26Var.G0(1);
                t26Var.postDelayed(new x16(t26Var, b3), 350L);
                h26 h26Var = new h26(t26Var, t26Var.getContext(), t26Var.K1);
                t26Var.U1 = h26Var;
                h26Var.u1 = new a26(t26Var);
                h26Var.E0(new y22(t26Var, (byte) 4));
                h26Var.setOnDismissListener(new c26(t26Var, h26Var, i, b2));
                h26Var.show();
                t26Var.s0(true);
                break;
            case 2:
                t26Var.i0();
                m8 m8Var = t26Var.L1;
                if (m8Var != null && m8Var.isShowing()) {
                    t26Var.L1.d(true);
                    break;
                }
                break;
            case 3:
                t26Var.p0();
                break;
            default:
                t26Var.G0(2);
                if (!(t26Var.M0 instanceof qrb)) {
                    t26Var.h0(true);
                    break;
                }
                break;
        }
    }
}
