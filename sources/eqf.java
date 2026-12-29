// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class eqf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrf b;

    public /* synthetic */ eqf(wrf wrfVar, byte b) {
        this.a = b;
        this.b = wrfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ka5 ka5Var;
        ka5 ka5Var2;
        byte b = this.a;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                wrfVar.presentFragment(new luf());
                break;
            case 1:
                wrfVar.presentFragment(new wfe());
                break;
            case 2:
                wrfVar.I0();
                break;
            case 3:
                wrfVar.J0();
                break;
            case 4:
                wrfVar.U0(false);
                break;
            case 5:
                wrfVar.w1();
                break;
            case 6:
                auf aufVar = wrfVar.s0;
                if (aufVar != null && (ka5Var = wrfVar.P0) != null) {
                    aufVar.a0(ka5Var);
                }
                ka5 ka5Var3 = wrfVar.P0;
                boolean z = (ka5Var3 == null || ka5Var3.a.isEmpty()) ? false : true;
                if (wrfVar.o0 != z) {
                    wrfVar.b1(z);
                }
                if (z && wrfVar.Q0) {
                    quf qufVar = wrfVar.r0;
                    if (qufVar != null) {
                        qufVar.b(false);
                    }
                    if (wrfVar.o0) {
                        wrfVar.Q0 = false;
                        wrfVar.n0 = 1;
                        os1 os1Var = wrfVar.A0;
                        if (os1Var != null) {
                            os1Var.setPosition(1);
                        }
                    } else {
                        wrfVar.Q0 = true;
                    }
                }
                xa xaVar = wrfVar.a;
                if (xaVar != null && xaVar.j3 != null) {
                    wrfVar.q1(true);
                    break;
                }
                break;
            case 7:
                wrfVar.q0(false);
                break;
            case 8:
                wrfVar.S0();
                break;
            case 9:
                l8f l8fVar = wrfVar.C0[1];
                if (wrfVar.n0 == 1 && l8fVar != null && l8fVar.K && (ka5Var2 = wrfVar.P0) != null && !ka5Var2.i && !ka5Var2.g && ka5Var2.m == null && l8fVar.i3.M0() >= l8fVar.j3.H.size() - 3) {
                    wrfVar.P0.f();
                    break;
                }
                break;
            case 10:
                wrfVar.U0(true);
                break;
            case 11:
                wrfVar.U0(false);
                break;
            case 12:
                wrfVar.U0(false);
                break;
            case 13:
                if (wrfVar.V.isAttachedToWindow()) {
                    if (!wrfVar.a.canScrollVertically(-1)) {
                        wrfVar.a.i3.g1(0, 0);
                    }
                    wrfVar.V.requestLayout();
                    break;
                }
                break;
            case 14:
                wrfVar.Y0 = null;
                break;
            case 15:
                wrfVar.r0();
                break;
            case 16:
                wrfVar.m1();
                break;
            case 17:
                wrfVar.V.post(new eqf(wrfVar, (byte) 13));
                break;
            case 18:
                v41.b0(wrfVar).N(fj6.M0(2131745390, null), fj6.M0(2131751028, null)).j();
                break;
            default:
                wrfVar.H0();
                break;
        }
    }
}
