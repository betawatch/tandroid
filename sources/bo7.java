// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bo7 implements nx3 {
    public final z58 a;
    public final co7 b;
    public final String c;
    public final int d;
    public final String e;
    public jac f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public bo7(String str, int i, String str2) {
        z58 z58Var = new z58(4);
        this.a = z58Var;
        z58Var.a[0] = -1;
        this.b = new co7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // nx3
    public final void b(z58 z58Var) {
        this.f.getClass();
        while (z58Var.a() > 0) {
            byte b = this.h;
            z58 z58Var2 = this.a;
            if (b == 0) {
                byte[] bArr = z58Var.a;
                int i = z58Var.b;
                int i2 = z58Var.c;
                while (true) {
                    if (i >= i2) {
                        z58Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        z58Var.N(i + 1);
                        this.k = false;
                        z58Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(z58Var.a(), 4 - this.i);
                z58Var.k(this.i, min, z58Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    z58Var2.N(0);
                    int m = z58Var2.m();
                    co7 co7Var = this.b;
                    if (co7Var.a(m)) {
                        this.m = co7Var.c;
                        if (!this.j) {
                            this.l = (co7Var.g * 1000000) / co7Var.d;
                            tr4 tr4Var = new tr4();
                            tr4Var.a = this.g;
                            tr4Var.r = gm7.n(this.e);
                            tr4Var.s = gm7.n(co7Var.b);
                            tr4Var.t = TLObject.FLAG_12;
                            tr4Var.M = co7Var.e;
                            tr4Var.O = co7Var.d;
                            tr4Var.d = this.c;
                            tr4Var.f = this.d;
                            this.f.g(new ur4(tr4Var));
                            this.j = true;
                        }
                        z58Var2.N(0);
                        this.f.e(4, z58Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    bqb.b();
                    return;
                }
                int min2 = Math.min(z58Var.a(), this.m - this.i);
                this.f.e(min2, z58Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    p5f.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // nx3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // nx3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // nx3
    public final void h(oa4 oa4Var, yec yecVar) {
        yecVar.a();
        yecVar.b();
        this.g = yecVar.e;
        yecVar.b();
        this.f = oa4Var.m0(yecVar.d, 1);
    }

    @Override // nx3
    public final void e() {
    }

    @Override // nx3
    public final void f() {
    }
}
