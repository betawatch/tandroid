// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej5 b;

    public /* synthetic */ si5(ej5 ej5Var, byte b) {
        this.a = b;
        this.b = ej5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ej5 ej5Var = this.b;
        switch (b) {
            case 0:
                ej5Var.Y = null;
                ej5Var.a0.b();
                ej5Var.h.b();
                ej5Var.n0();
                ej5Var.x0();
                ej5Var.y0();
                break;
            case 1:
                ej5Var.f.r.clearFocus();
                ej5Var.f.r.requestFocus();
                bm.H3(ej5Var.f.r);
                break;
            case 2:
                ej5Var.t0();
                break;
            case 3:
                ej5Var.s0(ej5Var.p0());
                break;
            default:
                ej5Var.s0(ej5Var.p0());
                break;
        }
    }
}
