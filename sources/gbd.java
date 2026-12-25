// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class gbd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ycd b;

    public /* synthetic */ gbd(ycd ycdVar, byte b) {
        this.a = b;
        this.b = ycdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pe5 pe5Var;
        pe5 pe5Var2;
        byte b = this.a;
        ycd ycdVar = this.b;
        switch (b) {
            case 0:
                ycdVar.presentFragment(new pfd());
                break;
            case 1:
                ycdVar.presentFragment(new x0c());
                break;
            case 2:
                ycdVar.I0();
                break;
            case 3:
                ycdVar.J0();
                break;
            case 4:
                ycdVar.U0(false);
                break;
            case 5:
                ycdVar.w1();
                break;
            case 6:
                dfd dfdVar = ycdVar.s0;
                if (dfdVar != null && (pe5Var = ycdVar.P0) != null) {
                    dfdVar.a0(pe5Var);
                }
                pe5 pe5Var3 = ycdVar.P0;
                boolean z = (pe5Var3 == null || pe5Var3.a.isEmpty()) ? false : true;
                if (ycdVar.o0 != z) {
                    ycdVar.b1(z);
                }
                if (z && ycdVar.Q0) {
                    ufd ufdVar = ycdVar.r0;
                    if (ufdVar != null) {
                        ufdVar.b(false);
                    }
                    if (ycdVar.o0) {
                        ycdVar.Q0 = false;
                        ycdVar.n0 = 1;
                        eu1 eu1Var = ycdVar.A0;
                        if (eu1Var != null) {
                            eu1Var.setPosition(1);
                        }
                    } else {
                        ycdVar.Q0 = true;
                    }
                }
                za zaVar = ycdVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    ycdVar.q1(true);
                    break;
                }
                break;
            case 7:
                ycdVar.p0(false);
                break;
            case 8:
                ycdVar.S0();
                break;
            case 9:
                ptc ptcVar = ycdVar.C0[1];
                if (ycdVar.n0 == 1 && ptcVar != null && ptcVar.K && (pe5Var2 = ycdVar.P0) != null && !pe5Var2.i && !pe5Var2.g && pe5Var2.m == null && ptcVar.i3.M0() >= ptcVar.j3.H.size() - 3) {
                    ycdVar.P0.f();
                    break;
                }
                break;
            case 10:
                ycdVar.U0(true);
                break;
            case 11:
                ycdVar.U0(false);
                break;
            case 12:
                ycdVar.U0(false);
                break;
            case 13:
                if (ycdVar.V.isAttachedToWindow()) {
                    if (!ycdVar.a.canScrollVertically(-1)) {
                        ycdVar.a.i3.g1(0, 0);
                    }
                    ycdVar.V.requestLayout();
                    break;
                }
                break;
            case 14:
                ycdVar.Y0 = null;
                break;
            case 15:
                ycdVar.q0();
                break;
            case 16:
                ycdVar.m1();
                break;
            case 17:
                ycdVar.V.post(new gbd(ycdVar, (byte) 13));
                break;
            case 18:
                b61.b0(ycdVar).N(uo6.M0(2131745423, null), uo6.M0(2131751028, null)).j();
                break;
            default:
                ycdVar.H0();
                break;
        }
    }
}
