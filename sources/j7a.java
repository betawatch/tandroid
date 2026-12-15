// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j7a implements wgc {
    public final i7a a;
    public final t68 b = new t68(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public j7a(i7a i7aVar) {
        this.a = i7aVar;
    }

    @Override // wgc
    public final void a(int i, t68 t68Var) {
        boolean z = (i & 1) != 0;
        int A = z ? t68Var.b + t68Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            t68Var.N(A);
            this.d = 0;
        }
        while (t68Var.a() > 0) {
            int i2 = this.d;
            t68 t68Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = t68Var.A();
                    t68Var.N(t68Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(t68Var.a(), 3 - this.d);
                t68Var.k(this.d, min, t68Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    t68Var2.N(0);
                    t68Var2.M(3);
                    t68Var2.O(1);
                    int A3 = t68Var2.A();
                    int A4 = t68Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = t68Var2.a;
                    if (bArr.length < i4) {
                        t68Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(t68Var.a(), this.c - this.d);
                t68Var.k(this.d, min2, t68Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        t68Var2.M(i6);
                    } else {
                        if (pmc.p(0, i6, -1, t68Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        t68Var2.M(this.c - 4);
                    }
                    t68Var2.N(0);
                    this.a.b(t68Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // wgc
    public final void c(e3c e3cVar, eb4 eb4Var, vgc vgcVar) {
        this.a.c(e3cVar, eb4Var, vgcVar);
        this.f = true;
    }

    @Override // wgc
    public final void d() {
        this.f = true;
    }
}
