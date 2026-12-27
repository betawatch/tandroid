// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kga implements wae {
    public final jga a;
    public final te8 b = new te8(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public kga(jga jgaVar) {
        this.a = jgaVar;
    }

    @Override // wae
    public final void a(int i, te8 te8Var) {
        boolean z = (i & 1) != 0;
        int A = z ? te8Var.b + te8Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            te8Var.N(A);
            this.d = 0;
        }
        while (te8Var.a() > 0) {
            int i2 = this.d;
            te8 te8Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = te8Var.A();
                    te8Var.N(te8Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(te8Var.a(), 3 - this.d);
                te8Var.k(this.d, min, te8Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    te8Var2.N(0);
                    te8Var2.M(3);
                    te8Var2.O(1);
                    int A3 = te8Var2.A();
                    int A4 = te8Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = te8Var2.a;
                    if (bArr.length < i4) {
                        te8Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(te8Var.a(), this.c - this.d);
                te8Var.k(this.d, min2, te8Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        te8Var2.M(i6);
                    } else {
                        if (ghe.q(0, i6, -1, te8Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        te8Var2.M(this.c - 4);
                    }
                    te8Var2.N(0);
                    this.a.a(te8Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // wae
    public final void b(ywd ywdVar, of4 of4Var, vae vaeVar) {
        this.a.b(ywdVar, of4Var, vaeVar);
        this.f = true;
    }

    @Override // wae
    public final void c() {
        this.f = true;
    }
}
