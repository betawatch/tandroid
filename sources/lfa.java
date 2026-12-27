// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lfa implements k9e {
    public final kfa a;
    public final td8 b = new td8(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public lfa(kfa kfaVar) {
        this.a = kfaVar;
    }

    @Override // k9e
    public final void a(int i, td8 td8Var) {
        boolean z = (i & 1) != 0;
        int A = z ? td8Var.b + td8Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            td8Var.N(A);
            this.d = 0;
        }
        while (td8Var.a() > 0) {
            int i2 = this.d;
            td8 td8Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = td8Var.A();
                    td8Var.N(td8Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(td8Var.a(), 3 - this.d);
                td8Var.k(this.d, min, td8Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    td8Var2.N(0);
                    td8Var2.M(3);
                    td8Var2.O(1);
                    int A3 = td8Var2.A();
                    int A4 = td8Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = td8Var2.a;
                    if (bArr.length < i4) {
                        td8Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(td8Var.a(), this.c - this.d);
                td8Var.k(this.d, min2, td8Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        td8Var2.M(i6);
                    } else {
                        if (ufe.q(0, i6, -1, td8Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        td8Var2.M(this.c - 4);
                    }
                    td8Var2.N(0);
                    this.a.a(td8Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // k9e
    public final void b(lvd lvdVar, nf4 nf4Var, j9e j9eVar) {
        this.a.b(lvdVar, nf4Var, j9eVar);
        this.f = true;
    }

    @Override // k9e
    public final void c() {
        this.f = true;
    }
}
