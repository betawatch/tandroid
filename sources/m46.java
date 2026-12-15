// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m56 b;

    public /* synthetic */ m46(m56 m56Var, byte b) {
        this.a = b;
        this.b = m56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        m56 m56Var = this.b;
        switch (b) {
            case 0:
                if (!m56Var.u0) {
                    m56Var.y0(0);
                    break;
                } else {
                    m56Var.n0(null, true);
                    break;
                }
            case 1:
                int i = m56Var.H0;
                m56Var.y0(1);
                m56Var.postDelayed(new q46(m56Var, b3), 350L);
                a56 a56Var = new a56(m56Var, m56Var.getContext(), m56Var.r1);
                m56Var.B1 = a56Var;
                a56Var.u1 = new t46(m56Var);
                a56Var.E0(new d32(m56Var, (byte) 4));
                a56Var.setOnDismissListener(new v46(m56Var, a56Var, i, b2));
                a56Var.show();
                m56Var.k0(true);
                break;
            case 2:
                m56Var.a0();
                o8 o8Var = m56Var.s1;
                if (o8Var != null && o8Var.isShowing()) {
                    m56Var.s1.d(true);
                    break;
                }
                break;
            case 3:
                m56Var.h0();
                break;
            default:
                m56Var.y0(2);
                if (!(m56Var.t0 instanceof awb)) {
                    m56Var.Z(true);
                    break;
                }
                break;
        }
    }
}
