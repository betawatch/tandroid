// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f1a implements n9c {
    public final e1a a;
    public final n08 b = new n08(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public f1a(e1a e1aVar) {
        this.a = e1aVar;
    }

    @Override // n9c
    public final void a(int i, n08 n08Var) {
        boolean z = (i & 1) != 0;
        int A = z ? n08Var.b + n08Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            n08Var.N(A);
            this.d = 0;
        }
        while (n08Var.a() > 0) {
            int i2 = this.d;
            n08 n08Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = n08Var.A();
                    n08Var.N(n08Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(n08Var.a(), 3 - this.d);
                n08Var.k(this.d, min, n08Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    n08Var2.N(0);
                    n08Var2.M(3);
                    n08Var2.O(1);
                    int A3 = n08Var2.A();
                    int A4 = n08Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = n08Var2.a;
                    if (bArr.length < i4) {
                        n08Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(n08Var.a(), this.c - this.d);
                n08Var.k(this.d, min2, n08Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        n08Var2.M(i6);
                    } else {
                        if (ifc.p(0, i6, -1, n08Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        n08Var2.M(this.c - 4);
                    }
                    n08Var2.N(0);
                    this.a.b(n08Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // n9c
    public final void c(wvb wvbVar, j94 j94Var, m9c m9cVar) {
        this.a.c(wvbVar, j94Var, m9cVar);
        this.f = true;
    }

    @Override // n9c
    public final void d() {
        this.f = true;
    }
}
