// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class i7a implements ugc {
    public final h7a a;
    public final s68 b = new s68(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public i7a(h7a h7aVar) {
        this.a = h7aVar;
    }

    @Override // ugc
    public final void a(int i, s68 s68Var) {
        boolean z = (i & 1) != 0;
        int A = z ? s68Var.b + s68Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            s68Var.N(A);
            this.d = 0;
        }
        while (s68Var.a() > 0) {
            int i2 = this.d;
            s68 s68Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = s68Var.A();
                    s68Var.N(s68Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(s68Var.a(), 3 - this.d);
                s68Var.k(this.d, min, s68Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    s68Var2.N(0);
                    s68Var2.M(3);
                    s68Var2.O(1);
                    int A3 = s68Var2.A();
                    int A4 = s68Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = s68Var2.a;
                    if (bArr.length < i4) {
                        s68Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(s68Var.a(), this.c - this.d);
                s68Var.k(this.d, min2, s68Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        s68Var2.M(i6);
                    } else {
                        if (nmc.p(0, i6, -1, s68Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        s68Var2.M(this.c - 4);
                    }
                    s68Var2.N(0);
                    this.a.b(s68Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // ugc
    public final void c(c3c c3cVar, db4 db4Var, tgc tgcVar) {
        this.a.c(c3cVar, db4Var, tgcVar);
        this.f = true;
    }

    @Override // ugc
    public final void d() {
        this.f = true;
    }
}
