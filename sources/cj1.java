// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij1 b;

    public /* synthetic */ cj1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ij1 ij1Var = this.b;
        switch (b) {
            case 0:
                ij1Var.h0(view);
                break;
            case 1:
                ij1Var.x.n(ij1Var.E != null, new zi1(ij1Var, (byte) 2), new o1(ij1Var, (byte) 11), 0);
                ij1Var.L.I(0);
                ij1Var.L.L(43);
                ij1Var.n.d();
                break;
            case 2:
                if (!ij1Var.l0) {
                    ij1Var.l0();
                    break;
                } else if (ij1Var.c0) {
                    ij1Var.c0 = false;
                    ij1Var.n0();
                    break;
                }
                break;
            default:
                if (!ij1Var.c0) {
                    ij1Var.c0 = true;
                    ij1Var.n0();
                    break;
                }
                break;
        }
    }
}
