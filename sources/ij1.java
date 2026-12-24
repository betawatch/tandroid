// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj1 b;

    public /* synthetic */ ij1(pj1 pj1Var, byte b) {
        this.a = b;
        this.b = pj1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        pj1 pj1Var = this.b;
        switch (b) {
            case 0:
                pj1Var.f0(view);
                break;
            case 1:
                pj1Var.w.n(pj1Var.y != null, new gj1(pj1Var, b2), new o1(pj1Var, (byte) 11), 0);
                pj1Var.K.I(0);
                pj1Var.K.L(43);
                pj1Var.h.d();
                break;
            case 2:
                if (!pj1Var.k0) {
                    pj1Var.k0();
                    break;
                } else if (pj1Var.b0) {
                    pj1Var.b0 = false;
                    pj1Var.m0();
                    break;
                }
                break;
            default:
                if (!pj1Var.b0) {
                    pj1Var.b0 = true;
                    pj1Var.m0();
                    break;
                }
                break;
        }
    }
}
