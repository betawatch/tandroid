// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h46 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h56 b;

    public /* synthetic */ h46(h56 h56Var, byte b) {
        this.a = b;
        this.b = h56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        h56 h56Var = this.b;
        switch (b) {
            case 0:
                if (!h56Var.u0) {
                    h56Var.y0(0);
                    break;
                } else {
                    h56Var.n0(null, true);
                    break;
                }
            case 1:
                int i = h56Var.H0;
                h56Var.y0(1);
                h56Var.postDelayed(new l46(h56Var, b3), 350L);
                v46 v46Var = new v46(h56Var, h56Var.getContext(), h56Var.r1);
                h56Var.B1 = v46Var;
                v46Var.u1 = new o46(h56Var);
                v46Var.E0(new d32(h56Var, (byte) 4));
                v46Var.setOnDismissListener(new q46(h56Var, v46Var, i, b2));
                v46Var.show();
                h56Var.k0(true);
                break;
            case 2:
                h56Var.a0();
                o8 o8Var = h56Var.s1;
                if (o8Var != null && o8Var.isShowing()) {
                    h56Var.s1.d(true);
                    break;
                }
                break;
            case 3:
                h56Var.h0();
                break;
            default:
                h56Var.y0(2);
                if (!(h56Var.t0 instanceof pvb)) {
                    h56Var.Z(true);
                    break;
                }
                break;
        }
    }
}
