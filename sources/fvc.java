// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xwc b;

    public /* synthetic */ fvc(xwc xwcVar, byte b) {
        this.a = b;
        this.b = xwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g65 g65Var;
        g65 g65Var2;
        byte b = this.a;
        xwc xwcVar = this.b;
        switch (b) {
            case 0:
                xwcVar.presentFragment(new mzc());
                break;
            case 1:
                xwcVar.presentFragment(new onb());
                break;
            case 2:
                xwcVar.A0();
                break;
            case 3:
                xwcVar.B0();
                break;
            case 4:
                xwcVar.K0(false);
                break;
            case 5:
                xwcVar.l1();
                break;
            case 6:
                dzc dzcVar = xwcVar.p0;
                if (dzcVar != null && (g65Var = xwcVar.M0) != null) {
                    dzcVar.a0(g65Var);
                }
                g65 g65Var3 = xwcVar.M0;
                boolean z = (g65Var3 == null || g65Var3.a.isEmpty()) ? false : true;
                if (xwcVar.l0 != z) {
                    xwcVar.R0(z);
                }
                if (z && xwcVar.N0) {
                    szc szcVar = xwcVar.o0;
                    if (szcVar != null) {
                        szcVar.b(false);
                    }
                    if (xwcVar.l0) {
                        xwcVar.N0 = false;
                        xwcVar.k0 = 1;
                        is1 is1Var = xwcVar.x0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    } else {
                        xwcVar.N0 = true;
                    }
                }
                wa waVar = xwcVar.a;
                if (waVar != null && waVar.g3 != null) {
                    xwcVar.f1(true);
                    break;
                }
                break;
            case 7:
                xwcVar.i0(false);
                break;
            case 8:
                xwcVar.I0();
                break;
            case 9:
                pfc pfcVar = xwcVar.z0[1];
                if (xwcVar.k0 == 1 && pfcVar != null && pfcVar.H && (g65Var2 = xwcVar.M0) != null && !g65Var2.i && !g65Var2.g && g65Var2.m == null && pfcVar.f3.M0() >= pfcVar.g3.E.size() - 3) {
                    xwcVar.M0.e();
                    break;
                }
                break;
            case 10:
                xwcVar.K0(true);
                break;
            case 11:
                xwcVar.K0(false);
                break;
            case 12:
                xwcVar.K0(false);
                break;
            case 13:
                if (xwcVar.S.isAttachedToWindow()) {
                    if (!xwcVar.a.canScrollVertically(-1)) {
                        xwcVar.a.f3.g1(0, 0);
                    }
                    xwcVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                xwcVar.V0 = null;
                break;
            case 15:
                xwcVar.j0();
                break;
            case 16:
                xwcVar.b1();
                break;
            case 17:
                b41.b0(xwcVar).N(of6.M0(2131745576, null), of6.M0(2131751062, null)).j();
                break;
            case 18:
                xwcVar.S.post(new fvc(xwcVar, (byte) 13));
                break;
            default:
                xwcVar.z0();
                break;
        }
    }
}
