// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qo7 implements yy3 {
    public final z68 a;
    public final ro7 b;
    public final String c;
    public final int d;
    public final String e;
    public axe f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public qo7(String str, int i, String str2) {
        z68 z68Var = new z68(4);
        this.a = z68Var;
        z68Var.a[0] = -1;
        this.b = new ro7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // yy3
    public final void e(z68 z68Var) {
        this.f.getClass();
        while (z68Var.a() > 0) {
            byte b = this.h;
            z68 z68Var2 = this.a;
            if (b == 0) {
                byte[] bArr = z68Var.a;
                int i = z68Var.b;
                int i2 = z68Var.c;
                while (true) {
                    if (i >= i2) {
                        z68Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        z68Var.N(i + 1);
                        this.k = false;
                        z68Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(z68Var.a(), 4 - this.i);
                z68Var.k(this.i, min, z68Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    z68Var2.N(0);
                    int m = z68Var2.m();
                    ro7 ro7Var = this.b;
                    if (ro7Var.a(m)) {
                        this.m = ro7Var.c;
                        if (!this.j) {
                            this.l = (ro7Var.g * 1000000) / ro7Var.d;
                            ct4 ct4Var = new ct4();
                            ct4Var.a = this.g;
                            ct4Var.r = sm7.n(this.e);
                            ct4Var.s = sm7.n(ro7Var.b);
                            ct4Var.t = TLObject.FLAG_12;
                            ct4Var.M = ro7Var.e;
                            ct4Var.O = ro7Var.d;
                            ct4Var.d = this.c;
                            ct4Var.f = this.d;
                            this.f.g(new dt4(ct4Var));
                            this.j = true;
                        }
                        z68Var2.N(0);
                        this.f.e(4, z68Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    vce.a();
                    return;
                }
                int min2 = Math.min(z68Var.a(), this.m - this.i);
                this.f.e(min2, z68Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    evh.q(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // yy3
    public final void g() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // yy3
    public final void j(int i, long j) {
        this.n = j;
    }

    @Override // yy3
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.g = o1fVar.e;
        o1fVar.b();
        this.f = yb4Var.X0(o1fVar.d, 1);
    }

    @Override // yy3
    public final void h() {
    }

    @Override // yy3
    public final void i() {
    }
}
