// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e2a implements jac {
    public final d2a a;
    public final i18 b = new i18(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public e2a(d2a d2aVar) {
        this.a = d2aVar;
    }

    @Override // jac
    public final void a(int i, i18 i18Var) {
        boolean z = (i & 1) != 0;
        int A = z ? i18Var.b + i18Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            i18Var.N(A);
            this.d = 0;
        }
        while (i18Var.a() > 0) {
            int i2 = this.d;
            i18 i18Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = i18Var.A();
                    i18Var.N(i18Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(i18Var.a(), 3 - this.d);
                i18Var.k(this.d, min, i18Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    i18Var2.N(0);
                    i18Var2.M(3);
                    i18Var2.O(1);
                    int A3 = i18Var2.A();
                    int A4 = i18Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = i18Var2.a;
                    if (bArr.length < i4) {
                        i18Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(i18Var.a(), this.c - this.d);
                i18Var.k(this.d, min2, i18Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        i18Var2.M(i6);
                    } else {
                        if (egc.p(0, i6, -1, i18Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        i18Var2.M(this.c - 4);
                    }
                    i18Var2.N(0);
                    this.a.b(i18Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // jac
    public final void c(rwb rwbVar, r84 r84Var, iac iacVar) {
        this.a.c(rwbVar, r84Var, iacVar);
        this.f = true;
    }

    @Override // jac
    public final void d() {
        this.f = true;
    }
}
