// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj5 b;

    public /* synthetic */ dj5(pj5 pj5Var, byte b) {
        this.a = b;
        this.b = pj5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pj5 pj5Var = this.b;
        switch (b) {
            case 0:
                pj5Var.Y = null;
                pj5Var.a0.b();
                pj5Var.h.b();
                pj5Var.m0();
                pj5Var.x0();
                pj5Var.y0();
                break;
            case 1:
                pj5Var.f.r.clearFocus();
                pj5Var.f.r.requestFocus();
                bm.I3(pj5Var.f.r);
                break;
            case 2:
                pj5Var.t0();
                break;
            case 3:
                pj5Var.s0(pj5Var.p0());
                break;
            default:
                pj5Var.s0(pj5Var.p0());
                break;
        }
    }
}
