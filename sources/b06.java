// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b06 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b16 b;

    public /* synthetic */ b06(b16 b16Var, byte b) {
        this.a = b;
        this.b = b16Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        b16 b16Var = this.b;
        switch (b) {
            case 0:
                if (!b16Var.J0) {
                    b16Var.E0(0);
                    break;
                } else {
                    b16Var.t0(null, true);
                    break;
                }
            case 1:
                int i = b16Var.W0;
                b16Var.E0(1);
                b16Var.postDelayed(new f06(b16Var, b3), 350L);
                p06 p06Var = new p06(b16Var, b16Var.getContext(), b16Var.G1);
                b16Var.Q1 = p06Var;
                p06Var.y1 = new i06(b16Var);
                p06Var.K0(new u12(b16Var, (byte) 4));
                p06Var.setOnDismissListener(new k06(b16Var, p06Var, i, b2));
                p06Var.show();
                b16Var.q0(true);
                break;
            case 2:
                b16Var.g0();
                m8 m8Var = b16Var.H1;
                if (m8Var != null && m8Var.isShowing()) {
                    b16Var.H1.d(true);
                    break;
                }
                break;
            case 3:
                b16Var.n0();
                break;
            default:
                b16Var.E0(2);
                if (!(b16Var.I0 instanceof ppb)) {
                    b16Var.f0(true);
                    break;
                }
                break;
        }
    }
}
