// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class f7a implements ngc {
    public final e7a a;
    public final p68 b = new p68(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public f7a(e7a e7aVar) {
        this.a = e7aVar;
    }

    @Override // ngc
    public final void a(int i, p68 p68Var) {
        boolean z = (i & 1) != 0;
        int A = z ? p68Var.b + p68Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            p68Var.N(A);
            this.d = 0;
        }
        while (p68Var.a() > 0) {
            int i2 = this.d;
            p68 p68Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = p68Var.A();
                    p68Var.N(p68Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(p68Var.a(), 3 - this.d);
                p68Var.k(this.d, min, p68Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    p68Var2.N(0);
                    p68Var2.M(3);
                    p68Var2.O(1);
                    int A3 = p68Var2.A();
                    int A4 = p68Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = p68Var2.a;
                    if (bArr.length < i4) {
                        p68Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(p68Var.a(), this.c - this.d);
                p68Var.k(this.d, min2, p68Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        p68Var2.M(i6);
                    } else {
                        if (gmc.p(0, i6, -1, p68Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        p68Var2.M(this.c - 4);
                    }
                    p68Var2.N(0);
                    this.a.b(p68Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // ngc
    public final void c(u2c u2cVar, bb4 bb4Var, mgc mgcVar) {
        this.a.c(u2cVar, bb4Var, mgcVar);
        this.f = true;
    }

    @Override // ngc
    public final void d() {
        this.f = true;
    }
}
