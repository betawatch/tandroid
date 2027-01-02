// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ay9 implements mdf {
    public final zx9 a;
    public final r18 b = new r18(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public ay9(zx9 zx9Var) {
        this.a = zx9Var;
    }

    @Override // mdf
    public final void a(int i, r18 r18Var) {
        boolean z = (i & 1) != 0;
        int A = z ? r18Var.b + r18Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            r18Var.N(A);
            this.d = 0;
        }
        while (r18Var.a() > 0) {
            int i2 = this.d;
            r18 r18Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = r18Var.A();
                    r18Var.N(r18Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(r18Var.a(), 3 - this.d);
                r18Var.k(this.d, min, r18Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    r18Var2.N(0);
                    r18Var2.M(3);
                    r18Var2.O(1);
                    int A3 = r18Var2.A();
                    int A4 = r18Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = r18Var2.a;
                    if (bArr.length < i4) {
                        r18Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(r18Var.a(), this.c - this.d);
                r18Var.k(this.d, min2, r18Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        r18Var2.M(i6);
                    } else {
                        if (ojf.q(0, i6, -1, r18Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        r18Var2.M(this.c - 4);
                    }
                    r18Var2.N(0);
                    this.a.a(r18Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // mdf
    public final void b() {
        this.f = true;
    }

    @Override // mdf
    public final void e(c0f c0fVar, g84 g84Var, ldf ldfVar) {
        this.a.e(c0fVar, g84Var, ldfVar);
        this.f = true;
    }
}
