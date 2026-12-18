// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn5 b;

    public /* synthetic */ ln5(xn5 xn5Var, byte b) {
        this.a = b;
        this.b = xn5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xn5 xn5Var = this.b;
        switch (b) {
            case 0:
                xn5Var.b0 = null;
                xn5Var.d0.b();
                xn5Var.h.b();
                xn5Var.t0();
                xn5Var.E0();
                xn5Var.F0();
                break;
            case 1:
                xn5Var.f.r.clearFocus();
                xn5Var.f.r.requestFocus();
                cm.H3(xn5Var.f.r);
                break;
            case 2:
                xn5Var.A0();
                break;
            case 3:
                xn5Var.y0(xn5Var.v0());
                break;
            default:
                xn5Var.y0(xn5Var.v0());
                break;
        }
    }
}
