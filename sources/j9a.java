// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j9a extends d6 {
    public final /* synthetic */ t7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ k9a c;

    public j9a(k9a k9aVar, t7 t7Var, long j) {
        this.c = k9aVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override // d6
    public final void b(int i) {
        c8 c8Var;
        c8 c8Var2;
        k9a k9aVar = this.c;
        o4b o4bVar = k9aVar.P1;
        if (i != 1) {
            if (i == -1) {
                k9aVar.dismiss();
                return;
            }
            return;
        }
        sy5 sy5Var = k9aVar.U1;
        if (sy5Var != null) {
            sy5Var.v();
        }
        sy5 I = sy5.I(k9aVar.c, k9aVar.H0, this.a);
        k9aVar.U1 = I;
        long e = uic.h(k9aVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : se2.w(5, qh7.s1(k9aVar.a).M0(Long.valueOf(-j)));
        c8 c8Var3 = new c8(0, I.d, I.e, false, false);
        I.c(c8Var3);
        I.k();
        c8 g = I.g();
        g.setText(fg6.M0(2131750147, null));
        c8 g2 = I.g();
        g2.setText(fg6.M0(2131750151, null));
        c8 g3 = I.g();
        g3.setText(fg6.M0(2131750146, null));
        c8 g4 = I.g();
        g4.setText(fg6.M0(2131750148, null));
        if (w) {
            I.k();
            c8 g5 = I.g();
            g5.setText(fg6.M0(2131750153, null));
            c8 g6 = I.g();
            g6.setText(fg6.M0(2131750152, null));
            c8Var2 = g6;
            c8Var = g5;
        } else {
            c8Var = null;
            c8Var2 = null;
        }
        i9a i9aVar = new i9a(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
        i9aVar.run();
        c8Var3.setOnClickListener(new x39(this, i9aVar, (byte) 10));
        f19.l(g, o4bVar, i9aVar, 1);
        f19.l(g2, o4bVar, i9aVar, 2);
        f19.l(g3, o4bVar, i9aVar, 4);
        f19.l(g4, o4bVar, i9aVar, 8);
        if (w) {
            f19.l(c8Var, o4bVar, i9aVar, 256);
            f19.l(c8Var2, o4bVar, i9aVar, 512);
        }
        I.q0 = true;
        I.Q = false;
        I.s = (short) 0;
        I.c0();
    }
}
