// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii1 b;

    public /* synthetic */ ci1(ii1 ii1Var, byte b) {
        this.a = b;
        this.b = ii1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ii1 ii1Var = this.b;
        switch (b) {
            case 0:
                ii1Var.g0(view);
                break;
            case 1:
                ii1Var.x.n(ii1Var.E != null, new zh1(ii1Var, (byte) 2), new o1(ii1Var, (byte) 11), 0);
                ii1Var.L.H(0);
                ii1Var.L.K(43);
                ii1Var.n.d();
                break;
            case 2:
                if (!ii1Var.l0) {
                    ii1Var.k0();
                    break;
                } else if (ii1Var.c0) {
                    ii1Var.c0 = false;
                    ii1Var.m0();
                    break;
                }
                break;
            default:
                if (!ii1Var.c0) {
                    ii1Var.c0 = true;
                    ii1Var.m0();
                    break;
                }
                break;
        }
    }
}
