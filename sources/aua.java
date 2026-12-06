// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aua implements ia4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public ka4 f;
    public p9c g;

    public aua(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // ia4
    public final int b(ja4 ja4Var, z21 z21Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            fpb.b();
            return 0;
        }
        p9c p9cVar = this.g;
        p9cVar.getClass();
        int f = p9cVar.f(ja4Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        int i = this.b;
        int i2 = this.a;
        u4f.p((i2 == -1 || i == -1) ? false : true);
        r48 r48Var = new r48(i);
        ((hd3) ja4Var).d(r48Var.a, 0, i, false);
        return r48Var.H() == i2;
    }

    @Override // ia4
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.f = ka4Var;
        p9c a0 = ka4Var.a0(1024, 4);
        this.g = a0;
        nr4 nr4Var = new nr4();
        String str = this.c;
        nr4Var.r = al7.n(str);
        nr4Var.s = al7.n(str);
        pvb.v(nr4Var, a0);
        this.f.B();
        this.f.l0(new cua());
        this.e = (byte) 1;
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
