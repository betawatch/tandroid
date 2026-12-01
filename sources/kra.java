// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kra implements l94 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public n94 f;
    public a7c g;

    public kra(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // l94
    public final int b(m94 m94Var, h21 h21Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            qmb.c();
            return 0;
        }
        a7c a7cVar = this.g;
        a7cVar.getClass();
        int f = a7cVar.f(m94Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        int i = this.b;
        int i2 = this.a;
        x1f.p((i2 == -1 || i == -1) ? false : true);
        m28 m28Var = new m28(i);
        ((ic3) m94Var).d(m28Var.a, 0, i, false);
        return m28Var.H() == i2;
    }

    @Override // l94
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        this.f = n94Var;
        a7c c0 = n94Var.c0(1024, 4);
        this.g = c0;
        jq4 jq4Var = new jq4();
        String str = this.c;
        jq4Var.r = pj7.n(str);
        jq4Var.s = pj7.n(str);
        nsb.w(jq4Var, c0);
        this.f.B();
        this.f.f0(new mra());
        this.e = (byte) 1;
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }
}
