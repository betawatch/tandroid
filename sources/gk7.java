// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gk7 implements fw3 {
    public final n08 a;
    public final hk7 b;
    public final String c;
    public final int d;
    public final String e;
    public y4c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public gk7(String str, int i, String str2) {
        n08 n08Var = new n08(4);
        this.a = n08Var;
        n08Var.a[0] = -1;
        this.b = new hk7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // fw3
    public final void b(n08 n08Var) {
        this.f.getClass();
        while (n08Var.a() > 0) {
            byte b = this.h;
            n08 n08Var2 = this.a;
            if (b == 0) {
                byte[] bArr = n08Var.a;
                int i = n08Var.b;
                int i2 = n08Var.c;
                while (true) {
                    if (i >= i2) {
                        n08Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        n08Var.N(i + 1);
                        this.k = false;
                        n08Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(n08Var.a(), 4 - this.i);
                n08Var.k(this.i, min, n08Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    n08Var2.N(0);
                    int m = n08Var2.m();
                    hk7 hk7Var = this.b;
                    if (hk7Var.a(m)) {
                        this.m = hk7Var.c;
                        if (!this.j) {
                            this.l = (hk7Var.g * 1000000) / hk7Var.d;
                            mp4 mp4Var = new mp4();
                            mp4Var.a = this.g;
                            mp4Var.r = hi7.n(this.e);
                            mp4Var.s = hi7.n(hk7Var.b);
                            mp4Var.t = TLObject.FLAG_12;
                            mp4Var.M = hk7Var.e;
                            mp4Var.O = hk7Var.d;
                            mp4Var.d = this.c;
                            mp4Var.f = this.d;
                            this.f.g(new np4(mp4Var));
                            this.j = true;
                        }
                        n08Var2.N(0);
                        this.f.e(4, n08Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    okb.c();
                    return;
                }
                int min2 = Math.min(n08Var.a(), this.m - this.i);
                this.f.e(min2, n08Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    kze.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // fw3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // fw3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // fw3
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.g = m9cVar.e;
        m9cVar.b();
        this.f = j94Var.e0(m9cVar.d, 1);
    }

    @Override // fw3
    public final void e() {
    }

    @Override // fw3
    public final void f() {
    }
}
