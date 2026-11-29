// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ytc b;

    public /* synthetic */ gsc(ytc ytcVar, byte b) {
        this.a = b;
        this.b = ytcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q45 q45Var;
        q45 q45Var2;
        byte b = this.a;
        ytc ytcVar = this.b;
        switch (b) {
            case 0:
                cwc cwcVar = ytcVar.k0;
                if (cwcVar != null && (q45Var = ytcVar.H0) != null) {
                    cwcVar.a0(q45Var);
                }
                q45 q45Var3 = ytcVar.H0;
                boolean z = (q45Var3 == null || q45Var3.a.isEmpty()) ? false : true;
                if (ytcVar.g0 != z) {
                    ytcVar.O0(z);
                }
                if (z && ytcVar.I0) {
                    twc twcVar = ytcVar.j0;
                    if (twcVar != null) {
                        twcVar.b(false);
                    }
                    if (ytcVar.g0) {
                        ytcVar.I0 = false;
                        ytcVar.f0 = 1;
                        is1 is1Var = ytcVar.s0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    } else {
                        ytcVar.I0 = true;
                    }
                }
                wa waVar = ytcVar.a;
                if (waVar != null && waVar.g3 != null) {
                    ytcVar.b1(true);
                    break;
                }
                break;
            case 1:
                ytcVar.i0(false);
                break;
            case 2:
                ytcVar.G0();
                break;
            case 3:
                scc sccVar = ytcVar.u0[1];
                if (ytcVar.f0 == 1 && sccVar != null && sccVar.H && (q45Var2 = ytcVar.H0) != null && !q45Var2.i && !q45Var2.g && q45Var2.m == null && sccVar.f3.M0() >= sccVar.g3.E.size() - 3) {
                    ytcVar.H0.e();
                    break;
                }
                break;
            case 4:
                if (ytcVar.S.isAttachedToWindow()) {
                    if (!ytcVar.a.canScrollVertically(-1)) {
                        ytcVar.a.f3.g1(0, 0);
                    }
                    ytcVar.S.requestLayout();
                    break;
                }
                break;
            case 5:
                ytcVar.j0();
                break;
            case 6:
                ytcVar.X0();
                break;
            case 7:
                ytcVar.Q0 = null;
                break;
            case 8:
                ytcVar.S.post(new gsc(ytcVar, (byte) 4));
                break;
            case 9:
                d41.b0(ytcVar).N(nd6.M0(2131745557, null), nd6.M0(2131751038, null)).j();
                break;
            case 10:
                ytcVar.z0();
                break;
            case 11:
                ytcVar.presentFragment(new mwc());
                break;
            default:
                ytcVar.presentFragment(new tkb());
                break;
        }
    }
}
