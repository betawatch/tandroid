// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dm7 implements dx3 {
    public final c38 a;
    public final em7 b;
    public final String c;
    public final int d;
    public final String e;
    public u7c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public dm7(String str, int i, String str2) {
        c38 c38Var = new c38(4);
        this.a = c38Var;
        c38Var.a[0] = -1;
        this.b = new em7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // dx3
    public final void b(c38 c38Var) {
        this.f.getClass();
        while (c38Var.a() > 0) {
            byte b = this.h;
            c38 c38Var2 = this.a;
            if (b == 0) {
                byte[] bArr = c38Var.a;
                int i = c38Var.b;
                int i2 = c38Var.c;
                while (true) {
                    if (i >= i2) {
                        c38Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        c38Var.N(i + 1);
                        this.k = false;
                        c38Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(c38Var.a(), 4 - this.i);
                c38Var.k(this.i, min, c38Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    c38Var2.N(0);
                    int m = c38Var2.m();
                    em7 em7Var = this.b;
                    if (em7Var.a(m)) {
                        this.m = em7Var.c;
                        if (!this.j) {
                            this.l = (em7Var.g * 1000000) / em7Var.d;
                            br4 br4Var = new br4();
                            br4Var.a = this.g;
                            br4Var.r = ik7.n(this.e);
                            br4Var.s = ik7.n(em7Var.b);
                            br4Var.t = TLObject.FLAG_12;
                            br4Var.M = em7Var.e;
                            br4Var.O = em7Var.d;
                            br4Var.d = this.c;
                            br4Var.f = this.d;
                            this.f.g(new cr4(br4Var));
                            this.j = true;
                        }
                        c38Var2.N(0);
                        this.f.e(4, c38Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    jnb.c();
                    return;
                }
                int min2 = Math.min(c38Var.a(), this.m - this.i);
                this.f.e(min2, c38Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    v2f.p(this.n != -9223372036854775807L);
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
    public final void h(ga4 ga4Var, icc iccVar) {
        iccVar.a();
        iccVar.b();
        this.g = iccVar.e;
        iccVar.b();
        this.f = ga4Var.e0(iccVar.d, 1);
    }

    @Override // dx3
    public final void e() {
    }

    @Override // dx3
    public final void f() {
    }
}
