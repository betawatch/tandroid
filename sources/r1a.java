// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r1a extends e6 {
    public final /* synthetic */ t7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ s1a c;

    public r1a(s1a s1aVar, t7 t7Var, long j) {
        this.c = s1aVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override // e6
    public final void b(int i) {
        c8 c8Var;
        c8 c8Var2;
        s1a s1aVar = this.c;
        eva evaVar = s1aVar.S1;
        if (i != 1) {
            if (i == -1) {
                s1aVar.dismiss();
                return;
            }
            return;
        }
        uv5 uv5Var = s1aVar.X1;
        if (uv5Var != null) {
            uv5Var.v();
        }
        uv5 I = uv5.I(s1aVar.c, s1aVar.K0, this.a);
        s1aVar.X1 = I;
        long e = yhf.h(s1aVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : lc2.w(5, rd7.w1(s1aVar.a).O0(Long.valueOf(-j)));
        c8 c8Var3 = new c8(0, I.d, I.e, false, false);
        I.c(c8Var3);
        I.k();
        c8 g = I.g();
        g.setText(md6.M0(2131750073, null));
        c8 g2 = I.g();
        g2.setText(md6.M0(2131750077, null));
        c8 g3 = I.g();
        g3.setText(md6.M0(2131750072, null));
        c8 g4 = I.g();
        g4.setText(md6.M0(2131750074, null));
        if (w) {
            I.k();
            c8 g5 = I.g();
            g5.setText(md6.M0(2131750079, null));
            c8 g6 = I.g();
            g6.setText(md6.M0(2131750078, null));
            c8Var2 = g6;
            c8Var = g5;
        } else {
            c8Var = null;
            c8Var2 = null;
        }
        q1a q1aVar = new q1a(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
        q1aVar.run();
        c8Var3.setOnClickListener(new pr8(this, q1aVar, (byte) 10));
        xv8.l(g, evaVar, q1aVar, 1);
        xv8.l(g2, evaVar, q1aVar, 2);
        xv8.l(g3, evaVar, q1aVar, 4);
        xv8.l(g4, evaVar, q1aVar, 8);
        if (w) {
            xv8.l(c8Var, evaVar, q1aVar, 256);
            xv8.l(c8Var2, evaVar, q1aVar, 512);
        }
        I.q0 = true;
        I.Q = false;
        I.s = (short) 0;
        I.c0();
    }
}
