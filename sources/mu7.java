// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mu7 implements x04 {
    public final jd8 a;
    public final nu7 b;
    public final String c;
    public final int d;
    public final String e;
    public rkc f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public mu7(String str, int i, String str2) {
        jd8 jd8Var = new jd8(4);
        this.a = jd8Var;
        jd8Var.a[0] = -1;
        this.b = new nu7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // x04
    public final void b(jd8 jd8Var) {
        this.f.getClass();
        while (jd8Var.a() > 0) {
            byte b = this.h;
            jd8 jd8Var2 = this.a;
            if (b == 0) {
                byte[] bArr = jd8Var.a;
                int i = jd8Var.b;
                int i2 = jd8Var.c;
                while (true) {
                    if (i >= i2) {
                        jd8Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        jd8Var.N(i + 1);
                        this.k = false;
                        jd8Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(jd8Var.a(), 4 - this.i);
                jd8Var.k(this.i, min, jd8Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    jd8Var2.N(0);
                    int m = jd8Var2.m();
                    nu7 nu7Var = this.b;
                    if (nu7Var.a(m)) {
                        this.m = nu7Var.c;
                        if (!this.j) {
                            this.l = (nu7Var.g * 1000000) / nu7Var.d;
                            dw4 dw4Var = new dw4();
                            dw4Var.a = this.g;
                            dw4Var.r = ns7.n(this.e);
                            dw4Var.s = ns7.n(nu7Var.b);
                            dw4Var.t = TLObject.FLAG_12;
                            dw4Var.M = nu7Var.e;
                            dw4Var.O = nu7Var.d;
                            dw4Var.d = this.c;
                            dw4Var.f = this.d;
                            this.f.g(new ew4(dw4Var));
                            this.j = true;
                        }
                        jd8Var2.N(0);
                        this.f.e(4, jd8Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    wzb.a();
                    return;
                }
                int min2 = Math.min(jd8Var.a(), this.m - this.i);
                this.f.e(min2, jd8Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    nif.q(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // x04
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // x04
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // x04
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.g = mpcVar.e;
        mpcVar.b();
        this.f = re4Var.I1(mpcVar.d, 1);
    }

    @Override // x04
    public final void e() {
    }

    @Override // x04
    public final void f() {
    }
}
