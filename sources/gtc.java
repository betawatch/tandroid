// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gtc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zuc b;

    public /* synthetic */ gtc(zuc zucVar, byte b) {
        this.a = b;
        this.b = zucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p45 p45Var;
        p45 p45Var2;
        byte b = this.a;
        zuc zucVar = this.b;
        switch (b) {
            case 0:
                zucVar.presentFragment(new nxc());
                break;
            case 1:
                zucVar.presentFragment(new qlb());
                break;
            case 2:
                zucVar.z0();
                break;
            case 3:
                zucVar.A0();
                break;
            case 4:
                zucVar.J0(false);
                break;
            case 5:
                zucVar.k1();
                break;
            case 6:
                dxc dxcVar = zucVar.p0;
                if (dxcVar != null && (p45Var = zucVar.M0) != null) {
                    dxcVar.a0(p45Var);
                }
                p45 p45Var3 = zucVar.M0;
                boolean z = (p45Var3 == null || p45Var3.a.isEmpty()) ? false : true;
                if (zucVar.l0 != z) {
                    zucVar.Q0(z);
                }
                if (z && zucVar.N0) {
                    sxc sxcVar = zucVar.o0;
                    if (sxcVar != null) {
                        sxcVar.b(false);
                    }
                    if (zucVar.l0) {
                        zucVar.N0 = false;
                        zucVar.k0 = 1;
                        kr1 kr1Var = zucVar.x0;
                        if (kr1Var != null) {
                            kr1Var.setPosition(1);
                        }
                    } else {
                        zucVar.N0 = true;
                    }
                }
                wa waVar = zucVar.a;
                if (waVar != null && waVar.g3 != null) {
                    zucVar.e1(true);
                    break;
                }
                break;
            case 7:
                zucVar.h0(false);
                break;
            case 8:
                zucVar.H0();
                break;
            case 9:
                odc odcVar = zucVar.z0[1];
                if (zucVar.k0 == 1 && odcVar != null && odcVar.H && (p45Var2 = zucVar.M0) != null && !p45Var2.i && !p45Var2.g && p45Var2.m == null && odcVar.f3.M0() >= odcVar.g3.E.size() - 3) {
                    zucVar.M0.e();
                    break;
                }
                break;
            case 10:
                zucVar.J0(true);
                break;
            case 11:
                zucVar.J0(false);
                break;
            case 12:
                zucVar.J0(false);
                break;
            case 13:
                if (zucVar.S.isAttachedToWindow()) {
                    if (!zucVar.a.canScrollVertically(-1)) {
                        zucVar.a.f3.g1(0, 0);
                    }
                    zucVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                zucVar.V0 = null;
                break;
            case 15:
                zucVar.i0();
                break;
            case 16:
                zucVar.a1();
                break;
            case 17:
                e31.b0(zucVar).N(xd6.M0(2131745581, null), xd6.M0(2131751062, null)).j();
                break;
            case 18:
                zucVar.S.post(new gtc(zucVar, (byte) 13));
                break;
            default:
                zucVar.y0();
                break;
        }
    }
}
