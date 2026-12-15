// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class l7a implements ygc {
    public final k7a a;
    public final v68 b = new v68(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public l7a(k7a k7aVar) {
        this.a = k7aVar;
    }

    @Override // ygc
    public final void a(int i, v68 v68Var) {
        boolean z = (i & 1) != 0;
        int A = z ? v68Var.b + v68Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            v68Var.N(A);
            this.d = 0;
        }
        while (v68Var.a() > 0) {
            int i2 = this.d;
            v68 v68Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = v68Var.A();
                    v68Var.N(v68Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(v68Var.a(), 3 - this.d);
                v68Var.k(this.d, min, v68Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    v68Var2.N(0);
                    v68Var2.M(3);
                    v68Var2.O(1);
                    int A3 = v68Var2.A();
                    int A4 = v68Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = v68Var2.a;
                    if (bArr.length < i4) {
                        v68Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(v68Var.a(), this.c - this.d);
                v68Var.k(this.d, min2, v68Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        v68Var2.M(i6);
                    } else {
                        if (smc.p(0, i6, -1, v68Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        v68Var2.M(this.c - 4);
                    }
                    v68Var2.N(0);
                    this.a.b(v68Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // ygc
    public final void c(g3c g3cVar, eb4 eb4Var, xgc xgcVar) {
        this.a.c(g3cVar, eb4Var, xgcVar);
        this.f = true;
    }

    @Override // ygc
    public final void d() {
        this.f = true;
    }
}
