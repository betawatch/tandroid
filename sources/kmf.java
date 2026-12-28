// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kmf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cof b;

    public /* synthetic */ kmf(cof cofVar, byte b) {
        this.a = b;
        this.b = cofVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ja5 ja5Var;
        ja5 ja5Var2;
        byte b = this.a;
        cof cofVar = this.b;
        switch (b) {
            case 0:
                cofVar.presentFragment(new sqf());
                break;
            case 1:
                cofVar.presentFragment(new ade());
                break;
            case 2:
                cofVar.I0();
                break;
            case 3:
                cofVar.J0();
                break;
            case 4:
                cofVar.U0(false);
                break;
            case 5:
                cofVar.w1();
                break;
            case 6:
                hqf hqfVar = cofVar.s0;
                if (hqfVar != null && (ja5Var = cofVar.P0) != null) {
                    hqfVar.a0(ja5Var);
                }
                ja5 ja5Var3 = cofVar.P0;
                boolean z = (ja5Var3 == null || ja5Var3.a.isEmpty()) ? false : true;
                if (cofVar.o0 != z) {
                    cofVar.b1(z);
                }
                if (z && cofVar.Q0) {
                    xqf xqfVar = cofVar.r0;
                    if (xqfVar != null) {
                        xqfVar.b(false);
                    }
                    if (cofVar.o0) {
                        cofVar.Q0 = false;
                        cofVar.n0 = 1;
                        ms1 ms1Var = cofVar.A0;
                        if (ms1Var != null) {
                            ms1Var.setPosition(1);
                        }
                    } else {
                        cofVar.Q0 = true;
                    }
                }
                xa xaVar = cofVar.a;
                if (xaVar != null && xaVar.j3 != null) {
                    cofVar.q1(true);
                    break;
                }
                break;
            case 7:
                cofVar.q0(false);
                break;
            case 8:
                cofVar.S0();
                break;
            case 9:
                t4f t4fVar = cofVar.C0[1];
                if (cofVar.n0 == 1 && t4fVar != null && t4fVar.K && (ja5Var2 = cofVar.P0) != null && !ja5Var2.i && !ja5Var2.g && ja5Var2.m == null && t4fVar.i3.M0() >= t4fVar.j3.H.size() - 3) {
                    cofVar.P0.f();
                    break;
                }
                break;
            case 10:
                cofVar.U0(true);
                break;
            case 11:
                cofVar.U0(false);
                break;
            case 12:
                cofVar.U0(false);
                break;
            case 13:
                if (cofVar.V.isAttachedToWindow()) {
                    if (!cofVar.a.canScrollVertically(-1)) {
                        cofVar.a.i3.g1(0, 0);
                    }
                    cofVar.V.requestLayout();
                    break;
                }
                break;
            case 14:
                cofVar.Y0 = null;
                break;
            case 15:
                cofVar.r0();
                break;
            case 16:
                cofVar.m1();
                break;
            case 17:
                cofVar.V.post(new kmf(cofVar, (byte) 13));
                break;
            case 18:
                u41.b0(cofVar).N(ki6.M0(2131745423, null), ki6.M0(2131751028, null)).j();
                break;
            default:
                cofVar.H0();
                break;
        }
    }
}
