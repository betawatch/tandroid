// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd5 b;

    public /* synthetic */ dd5(pd5 pd5Var, byte b) {
        this.a = b;
        this.b = pd5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pd5 pd5Var = this.b;
        switch (b) {
            case 0:
                pd5Var.Y = null;
                pd5Var.a0.b();
                pd5Var.h.b();
                pd5Var.k0();
                pd5Var.u0();
                pd5Var.w0();
                break;
            case 1:
                pd5Var.f.r.clearFocus();
                pd5Var.f.r.requestFocus();
                gl.F3(pd5Var.f.r);
                break;
            case 2:
                pd5Var.q0();
                break;
            case 3:
                pd5Var.p0(pd5Var.m0());
                break;
            default:
                pd5Var.p0(pd5Var.m0());
                break;
        }
    }
}
