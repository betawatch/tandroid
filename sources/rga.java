// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rga implements src {
    public final qga a;
    public final ye8 b = new ye8(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public rga(qga qgaVar) {
        this.a = qgaVar;
    }

    @Override // src
    public final void a(int i, ye8 ye8Var) {
        boolean z = (i & 1) != 0;
        int A = z ? ye8Var.b + ye8Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            ye8Var.N(A);
            this.d = 0;
        }
        while (ye8Var.a() > 0) {
            int i2 = this.d;
            ye8 ye8Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = ye8Var.A();
                    ye8Var.N(ye8Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(ye8Var.a(), 3 - this.d);
                ye8Var.k(this.d, min, ye8Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    ye8Var2.N(0);
                    ye8Var2.M(3);
                    ye8Var2.O(1);
                    int A3 = ye8Var2.A();
                    int A4 = ye8Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = ye8Var2.a;
                    if (bArr.length < i4) {
                        ye8Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(ye8Var.a(), this.c - this.d);
                ye8Var.k(this.d, min2, ye8Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        ye8Var2.M(i6);
                    } else {
                        if (ayc.q(0, i6, -1, ye8Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        ye8Var2.M(this.c - 4);
                    }
                    ye8Var2.N(0);
                    this.a.a(ye8Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // src
    public final void b(udc udcVar, vf4 vf4Var, rrc rrcVar) {
        this.a.b(udcVar, vf4Var, rrcVar);
        this.f = true;
    }

    @Override // src
    public final void c() {
        this.f = true;
    }
}
