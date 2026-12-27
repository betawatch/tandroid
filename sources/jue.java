// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwe b;

    public /* synthetic */ jue(bwe bweVar, byte b) {
        this.a = b;
        this.b = bweVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        le5 le5Var;
        le5 le5Var2;
        byte b = this.a;
        bwe bweVar = this.b;
        switch (b) {
            case 0:
                bweVar.presentFragment(new rye());
                break;
            case 1:
                bweVar.presentFragment(new zjd());
                break;
            case 2:
                bweVar.I0();
                break;
            case 3:
                bweVar.J0();
                break;
            case 4:
                bweVar.U0(false);
                break;
            case 5:
                bweVar.w1();
                break;
            case 6:
                gye gyeVar = bweVar.s0;
                if (gyeVar != null && (le5Var = bweVar.P0) != null) {
                    gyeVar.a0(le5Var);
                }
                le5 le5Var3 = bweVar.P0;
                boolean z = (le5Var3 == null || le5Var3.a.isEmpty()) ? false : true;
                if (bweVar.o0 != z) {
                    bweVar.b1(z);
                }
                if (z && bweVar.Q0) {
                    wye wyeVar = bweVar.r0;
                    if (wyeVar != null) {
                        wyeVar.b(false);
                    }
                    if (bweVar.o0) {
                        bweVar.Q0 = false;
                        bweVar.n0 = 1;
                        yt1 yt1Var = bweVar.A0;
                        if (yt1Var != null) {
                            yt1Var.setPosition(1);
                        }
                    } else {
                        bweVar.Q0 = true;
                    }
                }
                za zaVar = bweVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    bweVar.q1(true);
                    break;
                }
                break;
            case 7:
                bweVar.q0(false);
                break;
            case 8:
                bweVar.S0();
                break;
            case 9:
                qce qceVar = bweVar.C0[1];
                if (bweVar.n0 == 1 && qceVar != null && qceVar.K && (le5Var2 = bweVar.P0) != null && !le5Var2.i && !le5Var2.g && le5Var2.m == null && qceVar.i3.M0() >= qceVar.j3.H.size() - 3) {
                    bweVar.P0.f();
                    break;
                }
                break;
            case 10:
                bweVar.U0(true);
                break;
            case 11:
                bweVar.U0(false);
                break;
            case 12:
                bweVar.U0(false);
                break;
            case 13:
                if (bweVar.V.isAttachedToWindow()) {
                    if (!bweVar.a.canScrollVertically(-1)) {
                        bweVar.a.i3.g1(0, 0);
                    }
                    bweVar.V.requestLayout();
                    break;
                }
                break;
            case 14:
                bweVar.Y0 = null;
                break;
            case 15:
                bweVar.r0();
                break;
            case 16:
                bweVar.m1();
                break;
            case 17:
                bweVar.V.post(new jue(bweVar, (byte) 13));
                break;
            case 18:
                w51.b0(bweVar).N(oo6.M0(2131745423, null), oo6.M0(2131751028, null)).j();
                break;
            default:
                bweVar.H0();
                break;
        }
    }
}
