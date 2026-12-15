// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj5 b;

    public /* synthetic */ pi5(bj5 bj5Var, byte b) {
        this.a = b;
        this.b = bj5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bj5 bj5Var = this.b;
        switch (b) {
            case 0:
                bj5Var.Y = null;
                bj5Var.a0.b();
                bj5Var.h.b();
                bj5Var.n0();
                bj5Var.x0();
                bj5Var.y0();
                break;
            case 1:
                bj5Var.f.r.clearFocus();
                bj5Var.f.r.requestFocus();
                bm.H3(bj5Var.f.r);
                break;
            case 2:
                bj5Var.t0();
                break;
            case 3:
                bj5Var.s0(bj5Var.p0());
                break;
            default:
                bj5Var.s0(bj5Var.p0());
                break;
        }
    }
}
