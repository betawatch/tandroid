// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k2a implements ndf {
    public final j2a a;
    public final h48 b = new h48(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public k2a(j2a j2aVar) {
        this.a = j2aVar;
    }

    @Override // ndf
    public final void a(int i, h48 h48Var) {
        boolean z = (i & 1) != 0;
        int A = z ? h48Var.b + h48Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            h48Var.N(A);
            this.d = 0;
        }
        while (h48Var.a() > 0) {
            int i2 = this.d;
            h48 h48Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = h48Var.A();
                    h48Var.N(h48Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(h48Var.a(), 3 - this.d);
                h48Var.k(this.d, min, h48Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    h48Var2.N(0);
                    h48Var2.M(3);
                    h48Var2.O(1);
                    int A3 = h48Var2.A();
                    int A4 = h48Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = h48Var2.a;
                    if (bArr.length < i4) {
                        h48Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(h48Var.a(), this.c - this.d);
                h48Var.k(this.d, min2, h48Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        h48Var2.M(i6);
                    } else {
                        if (pjf.q(0, i6, -1, h48Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        h48Var2.M(this.c - 4);
                    }
                    h48Var2.N(0);
                    this.a.c(h48Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // ndf
    public final void d() {
        this.f = true;
    }

    @Override // ndf
    public final void e(yze yzeVar, y94 y94Var, mdf mdfVar) {
        this.a.e(yzeVar, y94Var, mdfVar);
        this.f = true;
    }
}
