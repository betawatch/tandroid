// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g06 b;

    public /* synthetic */ hz5(g06 g06Var, byte b) {
        this.a = b;
        this.b = g06Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        g06 g06Var = this.b;
        switch (b) {
            case 0:
                if (!g06Var.x0) {
                    g06Var.y0(0);
                    break;
                } else {
                    g06Var.n0(null, true);
                    break;
                }
            case 1:
                int i = g06Var.K0;
                g06Var.y0(1);
                g06Var.postDelayed(new lz5(g06Var, b3), 350L);
                wz5 wz5Var = new wz5(g06Var, g06Var.getContext(), g06Var.v1);
                g06Var.F1 = wz5Var;
                wz5Var.x1 = new oz5(g06Var);
                wz5Var.F0(new h12(g06Var, (byte) 4));
                wz5Var.setOnDismissListener(new qz5(g06Var, wz5Var, i, b2));
                wz5Var.show();
                g06Var.k0(true);
                break;
            case 2:
                g06Var.a0();
                o8 o8Var = g06Var.w1;
                if (o8Var != null && o8Var.isShowing()) {
                    g06Var.w1.d(true);
                    break;
                }
                break;
            case 3:
                g06Var.h0();
                break;
            default:
                g06Var.y0(2);
                if (!(g06Var.w0 instanceof wse)) {
                    g06Var.Z(true);
                    break;
                }
                break;
        }
    }
}
