// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class juc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cwc b;

    public /* synthetic */ juc(cwc cwcVar, byte b) {
        this.a = b;
        this.b = cwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n55 n55Var;
        n55 n55Var2;
        byte b = this.a;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                cwcVar.presentFragment(new ryc());
                break;
            case 1:
                cwcVar.presentFragment(new vmb());
                break;
            case 2:
                cwcVar.z0();
                break;
            case 3:
                cwcVar.A0();
                break;
            case 4:
                cwcVar.J0(false);
                break;
            case 5:
                cwcVar.k1();
                break;
            case 6:
                hyc hycVar = cwcVar.p0;
                if (hycVar != null && (n55Var = cwcVar.M0) != null) {
                    hycVar.a0(n55Var);
                }
                n55 n55Var3 = cwcVar.M0;
                boolean z = (n55Var3 == null || n55Var3.a.isEmpty()) ? false : true;
                if (cwcVar.l0 != z) {
                    cwcVar.Q0(z);
                }
                if (z && cwcVar.N0) {
                    wyc wycVar = cwcVar.o0;
                    if (wycVar != null) {
                        wycVar.b(false);
                    }
                    if (cwcVar.l0) {
                        cwcVar.N0 = false;
                        cwcVar.k0 = 1;
                        vr1 vr1Var = cwcVar.x0;
                        if (vr1Var != null) {
                            vr1Var.setPosition(1);
                        }
                    } else {
                        cwcVar.N0 = true;
                    }
                }
                va vaVar = cwcVar.a;
                if (vaVar != null && vaVar.g3 != null) {
                    cwcVar.e1(true);
                    break;
                }
                break;
            case 7:
                cwcVar.h0(false);
                break;
            case 8:
                cwcVar.H0();
                break;
            case 9:
                tec tecVar = cwcVar.z0[1];
                if (cwcVar.k0 == 1 && tecVar != null && tecVar.H && (n55Var2 = cwcVar.M0) != null && !n55Var2.i && !n55Var2.g && n55Var2.m == null && tecVar.f3.M0() >= tecVar.g3.E.size() - 3) {
                    cwcVar.M0.e();
                    break;
                }
                break;
            case 10:
                cwcVar.J0(true);
                break;
            case 11:
                cwcVar.J0(false);
                break;
            case 12:
                cwcVar.J0(false);
                break;
            case 13:
                if (cwcVar.S.isAttachedToWindow()) {
                    if (!cwcVar.a.canScrollVertically(-1)) {
                        cwcVar.a.f3.g1(0, 0);
                    }
                    cwcVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                cwcVar.V0 = null;
                break;
            case 15:
                cwcVar.i0();
                break;
            case 16:
                cwcVar.a1();
                break;
            case 17:
                p31.b0(cwcVar).N(ve6.M0(2131745581, null), ve6.M0(2131751062, null)).j();
                break;
            case 18:
                cwcVar.S.post(new juc(cwcVar, (byte) 13));
                break;
            default:
                cwcVar.y0();
                break;
        }
    }
}
