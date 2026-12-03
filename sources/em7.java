// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class em7 implements dx3 {
    public final d38 a;
    public final fm7 b;
    public final String c;
    public final int d;
    public final String e;
    public v7c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public em7(String str, int i, String str2) {
        d38 d38Var = new d38(4);
        this.a = d38Var;
        d38Var.a[0] = -1;
        this.b = new fm7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // dx3
    public final void b(d38 d38Var) {
        this.f.getClass();
        while (d38Var.a() > 0) {
            byte b = this.h;
            d38 d38Var2 = this.a;
            if (b == 0) {
                byte[] bArr = d38Var.a;
                int i = d38Var.b;
                int i2 = d38Var.c;
                while (true) {
                    if (i >= i2) {
                        d38Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        d38Var.N(i + 1);
                        this.k = false;
                        d38Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(d38Var.a(), 4 - this.i);
                d38Var.k(this.i, min, d38Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    d38Var2.N(0);
                    int m = d38Var2.m();
                    fm7 fm7Var = this.b;
                    if (fm7Var.a(m)) {
                        this.m = fm7Var.c;
                        if (!this.j) {
                            this.l = (fm7Var.g * 1000000) / fm7Var.d;
                            cr4 cr4Var = new cr4();
                            cr4Var.a = this.g;
                            cr4Var.r = jk7.n(this.e);
                            cr4Var.s = jk7.n(fm7Var.b);
                            cr4Var.t = TLObject.FLAG_12;
                            cr4Var.M = fm7Var.e;
                            cr4Var.O = fm7Var.d;
                            cr4Var.d = this.c;
                            cr4Var.f = this.d;
                            this.f.g(new dr4(cr4Var));
                            this.j = true;
                        }
                        d38Var2.N(0);
                        this.f.e(4, d38Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    knb.c();
                    return;
                }
                int min2 = Math.min(d38Var.a(), this.m - this.i);
                this.f.e(min2, d38Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    w2f.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // dx3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // dx3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // dx3
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.g = jccVar.e;
        jccVar.b();
        this.f = ha4Var.e0(jccVar.d, 1);
    }

    @Override // dx3
    public final void e() {
    }

    @Override // dx3
    public final void f() {
    }
}
