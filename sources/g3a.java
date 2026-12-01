// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class g3a implements obc {
    public final f3a a;
    public final m28 b = new m28(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public g3a(f3a f3aVar) {
        this.a = f3aVar;
    }

    @Override // obc
    public final void a(int i, m28 m28Var) {
        boolean z = (i & 1) != 0;
        int A = z ? m28Var.b + m28Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            m28Var.N(A);
            this.d = 0;
        }
        while (m28Var.a() > 0) {
            int i2 = this.d;
            m28 m28Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = m28Var.A();
                    m28Var.N(m28Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(m28Var.a(), 3 - this.d);
                m28Var.k(this.d, min, m28Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    m28Var2.N(0);
                    m28Var2.M(3);
                    m28Var2.O(1);
                    int A3 = m28Var2.A();
                    int A4 = m28Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = m28Var2.a;
                    if (bArr.length < i4) {
                        m28Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(m28Var.a(), this.c - this.d);
                m28Var.k(this.d, min2, m28Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        m28Var2.M(i6);
                    } else {
                        if (jhc.p(0, i6, -1, m28Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        m28Var2.M(this.c - 4);
                    }
                    m28Var2.N(0);
                    this.a.b(m28Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // obc
    public final void c(xxb xxbVar, n94 n94Var, nbc nbcVar) {
        this.a.c(xxbVar, n94Var, nbcVar);
        this.f = true;
    }

    @Override // obc
    public final void d() {
        this.f = true;
    }
}
