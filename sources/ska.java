// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ska extends d6 {
    public final /* synthetic */ t7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ tka c;

    public ska(tka tkaVar, t7 t7Var, long j) {
        this.c = tkaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override // d6
    public final void b(int i) {
        c8 c8Var;
        c8 c8Var2;
        tka tkaVar = this.c;
        pgb pgbVar = tkaVar.S1;
        if (i != 1) {
            if (i == -1) {
                tkaVar.dismiss();
                return;
            }
            return;
        }
        g76 g76Var = tkaVar.X1;
        if (g76Var != null) {
            g76Var.v();
        }
        g76 I = g76.I(tkaVar.c, tkaVar.K0, this.a);
        tkaVar.X1 = I;
        long e = hwc.h(tkaVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : hh2.w(5, pq7.v1(tkaVar.a).N0(Long.valueOf(-j)));
        c8 c8Var3 = new c8(0, I.d, I.e, false, false);
        I.c(c8Var3);
        I.k();
        c8 g = I.g();
        g.setText(xo6.M0(2131750074, null));
        c8 g2 = I.g();
        g2.setText(xo6.M0(2131750078, null));
        c8 g3 = I.g();
        g3.setText(xo6.M0(2131750073, null));
        c8 g4 = I.g();
        g4.setText(xo6.M0(2131750075, null));
        if (w) {
            I.k();
            c8 g5 = I.g();
            g5.setText(xo6.M0(2131750080, null));
            c8 g6 = I.g();
            g6.setText(xo6.M0(2131750079, null));
            c8Var2 = g6;
            c8Var = g5;
        } else {
            c8Var = null;
            c8Var2 = null;
        }
        rka rkaVar = new rka(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
        rkaVar.run();
        c8Var3.setOnClickListener(new s69(this, rkaVar, (byte) 11));
        sb9.l(g, pgbVar, rkaVar, 1);
        sb9.l(g2, pgbVar, rkaVar, 2);
        sb9.l(g3, pgbVar, rkaVar, 4);
        sb9.l(g4, pgbVar, rkaVar, 8);
        if (w) {
            sb9.l(c8Var, pgbVar, rkaVar, 256);
            sb9.l(c8Var2, pgbVar, rkaVar, 512);
        }
        I.q0 = true;
        I.Q = false;
        I.s = (short) 0;
        I.c0();
    }
}
