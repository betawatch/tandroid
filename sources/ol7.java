// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ol7 implements kw3 {
    public final m28 a;
    public final pl7 b;
    public final String c;
    public final int d;
    public final String e;
    public a7c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public ol7(String str, int i, String str2) {
        m28 m28Var = new m28(4);
        this.a = m28Var;
        m28Var.a[0] = -1;
        this.b = new pl7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // kw3
    public final void b(m28 m28Var) {
        this.f.getClass();
        while (m28Var.a() > 0) {
            byte b = this.h;
            m28 m28Var2 = this.a;
            if (b == 0) {
                byte[] bArr = m28Var.a;
                int i = m28Var.b;
                int i2 = m28Var.c;
                while (true) {
                    if (i >= i2) {
                        m28Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        m28Var.N(i + 1);
                        this.k = false;
                        m28Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(m28Var.a(), 4 - this.i);
                m28Var.k(this.i, min, m28Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    m28Var2.N(0);
                    int m = m28Var2.m();
                    pl7 pl7Var = this.b;
                    if (pl7Var.a(m)) {
                        this.m = pl7Var.c;
                        if (!this.j) {
                            this.l = (pl7Var.g * 1000000) / pl7Var.d;
                            jq4 jq4Var = new jq4();
                            jq4Var.a = this.g;
                            jq4Var.r = pj7.n(this.e);
                            jq4Var.s = pj7.n(pl7Var.b);
                            jq4Var.t = TLObject.FLAG_12;
                            jq4Var.M = pl7Var.e;
                            jq4Var.O = pl7Var.d;
                            jq4Var.d = this.c;
                            jq4Var.f = this.d;
                            this.f.g(new kq4(jq4Var));
                            this.j = true;
                        }
                        m28Var2.N(0);
                        this.f.e(4, m28Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    qmb.c();
                    return;
                }
                int min2 = Math.min(m28Var.a(), this.m - this.i);
                this.f.e(min2, m28Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    x1f.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // kw3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // kw3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // kw3
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.g = nbcVar.e;
        nbcVar.b();
        this.f = n94Var.c0(nbcVar.d, 1);
    }

    @Override // kw3
    public final void e() {
    }

    @Override // kw3
    public final void f() {
    }
}
