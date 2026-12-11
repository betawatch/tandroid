// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class nxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hzc b;

    public /* synthetic */ nxc(hzc hzcVar, byte b) {
        this.a = b;
        this.b = hzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b85 b85Var;
        b85 b85Var2;
        byte b = this.a;
        hzc hzcVar = this.b;
        switch (b) {
            case 0:
                hzcVar.presentFragment(new t1d());
                break;
            case 1:
                hzcVar.presentFragment(new cqb());
                break;
            case 2:
                hzcVar.B0();
                break;
            case 3:
                hzcVar.C0();
                break;
            case 4:
                hzcVar.L0(false);
                break;
            case 5:
                hzcVar.m1();
                break;
            case 6:
                k1d k1dVar = hzcVar.p0;
                if (k1dVar != null && (b85Var = hzcVar.M0) != null) {
                    k1dVar.a0(b85Var);
                }
                b85 b85Var3 = hzcVar.M0;
                boolean z = (b85Var3 == null || b85Var3.a.isEmpty()) ? false : true;
                if (hzcVar.l0 != z) {
                    hzcVar.S0(z);
                }
                if (z && hzcVar.N0) {
                    y1d y1dVar = hzcVar.o0;
                    if (y1dVar != null) {
                        y1dVar.b(false);
                    }
                    if (hzcVar.l0) {
                        hzcVar.N0 = false;
                        hzcVar.k0 = 1;
                        rs1 rs1Var = hzcVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    } else {
                        hzcVar.N0 = true;
                    }
                }
                ya yaVar = hzcVar.a;
                if (yaVar != null && yaVar.h3 != null) {
                    hzcVar.g1(true);
                    break;
                }
                break;
            case 7:
                hzcVar.j0(false);
                break;
            case 8:
                hzcVar.J0();
                break;
            case 9:
                whc whcVar = hzcVar.z0[1];
                if (hzcVar.k0 == 1 && whcVar != null && whcVar.H && (b85Var2 = hzcVar.M0) != null && !b85Var2.i && !b85Var2.g && b85Var2.m == null && whcVar.g3.M0() >= whcVar.h3.E.size() - 3) {
                    hzcVar.M0.e();
                    break;
                }
                break;
            case 10:
                hzcVar.L0(true);
                break;
            case 11:
                hzcVar.L0(false);
                break;
            case 12:
                hzcVar.L0(false);
                break;
            case 13:
                if (hzcVar.S.isAttachedToWindow()) {
                    if (!hzcVar.a.canScrollVertically(-1)) {
                        hzcVar.a.g3.g1(0, 0);
                    }
                    hzcVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                hzcVar.V0 = null;
                break;
            case 15:
                hzcVar.k0();
                break;
            case 16:
                hzcVar.c1();
                break;
            case 17:
                m41.b0(hzcVar).N(jh6.M0(2131745517, null), jh6.M0(2131751064, null)).j();
                break;
            case 18:
                hzcVar.S.post(new nxc(hzcVar, (byte) 13));
                break;
            default:
                hzcVar.A0();
                break;
        }
    }
}
