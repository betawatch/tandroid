// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i26 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i36 b;

    public /* synthetic */ i26(i36 i36Var, byte b) {
        this.a = b;
        this.b = i36Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        i36 i36Var = this.b;
        switch (b) {
            case 0:
                if (!i36Var.t0) {
                    i36Var.y0(0);
                    break;
                } else {
                    i36Var.n0(null, true);
                    break;
                }
            case 1:
                int i = i36Var.G0;
                i36Var.y0(1);
                i36Var.postDelayed(new m26(i36Var, b3), 350L);
                w26 w26Var = new w26(i36Var, i36Var.getContext(), i36Var.q1);
                i36Var.A1 = w26Var;
                w26Var.u1 = new p26(i36Var);
                w26Var.E0(new d32(i36Var, (byte) 4));
                w26Var.setOnDismissListener(new r26(i36Var, w26Var, i, b2));
                w26Var.show();
                i36Var.k0(true);
                break;
            case 2:
                i36Var.a0();
                o8 o8Var = i36Var.r1;
                if (o8Var != null && o8Var.isShowing()) {
                    i36Var.r1.d(true);
                    break;
                }
                break;
            case 3:
                i36Var.h0();
                break;
            default:
                i36Var.y0(2);
                if (!(i36Var.s0 instanceof ktb)) {
                    i36Var.Z(true);
                    break;
                }
                break;
        }
    }
}
