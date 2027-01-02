// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aj7 implements wv3 {
    public final r18 a;
    public final bj7 b;
    public final String c;
    public final int d;
    public final String e;
    public p8f f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public aj7(String str, int i, String str2) {
        r18 r18Var = new r18(4);
        this.a = r18Var;
        r18Var.a[0] = -1;
        this.b = new bj7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // wv3
    public final void a(r18 r18Var) {
        this.f.getClass();
        while (r18Var.a() > 0) {
            byte b = this.h;
            r18 r18Var2 = this.a;
            if (b == 0) {
                byte[] bArr = r18Var.a;
                int i = r18Var.b;
                int i2 = r18Var.c;
                while (true) {
                    if (i >= i2) {
                        r18Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        r18Var.N(i + 1);
                        this.k = false;
                        r18Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(r18Var.a(), 4 - this.i);
                r18Var.k(this.i, min, r18Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    r18Var2.N(0);
                    int m = r18Var2.m();
                    bj7 bj7Var = this.b;
                    if (bj7Var.a(m)) {
                        this.m = bj7Var.c;
                        if (!this.j) {
                            this.l = (bj7Var.g * 1000000) / bj7Var.d;
                            vo4 vo4Var = new vo4();
                            vo4Var.a = this.g;
                            vo4Var.r = ch7.n(this.e);
                            vo4Var.s = ch7.n(bj7Var.b);
                            vo4Var.t = TLObject.FLAG_12;
                            vo4Var.M = bj7Var.e;
                            vo4Var.O = bj7Var.d;
                            vo4Var.d = this.c;
                            vo4Var.f = this.d;
                            this.f.g(new wo4(vo4Var));
                            this.j = true;
                        }
                        r18Var2.N(0);
                        this.f.e(4, r18Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    fce.a();
                    return;
                }
                int min2 = Math.min(r18Var.a(), this.m - this.i);
                this.f.e(min2, r18Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    d7i.q(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // wv3
    public final void b() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // wv3
    public final void e(int i, long j) {
        this.n = j;
    }

    @Override // wv3
    public final void f(g84 g84Var, ldf ldfVar) {
        ldfVar.a();
        ldfVar.b();
        this.g = ldfVar.e;
        ldfVar.b();
        this.f = g84Var.D1(ldfVar.d, 1);
    }

    @Override // wv3
    public final void c() {
    }

    @Override // wv3
    public final void d() {
    }
}
