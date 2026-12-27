// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb6 b;

    public /* synthetic */ oa6(pb6 pb6Var, byte b) {
        this.a = b;
        this.b = pb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        pb6 pb6Var = this.b;
        switch (b) {
            case 0:
                if (!pb6Var.x0) {
                    pb6Var.z0(0);
                    break;
                } else {
                    pb6Var.o0(null, true);
                    break;
                }
            case 1:
                int i = pb6Var.K0;
                pb6Var.z0(1);
                pb6Var.postDelayed(new sa6(pb6Var, b3), 350L);
                db6 db6Var = new db6(pb6Var, pb6Var.getContext(), pb6Var.v1);
                pb6Var.F1 = db6Var;
                db6Var.x1 = new va6(pb6Var);
                db6Var.F0(new u42(pb6Var, (byte) 4));
                db6Var.setOnDismissListener(new xa6(pb6Var, db6Var, i, b2));
                db6Var.show();
                pb6Var.l0(true);
                break;
            case 2:
                pb6Var.a0();
                o8 o8Var = pb6Var.w1;
                if (o8Var != null && o8Var.isShowing()) {
                    pb6Var.w1.d(true);
                    break;
                }
                break;
            case 3:
                pb6Var.i0();
                break;
            default:
                pb6Var.z0(2);
                if (!(pb6Var.w0 instanceof ynd)) {
                    pb6Var.Z(true);
                    break;
                }
                break;
        }
    }
}
