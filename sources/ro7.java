// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ro7 implements cy3 {
    public final v68 a;
    public final so7 b;
    public final String c;
    public final int d;
    public final String e;
    public hcc f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public ro7(String str, int i, String str2) {
        v68 v68Var = new v68(4);
        this.a = v68Var;
        v68Var.a[0] = -1;
        this.b = new so7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // cy3
    public final void b(v68 v68Var) {
        this.f.getClass();
        while (v68Var.a() > 0) {
            byte b = this.h;
            v68 v68Var2 = this.a;
            if (b == 0) {
                byte[] bArr = v68Var.a;
                int i = v68Var.b;
                int i2 = v68Var.c;
                while (true) {
                    if (i >= i2) {
                        v68Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        v68Var.N(i + 1);
                        this.k = false;
                        v68Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(v68Var.a(), 4 - this.i);
                v68Var.k(this.i, min, v68Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    v68Var2.N(0);
                    int m = v68Var2.m();
                    so7 so7Var = this.b;
                    if (so7Var.a(m)) {
                        this.m = so7Var.c;
                        if (!this.j) {
                            this.l = (so7Var.g * 1000000) / so7Var.d;
                            hs4 hs4Var = new hs4();
                            hs4Var.a = this.g;
                            hs4Var.r = wm7.n(this.e);
                            hs4Var.s = wm7.n(so7Var.b);
                            hs4Var.t = TLObject.FLAG_12;
                            hs4Var.M = so7Var.e;
                            hs4Var.O = so7Var.d;
                            hs4Var.d = this.c;
                            hs4Var.f = this.d;
                            this.f.g(new is4(hs4Var));
                            this.j = true;
                        }
                        v68Var2.N(0);
                        this.f.e(4, v68Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    vrb.a();
                    return;
                }
                int min2 = Math.min(v68Var.a(), this.m - this.i);
                this.f.e(min2, v68Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    o7f.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // cy3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // cy3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // cy3
    public final void h(eb4 eb4Var, xgc xgcVar) {
        xgcVar.a();
        xgcVar.b();
        this.g = xgcVar.e;
        xgcVar.b();
        this.f = eb4Var.m0(xgcVar.d, 1);
    }

    @Override // cy3
    public final void e() {
    }

    @Override // cy3
    public final void f() {
    }
}
