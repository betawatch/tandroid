// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ to5 b;

    public /* synthetic */ ho5(to5 to5Var, byte b) {
        this.a = b;
        this.b = to5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        to5 to5Var = this.b;
        switch (b) {
            case 0:
                to5Var.b0 = null;
                to5Var.d0.b();
                to5Var.h.b();
                to5Var.u0();
                to5Var.E0();
                to5Var.F0();
                break;
            case 1:
                to5Var.f.r.clearFocus();
                to5Var.f.r.requestFocus();
                an.J3(to5Var.f.r);
                break;
            case 2:
                to5Var.A0();
                break;
            case 3:
                to5Var.z0(to5Var.w0());
                break;
            default:
                to5Var.z0(to5Var.w0());
                break;
        }
    }
}
