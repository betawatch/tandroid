// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb6 b;

    public /* synthetic */ qa6(rb6 rb6Var, byte b) {
        this.a = b;
        this.b = rb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        rb6 rb6Var = this.b;
        switch (b) {
            case 0:
                if (!rb6Var.x0) {
                    rb6Var.z0(0);
                    break;
                } else {
                    rb6Var.o0(null, true);
                    break;
                }
            case 1:
                int i = rb6Var.K0;
                rb6Var.z0(1);
                rb6Var.postDelayed(new ua6(rb6Var, b3), 350L);
                fb6 fb6Var = new fb6(rb6Var, rb6Var.getContext(), rb6Var.v1);
                rb6Var.F1 = fb6Var;
                fb6Var.x1 = new xa6(rb6Var);
                fb6Var.F0(new v42(rb6Var, (byte) 4));
                fb6Var.setOnDismissListener(new za6(rb6Var, fb6Var, i, b2));
                fb6Var.show();
                rb6Var.l0(true);
                break;
            case 2:
                rb6Var.a0();
                o8 o8Var = rb6Var.w1;
                if (o8Var != null && o8Var.isShowing()) {
                    rb6Var.w1.d(true);
                    break;
                }
                break;
            case 3:
                rb6Var.i0();
                break;
            default:
                rb6Var.z0(2);
                if (!(rb6Var.w0 instanceof hpd)) {
                    rb6Var.Z(true);
                    break;
                }
                break;
        }
    }
}
