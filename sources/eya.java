// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class eya implements za4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public bb4 f;
    public wec g;

    public eya(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // za4
    public final int b(ab4 ab4Var, b31 b31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            cub.a();
            return 0;
        }
        wec wecVar = this.g;
        wecVar.getClass();
        int f = wecVar.f(ab4Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        int i = this.b;
        int i2 = this.a;
        vaf.p((i2 == -1 || i == -1) ? false : true);
        m88 m88Var = new m88(i);
        ((sd3) ab4Var).d(m88Var.a, 0, i, false);
        return m88Var.H() == i2;
    }

    @Override // za4
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
        wec r0 = bb4Var.r0(1024, 4);
        this.g = r0;
        hs4 hs4Var = new hs4();
        String str = this.c;
        hs4Var.r = yn7.n(str);
        hs4Var.s = yn7.n(str);
        m0c.v(hs4Var, r0);
        this.f.j0();
        this.f.u0(new gya());
        this.e = (byte) 1;
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
