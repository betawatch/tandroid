// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p6a implements p1f {
    public final o6a a;
    public final z68 b = new z68(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public p6a(o6a o6aVar) {
        this.a = o6aVar;
    }

    @Override // p1f
    public final void a(int i, z68 z68Var) {
        boolean z = (i & 1) != 0;
        int A = z ? z68Var.b + z68Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            z68Var.N(A);
            this.d = 0;
        }
        while (z68Var.a() > 0) {
            int i2 = this.d;
            z68 z68Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = z68Var.A();
                    z68Var.N(z68Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(z68Var.a(), 3 - this.d);
                z68Var.k(this.d, min, z68Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    z68Var2.N(0);
                    z68Var2.M(3);
                    z68Var2.O(1);
                    int A3 = z68Var2.A();
                    int A4 = z68Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = z68Var2.a;
                    if (bArr.length < i4) {
                        z68Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(z68Var.a(), this.c - this.d);
                z68Var.k(this.d, min2, z68Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        z68Var2.M(i6);
                    } else {
                        if (t7f.q(0, i6, -1, z68Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        z68Var2.M(this.c - 4);
                    }
                    z68Var2.N(0);
                    this.a.e(z68Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // p1f
    public final void f(aoe aoeVar, yb4 yb4Var, o1f o1fVar) {
        this.a.f(aoeVar, yb4Var, o1fVar);
        this.f = true;
    }

    @Override // p1f
    public final void g() {
        this.f = true;
    }
}
