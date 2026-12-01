// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf5 b;

    public /* synthetic */ gf5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                sf5Var.Y = null;
                sf5Var.a0.b();
                sf5Var.h.b();
                sf5Var.l0();
                sf5Var.v0();
                sf5Var.w0();
                break;
            case 1:
                sf5Var.f.r.clearFocus();
                sf5Var.f.r.requestFocus();
                gl.F3(sf5Var.f.r);
                break;
            case 2:
                sf5Var.r0();
                break;
            case 3:
                sf5Var.q0(sf5Var.n0());
                break;
            default:
                sf5Var.q0(sf5Var.n0());
                break;
        }
    }
}
