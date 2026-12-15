// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j56 b;

    public /* synthetic */ j46(j56 j56Var, byte b) {
        this.a = b;
        this.b = j56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        j56 j56Var = this.b;
        switch (b) {
            case 0:
                if (!j56Var.u0) {
                    j56Var.y0(0);
                    break;
                } else {
                    j56Var.n0(null, true);
                    break;
                }
            case 1:
                int i = j56Var.H0;
                j56Var.y0(1);
                j56Var.postDelayed(new n46(j56Var, b3), 350L);
                x46 x46Var = new x46(j56Var, j56Var.getContext(), j56Var.r1);
                j56Var.B1 = x46Var;
                x46Var.u1 = new q46(j56Var);
                x46Var.E0(new d32(j56Var, (byte) 4));
                x46Var.setOnDismissListener(new s46(j56Var, x46Var, i, b2));
                x46Var.show();
                j56Var.k0(true);
                break;
            case 2:
                j56Var.a0();
                o8 o8Var = j56Var.s1;
                if (o8Var != null && o8Var.isShowing()) {
                    j56Var.s1.d(true);
                    break;
                }
                break;
            case 3:
                j56Var.h0();
                break;
            default:
                j56Var.y0(2);
                if (!(j56Var.t0 instanceof wvb)) {
                    j56Var.Z(true);
                    break;
                }
                break;
        }
    }
}
