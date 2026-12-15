// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bba extends d6 {
    public final /* synthetic */ t7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ cba c;

    public bba(cba cbaVar, t7 t7Var, long j) {
        this.c = cbaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override // d6
    public final void b(int i) {
        c8 c8Var;
        c8 c8Var2;
        cba cbaVar = this.c;
        r6b r6bVar = cbaVar.P1;
        if (i != 1) {
            if (i == -1) {
                cbaVar.dismiss();
                return;
            }
            return;
        }
        q06 q06Var = cbaVar.U1;
        if (q06Var != null) {
            q06Var.v();
        }
        q06 I = q06.I(cbaVar.c, cbaVar.H0, this.a);
        cbaVar.U1 = I;
        long e = wkc.h(cbaVar.a).e();
        long j = this.b;
        boolean w = j == e ? true : j >= 0 ? false : bf2.w(5, ij7.s1(cbaVar.a).M0(Long.valueOf(-j)));
        c8 c8Var3 = new c8(0, I.d, I.e, false, false);
        I.c(c8Var3);
        I.k();
        c8 g = I.g();
        g.setText(fi6.M0(2131750144, null));
        c8 g2 = I.g();
        g2.setText(fi6.M0(2131750148, null));
        c8 g3 = I.g();
        g3.setText(fi6.M0(2131750143, null));
        c8 g4 = I.g();
        g4.setText(fi6.M0(2131750145, null));
        if (w) {
            I.k();
            c8 g5 = I.g();
            g5.setText(fi6.M0(2131750150, null));
            c8 g6 = I.g();
            g6.setText(fi6.M0(2131750149, null));
            c8Var2 = g6;
            c8Var = g5;
        } else {
            c8Var = null;
            c8Var2 = null;
        }
        aba abaVar = new aba(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
        abaVar.run();
        c8Var3.setOnClickListener(new gy8(this, abaVar, (byte) 11));
        g39.l(g, r6bVar, abaVar, 1);
        g39.l(g2, r6bVar, abaVar, 2);
        g39.l(g3, r6bVar, abaVar, 4);
        g39.l(g4, r6bVar, abaVar, 8);
        if (w) {
            g39.l(c8Var, r6bVar, abaVar, 256);
            g39.l(c8Var2, r6bVar, abaVar, 512);
        }
        I.q0 = true;
        I.Q = false;
        I.s = (short) 0;
        I.c0();
    }
}
