// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class spa implements w94 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public y94 f;
    public m8f g;

    public spa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // w94
    public final int b(x94 x94Var, d31 d31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            une.a();
            return 0;
        }
        m8f m8fVar = this.g;
        m8fVar.getClass();
        int f = m8fVar.f(x94Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        int i = this.b;
        int i2 = this.a;
        a7i.q((i2 == -1 || i == -1) ? false : true);
        h48 h48Var = new h48(i);
        ((ec3) x94Var).f(h48Var.a, 0, i, false);
        return h48Var.H() == i2;
    }

    @Override // w94
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.f = y94Var;
        m8f D1 = y94Var.D1(1024, 4);
        this.g = D1;
        pq4 pq4Var = new pq4();
        String str = this.c;
        pq4Var.r = rj7.n(str);
        pq4Var.s = rj7.n(str);
        loa.t(pq4Var, D1);
        this.f.O0();
        this.f.S1(new upa());
        this.e = (byte) 1;
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
