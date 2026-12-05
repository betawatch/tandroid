// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj1 b;

    public /* synthetic */ bj1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hj1 hj1Var = this.b;
        switch (b) {
            case 0:
                hj1Var.h0(view);
                break;
            case 1:
                hj1Var.x.n(hj1Var.E != null, new yi1(hj1Var, (byte) 2), new o1(hj1Var, (byte) 11), 0);
                hj1Var.L.I(0);
                hj1Var.L.L(43);
                hj1Var.n.d();
                break;
            case 2:
                if (!hj1Var.l0) {
                    hj1Var.l0();
                    break;
                } else if (hj1Var.c0) {
                    hj1Var.c0 = false;
                    hj1Var.n0();
                    break;
                }
                break;
            default:
                if (!hj1Var.c0) {
                    hj1Var.c0 = true;
                    hj1Var.n0();
                    break;
                }
                break;
        }
    }
}
