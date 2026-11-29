// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj1 b;

    public /* synthetic */ aj1(gj1 gj1Var, byte b) {
        this.a = b;
        this.b = gj1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gj1 gj1Var = this.b;
        switch (b) {
            case 0:
                gj1Var.h0(view);
                break;
            case 1:
                gj1Var.x.n(gj1Var.E != null, new xi1(gj1Var, (byte) 2), new o1(gj1Var, (byte) 11), 0);
                gj1Var.L.H(0);
                gj1Var.L.K(43);
                gj1Var.n.d();
                break;
            case 2:
                if (!gj1Var.l0) {
                    gj1Var.l0();
                    break;
                } else if (gj1Var.c0) {
                    gj1Var.c0 = false;
                    gj1Var.n0();
                    break;
                }
                break;
            default:
                if (!gj1Var.c0) {
                    gj1Var.c0 = true;
                    gj1Var.n0();
                    break;
                }
                break;
        }
    }
}
