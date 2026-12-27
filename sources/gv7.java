// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gv7 implements y14 {
    public final td8 a;
    public final hv7 b;
    public final String c;
    public final int d;
    public final String e;
    public m4e f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public gv7(String str, int i, String str2) {
        td8 td8Var = new td8(4);
        this.a = td8Var;
        td8Var.a[0] = -1;
        this.b = new hv7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // y14
    public final void a(td8 td8Var) {
        this.f.getClass();
        while (td8Var.a() > 0) {
            byte b = this.h;
            td8 td8Var2 = this.a;
            if (b == 0) {
                byte[] bArr = td8Var.a;
                int i = td8Var.b;
                int i2 = td8Var.c;
                while (true) {
                    if (i >= i2) {
                        td8Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        td8Var.N(i + 1);
                        this.k = false;
                        td8Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(td8Var.a(), 4 - this.i);
                td8Var.k(this.i, min, td8Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    td8Var2.N(0);
                    int m = td8Var2.m();
                    hv7 hv7Var = this.b;
                    if (hv7Var.a(m)) {
                        this.m = hv7Var.c;
                        if (!this.j) {
                            this.l = (hv7Var.g * 1000000) / hv7Var.d;
                            ax4 ax4Var = new ax4();
                            ax4Var.a = this.g;
                            ax4Var.r = ht7.n(this.e);
                            ax4Var.s = ht7.n(hv7Var.b);
                            ax4Var.t = TLObject.FLAG_12;
                            ax4Var.M = hv7Var.e;
                            ax4Var.O = hv7Var.d;
                            ax4Var.d = this.c;
                            ax4Var.f = this.d;
                            this.f.g(new bx4(ax4Var));
                            this.j = true;
                        }
                        td8Var2.N(0);
                        this.f.e(4, td8Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    ujd.a();
                    return;
                }
                int min2 = Math.min(td8Var.a(), this.m - this.i);
                this.f.e(min2, td8Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    v2h.q(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // y14
    public final void c() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // y14
    public final void f(int i, long j) {
        this.n = j;
    }

    @Override // y14
    public final void g(nf4 nf4Var, j9e j9eVar) {
        j9eVar.a();
        j9eVar.b();
        this.g = j9eVar.e;
        j9eVar.b();
        this.f = nf4Var.D0(j9eVar.d, 1);
    }

    @Override // y14
    public final void d() {
    }

    @Override // y14
    public final void e() {
    }
}
