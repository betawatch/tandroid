// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t06 b;

    public /* synthetic */ tz5(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                if (!t06Var.J0) {
                    t06Var.E0(0);
                    break;
                } else {
                    t06Var.t0(null, true);
                    break;
                }
            case 1:
                int i = t06Var.W0;
                t06Var.E0(1);
                t06Var.postDelayed(new xz5(t06Var, b3), 350L);
                h06 h06Var = new h06(t06Var, t06Var.getContext(), t06Var.G1);
                t06Var.Q1 = h06Var;
                h06Var.y1 = new a06(t06Var);
                h06Var.K0(new q22(t06Var, (byte) 4));
                h06Var.setOnDismissListener(new c06(t06Var, h06Var, i, b2));
                h06Var.show();
                t06Var.q0(true);
                break;
            case 2:
                t06Var.g0();
                m8 m8Var = t06Var.H1;
                if (m8Var != null && m8Var.isShowing()) {
                    t06Var.H1.d(true);
                    break;
                }
                break;
            case 3:
                t06Var.n0();
                break;
            default:
                t06Var.E0(2);
                if (!(t06Var.I0 instanceof tob)) {
                    t06Var.f0(true);
                    break;
                }
                break;
        }
    }
}
