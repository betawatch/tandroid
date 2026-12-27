// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uv7 implements z14 {
    public final te8 a;
    public final vv7 b;
    public final String c;
    public final int d;
    public final String e;
    public z5e f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public uv7(String str, int i, String str2) {
        te8 te8Var = new te8(4);
        this.a = te8Var;
        te8Var.a[0] = -1;
        this.b = new vv7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // z14
    public final void a(te8 te8Var) {
        this.f.getClass();
        while (te8Var.a() > 0) {
            byte b = this.h;
            te8 te8Var2 = this.a;
            if (b == 0) {
                byte[] bArr = te8Var.a;
                int i = te8Var.b;
                int i2 = te8Var.c;
                while (true) {
                    if (i >= i2) {
                        te8Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        te8Var.N(i + 1);
                        this.k = false;
                        te8Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(te8Var.a(), 4 - this.i);
                te8Var.k(this.i, min, te8Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    te8Var2.N(0);
                    int m = te8Var2.m();
                    vv7 vv7Var = this.b;
                    if (vv7Var.a(m)) {
                        this.m = vv7Var.c;
                        if (!this.j) {
                            this.l = (vv7Var.g * 1000000) / vv7Var.d;
                            bx4 bx4Var = new bx4();
                            bx4Var.a = this.g;
                            bx4Var.r = vt7.n(this.e);
                            bx4Var.s = vt7.n(vv7Var.b);
                            bx4Var.t = TLObject.FLAG_12;
                            bx4Var.M = vv7Var.e;
                            bx4Var.O = vv7Var.d;
                            bx4Var.d = this.c;
                            bx4Var.f = this.d;
                            this.f.g(new cx4(bx4Var));
                            this.j = true;
                        }
                        te8Var2.N(0);
                        this.f.e(4, te8Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    dld.a();
                    return;
                }
                int min2 = Math.min(te8Var.a(), this.m - this.i);
                this.f.e(min2, te8Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    i4h.q(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // z14
    public final void c() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // z14
    public final void f(int i, long j) {
        this.n = j;
    }

    @Override // z14
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.g = vaeVar.e;
        vaeVar.b();
        this.f = of4Var.E0(vaeVar.d, 1);
    }

    @Override // z14
    public final void d() {
    }

    @Override // z14
    public final void e() {
    }
}
