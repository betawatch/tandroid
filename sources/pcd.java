// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pcd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ied b;

    public /* synthetic */ pcd(ied iedVar, byte b) {
        this.a = b;
        this.b = iedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        te5 te5Var;
        te5 te5Var2;
        byte b = this.a;
        ied iedVar = this.b;
        switch (b) {
            case 0:
                iedVar.presentFragment(new wgd());
                break;
            case 1:
                iedVar.presentFragment(new d2c());
                break;
            case 2:
                iedVar.I0();
                break;
            case 3:
                iedVar.J0();
                break;
            case 4:
                iedVar.S0(false);
                break;
            case 5:
                iedVar.t1();
                break;
            case 6:
                mgd mgdVar = iedVar.s0;
                if (mgdVar != null && (te5Var = iedVar.P0) != null) {
                    mgdVar.a0(te5Var);
                }
                te5 te5Var3 = iedVar.P0;
                boolean z = (te5Var3 == null || te5Var3.a.isEmpty()) ? false : true;
                if (iedVar.o0 != z) {
                    iedVar.Z0(z);
                }
                if (z && iedVar.Q0) {
                    chd chdVar = iedVar.r0;
                    if (chdVar != null) {
                        chdVar.b(false);
                    }
                    if (iedVar.o0) {
                        iedVar.Q0 = false;
                        iedVar.n0 = 1;
                        gu1 gu1Var = iedVar.A0;
                        if (gu1Var != null) {
                            gu1Var.setPosition(1);
                        }
                    } else {
                        iedVar.Q0 = true;
                    }
                }
                za zaVar = iedVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    iedVar.n1(true);
                    break;
                }
                break;
            case 7:
                iedVar.p0(false);
                break;
            case 8:
                iedVar.Q0();
                break;
            case 9:
                yuc yucVar = iedVar.C0[1];
                if (iedVar.n0 == 1 && yucVar != null && yucVar.K && (te5Var2 = iedVar.P0) != null && !te5Var2.i && !te5Var2.g && te5Var2.m == null && yucVar.i3.M0() >= yucVar.j3.H.size() - 3) {
                    iedVar.P0.f();
                    break;
                }
                break;
            case 10:
                iedVar.S0(true);
                break;
            case 11:
                iedVar.S0(false);
                break;
            case 12:
                iedVar.S0(false);
                break;
            case 13:
                if (iedVar.V.isAttachedToWindow()) {
                    if (!iedVar.a.canScrollVertically(-1)) {
                        iedVar.a.i3.g1(0, 0);
                    }
                    iedVar.V.requestLayout();
                    break;
                }
                break;
            case 14:
                iedVar.Y0 = null;
                break;
            case 15:
                iedVar.q0();
                break;
            case 16:
                iedVar.j1();
                break;
            case 17:
                d61.b0(iedVar).N(xo6.M0(2131745420, null), xo6.M0(2131751028, null)).j();
                break;
            case 18:
                iedVar.V.post(new pcd(iedVar, (byte) 13));
                break;
            default:
                iedVar.H0();
                break;
        }
    }
}
