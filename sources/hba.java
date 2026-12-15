// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hba extends d6 {
    public final /* synthetic */ t7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ iba c;

    public hba(iba ibaVar, t7 t7Var, long j) {
        this.c = ibaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override // d6
    public final void b(int i) {
        c8 c8Var;
        c8 c8Var2;
        iba ibaVar = this.c;
        x6b x6bVar = ibaVar.P1;
        if (i != 1) {
            if (i == -1) {
                ibaVar.dismiss();
                return;
            }
            return;
        }
        v06 v06Var = ibaVar.U1;
        if (v06Var != null) {
            v06Var.v();
        }
        v06 I = v06.I(ibaVar.c, ibaVar.H0, this.a);
        ibaVar.U1 = I;
        long e = ilc.h(ibaVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : bf2.w(5, oj7.s1(ibaVar.a).M0(Long.valueOf(-j)));
        c8 c8Var3 = new c8(0, I.d, I.e, false, false);
        I.c(c8Var3);
        I.k();
        c8 g = I.g();
        g.setText(ki6.M0(2131750144, null));
        c8 g2 = I.g();
        g2.setText(ki6.M0(2131750148, null));
        c8 g3 = I.g();
        g3.setText(ki6.M0(2131750143, null));
        c8 g4 = I.g();
        g4.setText(ki6.M0(2131750145, null));
        if (w) {
            I.k();
            c8 g5 = I.g();
            g5.setText(ki6.M0(2131750150, null));
            c8 g6 = I.g();
            g6.setText(ki6.M0(2131750149, null));
            c8Var2 = g6;
            c8Var = g5;
        } else {
            c8Var = null;
            c8Var2 = null;
        }
        gba gbaVar = new gba(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
        gbaVar.run();
        c8Var3.setOnClickListener(new ny8(this, gbaVar, (byte) 11));
        m39.l(g, x6bVar, gbaVar, 1);
        m39.l(g2, x6bVar, gbaVar, 2);
        m39.l(g3, x6bVar, gbaVar, 4);
        m39.l(g4, x6bVar, gbaVar, 8);
        if (w) {
            m39.l(c8Var, x6bVar, gbaVar, 256);
            m39.l(c8Var2, x6bVar, gbaVar, 512);
        }
        I.q0 = true;
        I.Q = false;
        I.s = (short) 0;
        I.c0();
    }
}
