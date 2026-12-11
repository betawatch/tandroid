// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class on7 implements lx3 {
    public final o58 a;
    public final pn7 b;
    public final String c;
    public final int d;
    public final String e;
    public dac f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public on7(String str, int i, String str2) {
        o58 o58Var = new o58(4);
        this.a = o58Var;
        o58Var.a[0] = -1;
        this.b = new pn7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // lx3
    public final void b(o58 o58Var) {
        this.f.getClass();
        while (o58Var.a() > 0) {
            byte b = this.h;
            o58 o58Var2 = this.a;
            if (b == 0) {
                byte[] bArr = o58Var.a;
                int i = o58Var.b;
                int i2 = o58Var.c;
                while (true) {
                    if (i >= i2) {
                        o58Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        o58Var.N(i + 1);
                        this.k = false;
                        o58Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(o58Var.a(), 4 - this.i);
                o58Var.k(this.i, min, o58Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    o58Var2.N(0);
                    int m = o58Var2.m();
                    pn7 pn7Var = this.b;
                    if (pn7Var.a(m)) {
                        this.m = pn7Var.c;
                        if (!this.j) {
                            this.l = (pn7Var.g * 1000000) / pn7Var.d;
                            rr4 rr4Var = new rr4();
                            rr4Var.a = this.g;
                            rr4Var.r = tl7.n(this.e);
                            rr4Var.s = tl7.n(pn7Var.b);
                            rr4Var.t = TLObject.FLAG_12;
                            rr4Var.M = pn7Var.e;
                            rr4Var.O = pn7Var.d;
                            rr4Var.d = this.c;
                            rr4Var.f = this.d;
                            this.f.g(new sr4(rr4Var));
                            this.j = true;
                        }
                        o58Var2.N(0);
                        this.f.e(4, o58Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    xpb.b();
                    return;
                }
                int min2 = Math.min(o58Var.a(), this.m - this.i);
                this.f.e(min2, o58Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    g5f.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // lx3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // lx3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // lx3
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.g = tecVar.e;
        tecVar.b();
        this.f = na4Var.o0(tecVar.d, 1);
    }

    @Override // lx3
    public final void e() {
    }

    @Override // lx3
    public final void f() {
    }
}
