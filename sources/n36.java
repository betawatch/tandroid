// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n36 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o46 b;

    public /* synthetic */ n36(o46 o46Var, byte b) {
        this.a = b;
        this.b = o46Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        o46 o46Var = this.b;
        switch (b) {
            case 0:
                if (!o46Var.t0) {
                    o46Var.y0(0);
                    break;
                } else {
                    o46Var.n0(null, true);
                    break;
                }
            case 1:
                int i = o46Var.G0;
                o46Var.y0(1);
                o46Var.postDelayed(new r36(o46Var, b3), 350L);
                b46 b46Var = new b46(o46Var, o46Var.getContext(), o46Var.q1);
                o46Var.A1 = b46Var;
                b46Var.u1 = new u36(o46Var);
                b46Var.E0(new h32(o46Var, (byte) 4));
                b46Var.setOnDismissListener(new w36(o46Var, b46Var, i, b2));
                b46Var.show();
                o46Var.k0(true);
                break;
            case 2:
                o46Var.a0();
                o8 o8Var = o46Var.r1;
                if (o8Var != null && o8Var.isShowing()) {
                    o46Var.r1.d(true);
                    break;
                }
                break;
            case 3:
                o46Var.h0();
                break;
            default:
                o46Var.y0(2);
                if (!(o46Var.s0 instanceof gub)) {
                    o46Var.Z(true);
                    break;
                }
                break;
        }
    }
}
