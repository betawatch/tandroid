// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class g9a implements mjc {
    public final f9a a;
    public final m88 b = new m88(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public g9a(f9a f9aVar) {
        this.a = f9aVar;
    }

    @Override // mjc
    public final void a(int i, m88 m88Var) {
        boolean z = (i & 1) != 0;
        int A = z ? m88Var.b + m88Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            m88Var.N(A);
            this.d = 0;
        }
        while (m88Var.a() > 0) {
            int i2 = this.d;
            m88 m88Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = m88Var.A();
                    m88Var.N(m88Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(m88Var.a(), 3 - this.d);
                m88Var.k(this.d, min, m88Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    m88Var2.N(0);
                    m88Var2.M(3);
                    m88Var2.O(1);
                    int A3 = m88Var2.A();
                    int A4 = m88Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = m88Var2.a;
                    if (bArr.length < i4) {
                        m88Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(m88Var.a(), this.c - this.d);
                m88Var.k(this.d, min2, m88Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        m88Var2.M(i6);
                    } else {
                        if (spc.p(0, i6, -1, m88Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        m88Var2.M(this.c - 4);
                    }
                    m88Var2.N(0);
                    this.a.b(m88Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // mjc
    public final void c(w5c w5cVar, bb4 bb4Var, ljc ljcVar) {
        this.a.c(w5cVar, bb4Var, ljcVar);
        this.f = true;
    }

    @Override // mjc
    public final void d() {
        this.f = true;
    }
}
