// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class aja extends d6 {
    public final /* synthetic */ t7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ bja c;

    public aja(bja bjaVar, t7 t7Var, long j) {
        this.c = bjaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override // d6
    public final void b(int i) {
        c8 c8Var;
        c8 c8Var2;
        bja bjaVar = this.c;
        reb rebVar = bjaVar.S1;
        if (i != 1) {
            if (i == -1) {
                bjaVar.dismiss();
                return;
            }
            return;
        }
        y56 y56Var = bjaVar.X1;
        if (y56Var != null) {
            y56Var.v();
        }
        y56 I = y56.I(bjaVar.c, bjaVar.K0, this.a);
        bjaVar.X1 = I;
        long e = ztc.h(bjaVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : dg2.w(5, ep7.s1(bjaVar.a).M0(Long.valueOf(-j)));
        c8 c8Var3 = new c8(0, I.d, I.e, false, false);
        I.c(c8Var3);
        I.k();
        c8 g = I.g();
        g.setText(on6.M0(2131750120, null));
        c8 g2 = I.g();
        g2.setText(on6.M0(2131750124, null));
        c8 g3 = I.g();
        g3.setText(on6.M0(2131750119, null));
        c8 g4 = I.g();
        g4.setText(on6.M0(2131750121, null));
        if (w) {
            I.k();
            c8 g5 = I.g();
            g5.setText(on6.M0(2131750126, null));
            c8 g6 = I.g();
            g6.setText(on6.M0(2131750125, null));
            c8Var2 = g6;
            c8Var = g5;
        } else {
            c8Var = null;
            c8Var2 = null;
        }
        zia ziaVar = new zia(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
        ziaVar.run();
        c8Var3.setOnClickListener(new g59(this, ziaVar, (byte) 11));
        ea9.l(g, rebVar, ziaVar, 1);
        ea9.l(g2, rebVar, ziaVar, 2);
        ea9.l(g3, rebVar, ziaVar, 4);
        ea9.l(g4, rebVar, ziaVar, 8);
        if (w) {
            ea9.l(c8Var, rebVar, ziaVar, 256);
            ea9.l(c8Var2, rebVar, ziaVar, 512);
        }
        I.q0 = true;
        I.Q = false;
        I.s = (short) 0;
        I.c0();
    }
}
