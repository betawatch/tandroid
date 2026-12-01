// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class h3a implements rbc {
    public final g3a a;
    public final n28 b = new n28(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public h3a(g3a g3aVar) {
        this.a = g3aVar;
    }

    @Override // rbc
    public final void a(int i, n28 n28Var) {
        boolean z = (i & 1) != 0;
        int A = z ? n28Var.b + n28Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            n28Var.N(A);
            this.d = 0;
        }
        while (n28Var.a() > 0) {
            int i2 = this.d;
            n28 n28Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = n28Var.A();
                    n28Var.N(n28Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(n28Var.a(), 3 - this.d);
                n28Var.k(this.d, min, n28Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    n28Var2.N(0);
                    n28Var2.M(3);
                    n28Var2.O(1);
                    int A3 = n28Var2.A();
                    int A4 = n28Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = n28Var2.a;
                    if (bArr.length < i4) {
                        n28Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(n28Var.a(), this.c - this.d);
                n28Var.k(this.d, min2, n28Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        n28Var2.M(i6);
                    } else {
                        if (mhc.p(0, i6, -1, n28Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        n28Var2.M(this.c - 4);
                    }
                    n28Var2.N(0);
                    this.a.b(n28Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // rbc
    public final void c(zxb zxbVar, m94 m94Var, qbc qbcVar) {
        this.a.c(zxbVar, m94Var, qbcVar);
        this.f = true;
    }

    @Override // rbc
    public final void d() {
        this.f = true;
    }
}
