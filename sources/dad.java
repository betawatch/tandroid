// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dad implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbd b;

    public /* synthetic */ dad(vbd vbdVar, byte b) {
        this.a = b;
        this.b = vbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kd5 kd5Var;
        kd5 kd5Var2;
        byte b = this.a;
        vbd vbdVar = this.b;
        switch (b) {
            case 0:
                vbdVar.presentFragment(new jed());
                break;
            case 1:
                vbdVar.presentFragment(new c0c());
                break;
            case 2:
                vbdVar.I0();
                break;
            case 3:
                vbdVar.J0();
                break;
            case 4:
                vbdVar.S0(false);
                break;
            case 5:
                vbdVar.t1();
                break;
            case 6:
                zdd zddVar = vbdVar.s0;
                if (zddVar != null && (kd5Var = vbdVar.P0) != null) {
                    zddVar.a0(kd5Var);
                }
                kd5 kd5Var3 = vbdVar.P0;
                boolean z = (kd5Var3 == null || kd5Var3.a.isEmpty()) ? false : true;
                if (vbdVar.o0 != z) {
                    vbdVar.Z0(z);
                }
                if (z && vbdVar.Q0) {
                    ped pedVar = vbdVar.r0;
                    if (pedVar != null) {
                        pedVar.b(false);
                    }
                    if (vbdVar.o0) {
                        vbdVar.Q0 = false;
                        vbdVar.n0 = 1;
                        jt1 jt1Var = vbdVar.A0;
                        if (jt1Var != null) {
                            jt1Var.setPosition(1);
                        }
                    } else {
                        vbdVar.Q0 = true;
                    }
                }
                za zaVar = vbdVar.a;
                if (zaVar != null && zaVar.k3 != null) {
                    vbdVar.n1(true);
                    break;
                }
                break;
            case 7:
                vbdVar.p0(false);
                break;
            case 8:
                vbdVar.Q0();
                break;
            case 9:
                qsc qscVar = vbdVar.C0[1];
                if (vbdVar.n0 == 1 && qscVar != null && qscVar.K && (kd5Var2 = vbdVar.P0) != null && !kd5Var2.i && !kd5Var2.g && kd5Var2.m == null && qscVar.j3.M0() >= qscVar.k3.H.size() - 3) {
                    vbdVar.P0.e();
                    break;
                }
                break;
            case 10:
                vbdVar.S0(true);
                break;
            case 11:
                vbdVar.S0(false);
                break;
            case 12:
                vbdVar.S0(false);
                break;
            case 13:
                if (vbdVar.V.isAttachedToWindow()) {
                    if (!vbdVar.a.canScrollVertically(-1)) {
                        vbdVar.a.j3.g1(0, 0);
                    }
                    vbdVar.V.requestLayout();
                    break;
                }
                break;
            case 14:
                vbdVar.Y0 = null;
                break;
            case 15:
                vbdVar.q0();
                break;
            case 16:
                vbdVar.j1();
                break;
            case 17:
                d51.b0(vbdVar).N(on6.M0(2131745465, null), on6.M0(2131751064, null)).j();
                break;
            case 18:
                vbdVar.V.post(new dad(vbdVar, (byte) 13));
                break;
            default:
                vbdVar.H0();
                break;
        }
    }
}
