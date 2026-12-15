// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k56 b;

    public /* synthetic */ k46(k56 k56Var, byte b) {
        this.a = b;
        this.b = k56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        k56 k56Var = this.b;
        switch (b) {
            case 0:
                if (!k56Var.u0) {
                    k56Var.y0(0);
                    break;
                } else {
                    k56Var.n0(null, true);
                    break;
                }
            case 1:
                int i = k56Var.H0;
                k56Var.y0(1);
                k56Var.postDelayed(new o46(k56Var, b3), 350L);
                y46 y46Var = new y46(k56Var, k56Var.getContext(), k56Var.r1);
                k56Var.B1 = y46Var;
                y46Var.u1 = new r46(k56Var);
                y46Var.E0(new d32(k56Var, (byte) 4));
                y46Var.setOnDismissListener(new t46(k56Var, y46Var, i, b2));
                y46Var.show();
                k56Var.k0(true);
                break;
            case 2:
                k56Var.a0();
                o8 o8Var = k56Var.s1;
                if (o8Var != null && o8Var.isShowing()) {
                    k56Var.s1.d(true);
                    break;
                }
                break;
            case 3:
                k56Var.h0();
                break;
            default:
                k56Var.y0(2);
                if (!(k56Var.t0 instanceof yvb)) {
                    k56Var.Z(true);
                    break;
                }
                break;
        }
    }
}
