// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class luc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dwc b;

    public /* synthetic */ luc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m55 m55Var;
        m55 m55Var2;
        byte b = this.a;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                dwcVar.presentFragment(new syc());
                break;
            case 1:
                dwcVar.presentFragment(new wmb());
                break;
            case 2:
                dwcVar.A0();
                break;
            case 3:
                dwcVar.B0();
                break;
            case 4:
                dwcVar.K0(false);
                break;
            case 5:
                dwcVar.l1();
                break;
            case 6:
                iyc iycVar = dwcVar.p0;
                if (iycVar != null && (m55Var = dwcVar.M0) != null) {
                    iycVar.a0(m55Var);
                }
                m55 m55Var3 = dwcVar.M0;
                boolean z = (m55Var3 == null || m55Var3.a.isEmpty()) ? false : true;
                if (dwcVar.l0 != z) {
                    dwcVar.R0(z);
                }
                if (z && dwcVar.N0) {
                    yyc yycVar = dwcVar.o0;
                    if (yycVar != null) {
                        yycVar.b(false);
                    }
                    if (dwcVar.l0) {
                        dwcVar.N0 = false;
                        dwcVar.k0 = 1;
                        vr1 vr1Var = dwcVar.x0;
                        if (vr1Var != null) {
                            vr1Var.setPosition(1);
                        }
                    } else {
                        dwcVar.N0 = true;
                    }
                }
                va vaVar = dwcVar.a;
                if (vaVar != null && vaVar.g3 != null) {
                    dwcVar.f1(true);
                    break;
                }
                break;
            case 7:
                dwcVar.i0(false);
                break;
            case 8:
                dwcVar.I0();
                break;
            case 9:
                vec vecVar = dwcVar.z0[1];
                if (dwcVar.k0 == 1 && vecVar != null && vecVar.H && (m55Var2 = dwcVar.M0) != null && !m55Var2.i && !m55Var2.g && m55Var2.m == null && vecVar.f3.M0() >= vecVar.g3.E.size() - 3) {
                    dwcVar.M0.e();
                    break;
                }
                break;
            case 10:
                dwcVar.K0(true);
                break;
            case 11:
                dwcVar.K0(false);
                break;
            case 12:
                dwcVar.K0(false);
                break;
            case 13:
                if (dwcVar.S.isAttachedToWindow()) {
                    if (!dwcVar.a.canScrollVertically(-1)) {
                        dwcVar.a.f3.g1(0, 0);
                    }
                    dwcVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                dwcVar.V0 = null;
                break;
            case 15:
                dwcVar.j0();
                break;
            case 16:
                dwcVar.b1();
                break;
            case 17:
                p31.b0(dwcVar).N(ue6.M0(2131745576, null), ue6.M0(2131751062, null)).j();
                break;
            case 18:
                dwcVar.S.post(new luc(dwcVar, (byte) 13));
                break;
            default:
                dwcVar.z0();
                break;
        }
    }
}
