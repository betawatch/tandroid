// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj5 b;

    public /* synthetic */ qi5(cj5 cj5Var, byte b) {
        this.a = b;
        this.b = cj5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cj5 cj5Var = this.b;
        switch (b) {
            case 0:
                cj5Var.Y = null;
                cj5Var.a0.b();
                cj5Var.h.b();
                cj5Var.n0();
                cj5Var.x0();
                cj5Var.y0();
                break;
            case 1:
                cj5Var.f.r.clearFocus();
                cj5Var.f.r.requestFocus();
                bm.H3(cj5Var.f.r);
                break;
            case 2:
                cj5Var.t0();
                break;
            case 3:
                cj5Var.s0(cj5Var.p0());
                break;
            default:
                cj5Var.s0(cj5Var.p0());
                break;
        }
    }
}
