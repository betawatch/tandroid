// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fba extends d6 {
    public final /* synthetic */ t7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ gba c;

    public fba(gba gbaVar, t7 t7Var, long j) {
        this.c = gbaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override // d6
    public final void b(int i) {
        c8 c8Var;
        c8 c8Var2;
        gba gbaVar = this.c;
        v6b v6bVar = gbaVar.P1;
        if (i != 1) {
            if (i == -1) {
                gbaVar.dismiss();
                return;
            }
            return;
        }
        t06 t06Var = gbaVar.U1;
        if (t06Var != null) {
            t06Var.v();
        }
        t06 I = t06.I(gbaVar.c, gbaVar.H0, this.a);
        gbaVar.U1 = I;
        long e = glc.h(gbaVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : bf2.w(5, mj7.s1(gbaVar.a).M0(Long.valueOf(-j)));
        c8 c8Var3 = new c8(0, I.d, I.e, false, false);
        I.c(c8Var3);
        I.k();
        c8 g = I.g();
        g.setText(ii6.M0(2131750144, null));
        c8 g2 = I.g();
        g2.setText(ii6.M0(2131750148, null));
        c8 g3 = I.g();
        g3.setText(ii6.M0(2131750143, null));
        c8 g4 = I.g();
        g4.setText(ii6.M0(2131750145, null));
        if (w) {
            I.k();
            c8 g5 = I.g();
            g5.setText(ii6.M0(2131750150, null));
            c8 g6 = I.g();
            g6.setText(ii6.M0(2131750149, null));
            c8Var2 = g6;
            c8Var = g5;
        } else {
            c8Var = null;
            c8Var2 = null;
        }
        eba ebaVar = new eba(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
        ebaVar.run();
        c8Var3.setOnClickListener(new ly8(this, ebaVar, (byte) 11));
        k39.l(g, v6bVar, ebaVar, 1);
        k39.l(g2, v6bVar, ebaVar, 2);
        k39.l(g3, v6bVar, ebaVar, 4);
        k39.l(g4, v6bVar, ebaVar, 8);
        if (w) {
            k39.l(c8Var, v6bVar, ebaVar, 256);
            k39.l(c8Var2, v6bVar, ebaVar, 512);
        }
        I.q0 = true;
        I.Q = false;
        I.s = (short) 0;
        I.c0();
    }
}
