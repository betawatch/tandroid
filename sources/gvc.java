// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ywc b;

    public /* synthetic */ gvc(ywc ywcVar, byte b) {
        this.a = b;
        this.b = ywcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i65 i65Var;
        i65 i65Var2;
        byte b = this.a;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                ywcVar.presentFragment(new nzc());
                break;
            case 1:
                ywcVar.presentFragment(new pnb());
                break;
            case 2:
                ywcVar.A0();
                break;
            case 3:
                ywcVar.B0();
                break;
            case 4:
                ywcVar.K0(false);
                break;
            case 5:
                ywcVar.l1();
                break;
            case 6:
                ezc ezcVar = ywcVar.p0;
                if (ezcVar != null && (i65Var = ywcVar.M0) != null) {
                    ezcVar.a0(i65Var);
                }
                i65 i65Var3 = ywcVar.M0;
                boolean z = (i65Var3 == null || i65Var3.a.isEmpty()) ? false : true;
                if (ywcVar.l0 != z) {
                    ywcVar.R0(z);
                }
                if (z && ywcVar.N0) {
                    tzc tzcVar = ywcVar.o0;
                    if (tzcVar != null) {
                        tzcVar.b(false);
                    }
                    if (ywcVar.l0) {
                        ywcVar.N0 = false;
                        ywcVar.k0 = 1;
                        js1 js1Var = ywcVar.x0;
                        if (js1Var != null) {
                            js1Var.setPosition(1);
                        }
                    } else {
                        ywcVar.N0 = true;
                    }
                }
                wa waVar = ywcVar.a;
                if (waVar != null && waVar.g3 != null) {
                    ywcVar.f1(true);
                    break;
                }
                break;
            case 7:
                ywcVar.i0(false);
                break;
            case 8:
                ywcVar.I0();
                break;
            case 9:
                qfc qfcVar = ywcVar.z0[1];
                if (ywcVar.k0 == 1 && qfcVar != null && qfcVar.H && (i65Var2 = ywcVar.M0) != null && !i65Var2.i && !i65Var2.g && i65Var2.m == null && qfcVar.f3.M0() >= qfcVar.g3.E.size() - 3) {
                    ywcVar.M0.e();
                    break;
                }
                break;
            case 10:
                ywcVar.K0(true);
                break;
            case 11:
                ywcVar.K0(false);
                break;
            case 12:
                ywcVar.K0(false);
                break;
            case 13:
                if (ywcVar.S.isAttachedToWindow()) {
                    if (!ywcVar.a.canScrollVertically(-1)) {
                        ywcVar.a.f3.g1(0, 0);
                    }
                    ywcVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                ywcVar.V0 = null;
                break;
            case 15:
                ywcVar.j0();
                break;
            case 16:
                ywcVar.b1();
                break;
            case 17:
                c41.b0(ywcVar).N(qf6.M0(2131745574, null), qf6.M0(2131751062, null)).j();
                break;
            case 18:
                ywcVar.S.post(new gvc(ywcVar, (byte) 13));
                break;
            default:
                ywcVar.z0();
                break;
        }
    }
}
