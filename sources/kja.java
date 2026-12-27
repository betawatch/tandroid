// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kja extends d6 {
    public final /* synthetic */ t7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ lja c;

    public kja(lja ljaVar, t7 t7Var, long j) {
        this.c = ljaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override // d6
    public final void b(int i) {
        c8 c8Var;
        c8 c8Var2;
        lja ljaVar = this.c;
        kfb kfbVar = ljaVar.S1;
        if (i != 1) {
            if (i == -1) {
                ljaVar.dismiss();
                return;
            }
            return;
        }
        w66 w66Var = ljaVar.X1;
        if (w66Var != null) {
            w66Var.v();
        }
        w66 I = w66.I(ljaVar.c, ljaVar.K0, this.a);
        ljaVar.X1 = I;
        long e = aee.h(ljaVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : xg2.w(5, wp7.w1(ljaVar.a).O0(Long.valueOf(-j)));
        c8 c8Var3 = new c8(0, I.d, I.e, false, false);
        I.c(c8Var3);
        I.k();
        c8 g = I.g();
        g.setText(oo6.M0(2131750073, null));
        c8 g2 = I.g();
        g2.setText(oo6.M0(2131750077, null));
        c8 g3 = I.g();
        g3.setText(oo6.M0(2131750072, null));
        c8 g4 = I.g();
        g4.setText(oo6.M0(2131750074, null));
        if (w) {
            I.k();
            c8 g5 = I.g();
            g5.setText(oo6.M0(2131750079, null));
            c8 g6 = I.g();
            g6.setText(oo6.M0(2131750078, null));
            c8Var2 = g6;
            c8Var = g5;
        } else {
            c8Var = null;
            c8Var2 = null;
        }
        jja jjaVar = new jja(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
        jjaVar.run();
        c8Var3.setOnClickListener(new o59(this, jjaVar, (byte) 11));
        pa9.l(g, kfbVar, jjaVar, 1);
        pa9.l(g2, kfbVar, jjaVar, 2);
        pa9.l(g3, kfbVar, jjaVar, 4);
        pa9.l(g4, kfbVar, jjaVar, 8);
        if (w) {
            pa9.l(c8Var, kfbVar, jjaVar, 256);
            pa9.l(c8Var2, kfbVar, jjaVar, 512);
        }
        I.q0 = true;
        I.Q = false;
        I.s = (short) 0;
        I.c0();
    }
}
