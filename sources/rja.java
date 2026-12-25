// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rja extends d6 {
    public final /* synthetic */ t7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ sja c;

    public rja(sja sjaVar, t7 t7Var, long j) {
        this.c = sjaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override // d6
    public final void b(int i) {
        c8 c8Var;
        c8 c8Var2;
        sja sjaVar = this.c;
        qfb qfbVar = sjaVar.S1;
        if (i != 1) {
            if (i == -1) {
                sjaVar.dismiss();
                return;
            }
            return;
        }
        d76 d76Var = sjaVar.X1;
        if (d76Var != null) {
            d76Var.v();
        }
        d76 I = d76.I(sjaVar.c, sjaVar.K0, this.a);
        sjaVar.X1 = I;
        long e = yuc.h(sjaVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : fh2.w(5, cq7.w1(sjaVar.a).O0(Long.valueOf(-j)));
        c8 c8Var3 = new c8(0, I.d, I.e, false, false);
        I.c(c8Var3);
        I.k();
        c8 g = I.g();
        g.setText(uo6.M0(2131750073, null));
        c8 g2 = I.g();
        g2.setText(uo6.M0(2131750077, null));
        c8 g3 = I.g();
        g3.setText(uo6.M0(2131750072, null));
        c8 g4 = I.g();
        g4.setText(uo6.M0(2131750074, null));
        if (w) {
            I.k();
            c8 g5 = I.g();
            g5.setText(uo6.M0(2131750079, null));
            c8 g6 = I.g();
            g6.setText(uo6.M0(2131750078, null));
            c8Var2 = g6;
            c8Var = g5;
        } else {
            c8Var = null;
            c8Var2 = null;
        }
        qja qjaVar = new qja(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
        qjaVar.run();
        c8Var3.setOnClickListener(new t59(this, qjaVar, (byte) 11));
        ta9.l(g, qfbVar, qjaVar, 1);
        ta9.l(g2, qfbVar, qjaVar, 2);
        ta9.l(g3, qfbVar, qjaVar, 4);
        ta9.l(g4, qfbVar, qjaVar, 8);
        if (w) {
            ta9.l(c8Var, qfbVar, qjaVar, 256);
            ta9.l(c8Var2, qfbVar, qjaVar, 512);
        }
        I.q0 = true;
        I.Q = false;
        I.s = (short) 0;
        I.c0();
    }
}
