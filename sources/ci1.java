// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                ii1Var.f0(view);
                break;
            case 1:
                ii1Var.x.n(ii1Var.E != null, new zh1(ii1Var, (byte) 2), new o1(ii1Var, (byte) 11), 0);
                ii1Var.L.H(0);
                ii1Var.L.K(43);
                ii1Var.n.d();
                break;
            case 2:
                if (!ii1Var.l0) {
                    ii1Var.j0();
                    break;
                } else if (ii1Var.c0) {
                    ii1Var.c0 = false;
                    ii1Var.l0();
                    break;
                }
                break;
            default:
                if (!ii1Var.c0) {
                    ii1Var.c0 = true;
                    ii1Var.l0();
                    break;
                }
                break;
        }
    }
}
