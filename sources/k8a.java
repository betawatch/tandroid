// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k8a implements h5f {
    public final j8a a;
    public final r88 b = new r88(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public k8a(j8a j8aVar) {
        this.a = j8aVar;
    }

    @Override // h5f
    public final void a(int i, r88 r88Var) {
        boolean z = (i & 1) != 0;
        int A = z ? r88Var.b + r88Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            r88Var.N(A);
            this.d = 0;
        }
        while (r88Var.a() > 0) {
            int i2 = this.d;
            r88 r88Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = r88Var.A();
                    r88Var.N(r88Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(r88Var.a(), 3 - this.d);
                r88Var.k(this.d, min, r88Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    r88Var2.N(0);
                    r88Var2.M(3);
                    r88Var2.O(1);
                    int A3 = r88Var2.A();
                    int A4 = r88Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = r88Var2.a;
                    if (bArr.length < i4) {
                        r88Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(r88Var.a(), this.c - this.d);
                r88Var.k(this.d, min2, r88Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        r88Var2.M(i6);
                    } else {
                        if (lbf.q(0, i6, -1, r88Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        r88Var2.M(this.c - 4);
                    }
                    r88Var2.N(0);
                    this.a.e(r88Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // h5f
    public final void f(bre breVar, zb4 zb4Var, g5f g5fVar) {
        this.a.f(breVar, zb4Var, g5fVar);
        this.f = true;
    }

    @Override // h5f
    public final void g() {
        this.f = true;
    }
}
