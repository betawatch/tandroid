// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class p5a implements fec {
    public final o5a a;
    public final r48 b = new r48(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public p5a(o5a o5aVar) {
        this.a = o5aVar;
    }

    @Override // fec
    public final void a(int i, r48 r48Var) {
        boolean z = (i & 1) != 0;
        int A = z ? r48Var.b + r48Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            r48Var.N(A);
            this.d = 0;
        }
        while (r48Var.a() > 0) {
            int i2 = this.d;
            r48 r48Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = r48Var.A();
                    r48Var.N(r48Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(r48Var.a(), 3 - this.d);
                r48Var.k(this.d, min, r48Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    r48Var2.N(0);
                    r48Var2.M(3);
                    r48Var2.O(1);
                    int A3 = r48Var2.A();
                    int A4 = r48Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = r48Var2.a;
                    if (bArr.length < i4) {
                        r48Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(r48Var.a(), this.c - this.d);
                r48Var.k(this.d, min2, r48Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        r48Var2.M(i6);
                    } else {
                        if (dkc.p(0, i6, -1, r48Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        r48Var2.M(this.c - 4);
                    }
                    r48Var2.N(0);
                    this.a.b(r48Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // fec
    public final void c(o0c o0cVar, ka4 ka4Var, eec eecVar) {
        this.a.c(o0cVar, ka4Var, eecVar);
        this.f = true;
    }

    @Override // fec
    public final void d() {
        this.f = true;
    }
}
