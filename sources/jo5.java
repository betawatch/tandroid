// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo5 b;

    public /* synthetic */ jo5(vo5 vo5Var, byte b) {
        this.a = b;
        this.b = vo5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vo5 vo5Var = this.b;
        switch (b) {
            case 0:
                vo5Var.b0 = null;
                vo5Var.d0.b();
                vo5Var.h.b();
                vo5Var.u0();
                vo5Var.E0();
                vo5Var.F0();
                break;
            case 1:
                vo5Var.f.r.clearFocus();
                vo5Var.f.r.requestFocus();
                an.J3(vo5Var.f.r);
                break;
            case 2:
                vo5Var.A0();
                break;
            case 3:
                vo5Var.z0(vo5Var.w0());
                break;
            default:
                vo5Var.z0(vo5Var.w0());
                break;
        }
    }
}
