// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj5 b;

    public /* synthetic */ aj5(lj5 lj5Var, byte b) {
        this.a = b;
        this.b = lj5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lj5 lj5Var = this.b;
        switch (b) {
            case 0:
                lj5Var.b0 = null;
                lj5Var.d0.b();
                lj5Var.h.b();
                lj5Var.u0();
                lj5Var.E0();
                lj5Var.F0();
                break;
            case 1:
                lj5Var.f.r.clearFocus();
                lj5Var.f.r.requestFocus();
                nm.J3(lj5Var.f.r);
                break;
            case 2:
                lj5Var.A0();
                break;
            case 3:
                lj5Var.z0(lj5Var.w0());
                break;
            default:
                lj5Var.z0(lj5Var.w0());
                break;
        }
    }
}
