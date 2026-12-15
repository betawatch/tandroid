// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi5 b;

    public /* synthetic */ ni5(zi5 zi5Var, byte b) {
        this.a = b;
        this.b = zi5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zi5 zi5Var = this.b;
        switch (b) {
            case 0:
                zi5Var.Y = null;
                zi5Var.a0.b();
                zi5Var.h.b();
                zi5Var.n0();
                zi5Var.x0();
                zi5Var.y0();
                break;
            case 1:
                zi5Var.f.r.clearFocus();
                zi5Var.f.r.requestFocus();
                bm.H3(zi5Var.f.r);
                break;
            case 2:
                zi5Var.t0();
                break;
            case 3:
                zi5Var.s0(zi5Var.p0());
                break;
            default:
                zi5Var.s0(zi5Var.p0());
                break;
        }
    }
}
