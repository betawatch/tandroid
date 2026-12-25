// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap5 b;

    public /* synthetic */ oo5(ap5 ap5Var, byte b) {
        this.a = b;
        this.b = ap5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ap5 ap5Var = this.b;
        switch (b) {
            case 0:
                ap5Var.b0 = null;
                ap5Var.d0.b();
                ap5Var.h.b();
                ap5Var.t0();
                ap5Var.E0();
                ap5Var.F0();
                break;
            case 1:
                ap5Var.f.r.clearFocus();
                ap5Var.f.r.requestFocus();
                cn.I3(ap5Var.f.r);
                break;
            case 2:
                ap5Var.A0();
                break;
            case 3:
                ap5Var.z0(ap5Var.w0());
                break;
            default:
                ap5Var.z0(ap5Var.w0());
                break;
        }
    }
}
