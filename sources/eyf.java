// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class eyf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ szf b;

    public /* synthetic */ eyf(szf szfVar, byte b) {
        this.a = b;
        this.b = szfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u55 u55Var;
        u55 u55Var2;
        byte b = this.a;
        szf szfVar = this.b;
        switch (b) {
            case 0:
                szfVar.presentFragment(new f2g());
                break;
            case 1:
                szfVar.presentFragment(new epe());
                break;
            case 2:
                szfVar.I0();
                break;
            case 3:
                szfVar.J0();
                break;
            case 4:
                szfVar.U0(false);
                break;
            case 5:
                szfVar.w1();
                break;
            case 6:
                u1g u1gVar = szfVar.s0;
                if (u1gVar != null && (u55Var = szfVar.P0) != null) {
                    u1gVar.a0(u55Var);
                }
                u55 u55Var3 = szfVar.P0;
                boolean z = (u55Var3 == null || u55Var3.a.isEmpty()) ? false : true;
                if (szfVar.o0 != z) {
                    szfVar.b1(z);
                }
                if (z && szfVar.Q0) {
                    l2g l2gVar = szfVar.r0;
                    if (l2gVar != null) {
                        l2gVar.b(false);
                    }
                    if (szfVar.o0) {
                        szfVar.Q0 = false;
                        szfVar.n0 = 1;
                        lr1 lr1Var = szfVar.A0;
                        if (lr1Var != null) {
                            lr1Var.setPosition(1);
                        }
                    } else {
                        szfVar.Q0 = true;
                    }
                }
                za zaVar = szfVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    szfVar.q1(true);
                    break;
                }
                break;
            case 7:
                szfVar.p0(false);
                break;
            case 8:
                szfVar.S0();
                break;
            case 9:
                ogf ogfVar = szfVar.C0[1];
                if (szfVar.n0 == 1 && ogfVar != null && ogfVar.K && (u55Var2 = szfVar.P0) != null && !u55Var2.i && !u55Var2.g && u55Var2.m == null && ogfVar.i3.M0() >= ogfVar.j3.H.size() - 3) {
                    szfVar.P0.f();
                    break;
                }
                break;
            case 10:
                szfVar.U0(true);
                break;
            case 11:
                szfVar.U0(false);
                break;
            case 12:
                szfVar.U0(false);
                break;
            case 13:
                if (szfVar.V.isAttachedToWindow()) {
                    if (!szfVar.a.canScrollVertically(-1)) {
                        szfVar.a.i3.g1(0, 0);
                    }
                    szfVar.V.requestLayout();
                    break;
                }
                break;
            case 14:
                szfVar.Y0 = null;
                break;
            case 15:
                szfVar.r0();
                break;
            case 16:
                szfVar.m1();
                break;
            case 17:
                szfVar.V.post(new eyf(szfVar, (byte) 13));
                break;
            case 18:
                d41.b0(szfVar).O(md6.M0(2131745390, null), md6.M0(2131751028, null)).j();
                break;
            default:
                szfVar.H0();
                break;
        }
    }
}
