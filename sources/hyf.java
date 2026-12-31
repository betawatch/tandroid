// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class hyf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wzf b;

    public /* synthetic */ hyf(wzf wzfVar, byte b) {
        this.a = b;
        this.b = wzfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q75 q75Var;
        q75 q75Var2;
        byte b = this.a;
        wzf wzfVar = this.b;
        switch (b) {
            case 0:
                wzfVar.presentFragment(new j2g());
                break;
            case 1:
                wzfVar.presentFragment(new zoe());
                break;
            case 2:
                wzfVar.I0();
                break;
            case 3:
                wzfVar.J0();
                break;
            case 4:
                wzfVar.U0(false);
                break;
            case 5:
                wzfVar.w1();
                break;
            case 6:
                y1g y1gVar = wzfVar.s0;
                if (y1gVar != null && (q75Var = wzfVar.P0) != null) {
                    y1gVar.a0(q75Var);
                }
                q75 q75Var3 = wzfVar.P0;
                boolean z = (q75Var3 == null || q75Var3.a.isEmpty()) ? false : true;
                if (wzfVar.o0 != z) {
                    wzfVar.b1(z);
                }
                if (z && wzfVar.Q0) {
                    o2g o2gVar = wzfVar.r0;
                    if (o2gVar != null) {
                        o2gVar.b(false);
                    }
                    if (wzfVar.o0) {
                        wzfVar.Q0 = false;
                        wzfVar.n0 = 1;
                        tr1 tr1Var = wzfVar.A0;
                        if (tr1Var != null) {
                            tr1Var.setPosition(1);
                        }
                    } else {
                        wzfVar.Q0 = true;
                    }
                }
                za zaVar = wzfVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    wzfVar.q1(true);
                    break;
                }
                break;
            case 7:
                wzfVar.p0(false);
                break;
            case 8:
                wzfVar.S0();
                break;
            case 9:
                pgf pgfVar = wzfVar.C0[1];
                if (wzfVar.n0 == 1 && pgfVar != null && pgfVar.K && (q75Var2 = wzfVar.P0) != null && !q75Var2.i && !q75Var2.g && q75Var2.m == null && pgfVar.i3.M0() >= pgfVar.j3.H.size() - 3) {
                    wzfVar.P0.f();
                    break;
                }
                break;
            case 10:
                wzfVar.U0(true);
                break;
            case 11:
                wzfVar.U0(false);
                break;
            case 12:
                wzfVar.U0(false);
                break;
            case 13:
                if (wzfVar.V.isAttachedToWindow()) {
                    if (!wzfVar.a.canScrollVertically(-1)) {
                        wzfVar.a.i3.g1(0, 0);
                    }
                    wzfVar.V.requestLayout();
                    break;
                }
                break;
            case 14:
                wzfVar.Y0 = null;
                break;
            case 15:
                wzfVar.q0();
                break;
            case 16:
                wzfVar.m1();
                break;
            case 17:
                wzfVar.V.post(new hyf(wzfVar, (byte) 13));
                break;
            case 18:
                j41.b0(wzfVar).N(rf6.M0(2131745390, null), rf6.M0(2131751028, null)).j();
                break;
            default:
                wzfVar.H0();
                break;
        }
    }
}
