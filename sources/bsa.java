// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bsa implements fa4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public ha4 f;
    public v7c g;

    public bsa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // fa4
    public final int b(ga4 ga4Var, t21 t21Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            knb.c();
            return 0;
        }
        v7c v7cVar = this.g;
        v7cVar.getClass();
        int f = v7cVar.f(ga4Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        int i = this.b;
        int i2 = this.a;
        w2f.p((i2 == -1 || i == -1) ? false : true);
        d38 d38Var = new d38(i);
        ((bd3) ga4Var).d(d38Var.a, 0, i, false);
        return d38Var.H() == i2;
    }

    @Override // fa4
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // fa4
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.f = ha4Var;
        v7c e0 = ha4Var.e0(1024, 4);
        this.g = e0;
        cr4 cr4Var = new cr4();
        String str = this.c;
        cr4Var.r = jk7.n(str);
        cr4Var.s = jk7.n(str);
        utb.v(cr4Var, e0);
        this.f.B();
        this.f.m0(new dsa());
        this.e = (byte) 1;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
