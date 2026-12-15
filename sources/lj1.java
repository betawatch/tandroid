// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sj1 b;

    public /* synthetic */ lj1(sj1 sj1Var, byte b) {
        this.a = b;
        this.b = sj1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        sj1 sj1Var = this.b;
        switch (b) {
            case 0:
                sj1Var.g0(view);
                break;
            case 1:
                sj1Var.w.n(sj1Var.y != null, new jj1(sj1Var, b2), new o1(sj1Var, (byte) 11), 0);
                sj1Var.K.I(0);
                sj1Var.K.L(43);
                sj1Var.h.d();
                break;
            case 2:
                if (!sj1Var.k0) {
                    sj1Var.l0();
                    break;
                } else if (sj1Var.b0) {
                    sj1Var.b0 = false;
                    sj1Var.n0();
                    break;
                }
                break;
            default:
                if (!sj1Var.b0) {
                    sj1Var.b0 = true;
                    sj1Var.n0();
                    break;
                }
                break;
        }
    }
}
