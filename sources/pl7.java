// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pl7 implements hx3 {
    public final h48 a;
    public final ql7 b;
    public final String c;
    public final int d;
    public final String e;
    public m8f f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public pl7(String str, int i, String str2) {
        h48 h48Var = new h48(4);
        this.a = h48Var;
        h48Var.a[0] = -1;
        this.b = new ql7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // hx3
    public final void c(h48 h48Var) {
        this.f.getClass();
        while (h48Var.a() > 0) {
            byte b = this.h;
            h48 h48Var2 = this.a;
            if (b == 0) {
                byte[] bArr = h48Var.a;
                int i = h48Var.b;
                int i2 = h48Var.c;
                while (true) {
                    if (i >= i2) {
                        h48Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        h48Var.N(i + 1);
                        this.k = false;
                        h48Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(h48Var.a(), 4 - this.i);
                h48Var.k(this.i, min, h48Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    h48Var2.N(0);
                    int m = h48Var2.m();
                    ql7 ql7Var = this.b;
                    if (ql7Var.a(m)) {
                        this.m = ql7Var.c;
                        if (!this.j) {
                            this.l = (ql7Var.g * 1000000) / ql7Var.d;
                            pq4 pq4Var = new pq4();
                            pq4Var.a = this.g;
                            pq4Var.r = rj7.n(this.e);
                            pq4Var.s = rj7.n(ql7Var.b);
                            pq4Var.t = TLObject.FLAG_12;
                            pq4Var.M = ql7Var.e;
                            pq4Var.O = ql7Var.d;
                            pq4Var.d = this.c;
                            pq4Var.f = this.d;
                            this.f.g(new qq4(pq4Var));
                            this.j = true;
                        }
                        h48Var2.N(0);
                        this.f.e(4, h48Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    une.a();
                    return;
                }
                int min2 = Math.min(h48Var.a(), this.m - this.i);
                this.f.e(min2, h48Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    a7i.q(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // hx3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // hx3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // hx3
    public final void h(y94 y94Var, mdf mdfVar) {
        mdfVar.a();
        mdfVar.b();
        this.g = mdfVar.e;
        mdfVar.b();
        this.f = y94Var.D1(mdfVar.d, 1);
    }

    @Override // hx3
    public final void e() {
    }

    @Override // hx3
    public final void f() {
    }
}
