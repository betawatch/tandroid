// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class j16 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j26 b;

    public /* synthetic */ j16(j26 j26Var, byte b) {
        this.a = b;
        this.b = j26Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        j26 j26Var = this.b;
        switch (b) {
            case 0:
                if (!j26Var.x0) {
                    j26Var.y0(0);
                    break;
                } else {
                    j26Var.n0(null, true);
                    break;
                }
            case 1:
                int i = j26Var.K0;
                j26Var.y0(1);
                j26Var.postDelayed(new n16(j26Var, b3), 350L);
                y16 y16Var = new y16(j26Var, j26Var.getContext(), j26Var.v1);
                j26Var.F1 = y16Var;
                y16Var.x1 = new q16(j26Var);
                y16Var.E0(new u12(j26Var, (byte) 4));
                y16Var.setOnDismissListener(new s16(j26Var, y16Var, i, b2));
                y16Var.show();
                j26Var.k0(true);
                break;
            case 2:
                j26Var.a0();
                o8 o8Var = j26Var.w1;
                if (o8Var != null && o8Var.isShowing()) {
                    j26Var.w1.d(true);
                    break;
                }
                break;
            case 3:
                j26Var.h0();
                break;
            default:
                j26Var.y0(2);
                if (!(j26Var.w0 instanceof rse)) {
                    j26Var.Z(true);
                    break;
                }
                break;
        }
    }
}
