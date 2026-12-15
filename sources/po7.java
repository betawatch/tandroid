// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class po7 implements cy3 {
    public final t68 a;
    public final qo7 b;
    public final String c;
    public final int d;
    public final String e;
    public fcc f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public po7(String str, int i, String str2) {
        t68 t68Var = new t68(4);
        this.a = t68Var;
        t68Var.a[0] = -1;
        this.b = new qo7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // cy3
    public final void b(t68 t68Var) {
        this.f.getClass();
        while (t68Var.a() > 0) {
            byte b = this.h;
            t68 t68Var2 = this.a;
            if (b == 0) {
                byte[] bArr = t68Var.a;
                int i = t68Var.b;
                int i2 = t68Var.c;
                while (true) {
                    if (i >= i2) {
                        t68Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        t68Var.N(i + 1);
                        this.k = false;
                        t68Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(t68Var.a(), 4 - this.i);
                t68Var.k(this.i, min, t68Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    t68Var2.N(0);
                    int m = t68Var2.m();
                    qo7 qo7Var = this.b;
                    if (qo7Var.a(m)) {
                        this.m = qo7Var.c;
                        if (!this.j) {
                            this.l = (qo7Var.g * 1000000) / qo7Var.d;
                            hs4 hs4Var = new hs4();
                            hs4Var.a = this.g;
                            hs4Var.r = um7.n(this.e);
                            hs4Var.s = um7.n(qo7Var.b);
                            hs4Var.t = TLObject.FLAG_12;
                            hs4Var.M = qo7Var.e;
                            hs4Var.O = qo7Var.d;
                            hs4Var.d = this.c;
                            hs4Var.f = this.d;
                            this.f.g(new is4(hs4Var));
                            this.j = true;
                        }
                        t68Var2.N(0);
                        this.f.e(4, t68Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    trb.a();
                    return;
                }
                int min2 = Math.min(t68Var.a(), this.m - this.i);
                this.f.e(min2, t68Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    m7f.p(this.n != -9223372036854775807L);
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
    public final void h(eb4 eb4Var, vgc vgcVar) {
        vgcVar.a();
        vgcVar.b();
        this.g = vgcVar.e;
        vgcVar.b();
        this.f = eb4Var.m0(vgcVar.d, 1);
    }

    @Override // cy3
    public final void e() {
    }

    @Override // cy3
    public final void f() {
    }
}
