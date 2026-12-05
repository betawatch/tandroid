// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pm7 implements fx3 {
    public final l48 a;
    public final qm7 b;
    public final String c;
    public final int d;
    public final String e;
    public j9c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public pm7(String str, int i, String str2) {
        l48 l48Var = new l48(4);
        this.a = l48Var;
        l48Var.a[0] = -1;
        this.b = new qm7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // fx3
    public final void b(l48 l48Var) {
        this.f.getClass();
        while (l48Var.a() > 0) {
            byte b = this.h;
            l48 l48Var2 = this.a;
            if (b == 0) {
                byte[] bArr = l48Var.a;
                int i = l48Var.b;
                int i2 = l48Var.c;
                while (true) {
                    if (i >= i2) {
                        l48Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        l48Var.N(i + 1);
                        this.k = false;
                        l48Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(l48Var.a(), 4 - this.i);
                l48Var.k(this.i, min, l48Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    l48Var2.N(0);
                    int m = l48Var2.m();
                    qm7 qm7Var = this.b;
                    if (qm7Var.a(m)) {
                        this.m = qm7Var.c;
                        if (!this.j) {
                            this.l = (qm7Var.g * 1000000) / qm7Var.d;
                            lr4 lr4Var = new lr4();
                            lr4Var.a = this.g;
                            lr4Var.r = uk7.n(this.e);
                            lr4Var.s = uk7.n(qm7Var.b);
                            lr4Var.t = TLObject.FLAG_12;
                            lr4Var.M = qm7Var.e;
                            lr4Var.O = qm7Var.d;
                            lr4Var.d = this.c;
                            lr4Var.f = this.d;
                            this.f.g(new mr4(lr4Var));
                            this.j = true;
                        }
                        l48Var2.N(0);
                        this.f.e(4, l48Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    xob.b();
                    return;
                }
                int min2 = Math.min(l48Var.a(), this.m - this.i);
                this.f.e(min2, l48Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    q4f.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // fx3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // fx3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // fx3
    public final void h(ga4 ga4Var, ydc ydcVar) {
        ydcVar.a();
        ydcVar.b();
        this.g = ydcVar.e;
        ydcVar.b();
        this.f = ga4Var.e0(ydcVar.d, 1);
    }

    @Override // fx3
    public final void e() {
    }

    @Override // fx3
    public final void f() {
    }
}
