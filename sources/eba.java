// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class eba extends d6 {
    public final /* synthetic */ t7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ fba c;

    public eba(fba fbaVar, t7 t7Var, long j) {
        this.c = fbaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override // d6
    public final void b(int i) {
        c8 c8Var;
        c8 c8Var2;
        fba fbaVar = this.c;
        u6b u6bVar = fbaVar.P1;
        if (i != 1) {
            if (i == -1) {
                fbaVar.dismiss();
                return;
            }
            return;
        }
        s06 s06Var = fbaVar.U1;
        if (s06Var != null) {
            s06Var.v();
        }
        s06 I = s06.I(fbaVar.c, fbaVar.H0, this.a);
        fbaVar.U1 = I;
        long e = dlc.h(fbaVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : bf2.w(5, lj7.s1(fbaVar.a).M0(Long.valueOf(-j)));
        c8 c8Var3 = new c8(0, I.d, I.e, false, false);
        I.c(c8Var3);
        I.k();
        c8 g = I.g();
        g.setText(hi6.M0(2131750144, null));
        c8 g2 = I.g();
        g2.setText(hi6.M0(2131750148, null));
        c8 g3 = I.g();
        g3.setText(hi6.M0(2131750143, null));
        c8 g4 = I.g();
        g4.setText(hi6.M0(2131750145, null));
        if (w) {
            I.k();
            c8 g5 = I.g();
            g5.setText(hi6.M0(2131750150, null));
            c8 g6 = I.g();
            g6.setText(hi6.M0(2131750149, null));
            c8Var2 = g6;
            c8Var = g5;
        } else {
            c8Var = null;
            c8Var2 = null;
        }
        dba dbaVar = new dba(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
        dbaVar.run();
        c8Var3.setOnClickListener(new ky8(this, dbaVar, (byte) 11));
        j39.l(g, u6bVar, dbaVar, 1);
        j39.l(g2, u6bVar, dbaVar, 2);
        j39.l(g3, u6bVar, dbaVar, 4);
        j39.l(g4, u6bVar, dbaVar, 8);
        if (w) {
            j39.l(c8Var, u6bVar, dbaVar, 256);
            j39.l(c8Var2, u6bVar, dbaVar, 512);
        }
        I.q0 = true;
        I.Q = false;
        I.s = (short) 0;
        I.c0();
    }
}
