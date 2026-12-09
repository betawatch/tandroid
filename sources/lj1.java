// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj1 b;

    public /* synthetic */ lj1(rj1 rj1Var, byte b) {
        this.a = b;
        this.b = rj1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rj1 rj1Var = this.b;
        switch (b) {
            case 0:
                rj1Var.h0(view);
                break;
            case 1:
                rj1Var.x.n(rj1Var.E != null, new ij1(rj1Var, (byte) 2), new o1(rj1Var, (byte) 11), 0);
                rj1Var.L.I(0);
                rj1Var.L.L(43);
                rj1Var.n.d();
                break;
            case 2:
                if (!rj1Var.l0) {
                    rj1Var.l0();
                    break;
                } else if (rj1Var.c0) {
                    rj1Var.c0 = false;
                    rj1Var.n0();
                    break;
                }
                break;
            default:
                if (!rj1Var.c0) {
                    rj1Var.c0 = true;
                    rj1Var.n0();
                    break;
                }
                break;
        }
    }
}
