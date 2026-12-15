// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lo7 implements zx3 {
    public final p68 a;
    public final mo7 b;
    public final String c;
    public final int d;
    public final String e;
    public wbc f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public lo7(String str, int i, String str2) {
        p68 p68Var = new p68(4);
        this.a = p68Var;
        p68Var.a[0] = -1;
        this.b = new mo7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // zx3
    public final void b(p68 p68Var) {
        this.f.getClass();
        while (p68Var.a() > 0) {
            byte b = this.h;
            p68 p68Var2 = this.a;
            if (b == 0) {
                byte[] bArr = p68Var.a;
                int i = p68Var.b;
                int i2 = p68Var.c;
                while (true) {
                    if (i >= i2) {
                        p68Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        p68Var.N(i + 1);
                        this.k = false;
                        p68Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(p68Var.a(), 4 - this.i);
                p68Var.k(this.i, min, p68Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    p68Var2.N(0);
                    int m = p68Var2.m();
                    mo7 mo7Var = this.b;
                    if (mo7Var.a(m)) {
                        this.m = mo7Var.c;
                        if (!this.j) {
                            this.l = (mo7Var.g * 1000000) / mo7Var.d;
                            es4 es4Var = new es4();
                            es4Var.a = this.g;
                            es4Var.r = qm7.n(this.e);
                            es4Var.s = qm7.n(mo7Var.b);
                            es4Var.t = TLObject.FLAG_12;
                            es4Var.M = mo7Var.e;
                            es4Var.O = mo7Var.d;
                            es4Var.d = this.c;
                            es4Var.f = this.d;
                            this.f.g(new fs4(es4Var));
                            this.j = true;
                        }
                        p68Var2.N(0);
                        this.f.e(4, p68Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    irb.a();
                    return;
                }
                int min2 = Math.min(p68Var.a(), this.m - this.i);
                this.f.e(min2, p68Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    a7f.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // zx3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // zx3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // zx3
    public final void h(bb4 bb4Var, mgc mgcVar) {
        mgcVar.a();
        mgcVar.b();
        this.g = mgcVar.e;
        mgcVar.b();
        this.f = bb4Var.m0(mgcVar.d, 1);
    }

    @Override // zx3
    public final void e() {
    }

    @Override // zx3
    public final void f() {
    }
}
