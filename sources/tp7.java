// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tp7 implements dy3 {
    public final m88 a;
    public final up7 b;
    public final String c;
    public final int d;
    public final String e;
    public wec f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public tp7(String str, int i, String str2) {
        m88 m88Var = new m88(4);
        this.a = m88Var;
        m88Var.a[0] = -1;
        this.b = new up7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // dy3
    public final void b(m88 m88Var) {
        this.f.getClass();
        while (m88Var.a() > 0) {
            byte b = this.h;
            m88 m88Var2 = this.a;
            if (b == 0) {
                byte[] bArr = m88Var.a;
                int i = m88Var.b;
                int i2 = m88Var.c;
                while (true) {
                    if (i >= i2) {
                        m88Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        m88Var.N(i + 1);
                        this.k = false;
                        m88Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(m88Var.a(), 4 - this.i);
                m88Var.k(this.i, min, m88Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    m88Var2.N(0);
                    int m = m88Var2.m();
                    up7 up7Var = this.b;
                    if (up7Var.a(m)) {
                        this.m = up7Var.c;
                        if (!this.j) {
                            this.l = (up7Var.g * 1000000) / up7Var.d;
                            hs4 hs4Var = new hs4();
                            hs4Var.a = this.g;
                            hs4Var.r = yn7.n(this.e);
                            hs4Var.s = yn7.n(up7Var.b);
                            hs4Var.t = TLObject.FLAG_12;
                            hs4Var.M = up7Var.e;
                            hs4Var.O = up7Var.d;
                            hs4Var.d = this.c;
                            hs4Var.f = this.d;
                            this.f.g(new is4(hs4Var));
                            this.j = true;
                        }
                        m88Var2.N(0);
                        this.f.e(4, m88Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    cub.a();
                    return;
                }
                int min2 = Math.min(m88Var.a(), this.m - this.i);
                this.f.e(min2, m88Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    vaf.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // dy3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // dy3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // dy3
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.g = ljcVar.e;
        ljcVar.b();
        this.f = bb4Var.r0(ljcVar.d, 1);
    }

    @Override // dy3
    public final void e() {
    }

    @Override // dy3
    public final void f() {
    }
}
