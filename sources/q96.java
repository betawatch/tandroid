// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q96 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra6 b;

    public /* synthetic */ q96(ra6 ra6Var, byte b) {
        this.a = b;
        this.b = ra6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        ra6 ra6Var = this.b;
        switch (b) {
            case 0:
                if (!ra6Var.x0) {
                    ra6Var.y0(0);
                    break;
                } else {
                    ra6Var.n0(null, true);
                    break;
                }
            case 1:
                int i = ra6Var.K0;
                ra6Var.y0(1);
                ra6Var.postDelayed(new u96(ra6Var, b3), 350L);
                ea6 ea6Var = new ea6(ra6Var, ra6Var.getContext(), ra6Var.u1);
                ra6Var.E1 = ea6Var;
                ea6Var.x1 = new x96(ra6Var);
                ea6Var.E0(new f42(ra6Var, (byte) 4));
                ea6Var.setOnDismissListener(new z96(ra6Var, ea6Var, i, b2));
                ea6Var.show();
                ra6Var.k0(true);
                break;
            case 2:
                ra6Var.a0();
                o8 o8Var = ra6Var.v1;
                if (o8Var != null && o8Var.isShowing()) {
                    ra6Var.v1.d(true);
                    break;
                }
                break;
            case 3:
                ra6Var.h0();
                break;
            default:
                ra6Var.y0(2);
                if (!(ra6Var.w0 instanceof b4c)) {
                    ra6Var.Z(true);
                    break;
                }
                break;
        }
    }
}
