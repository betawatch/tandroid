// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j6a implements zec {
    public final i6a a;
    public final z58 b = new z58(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public j6a(i6a i6aVar) {
        this.a = i6aVar;
    }

    @Override // zec
    public final void a(int i, z58 z58Var) {
        boolean z = (i & 1) != 0;
        int A = z ? z58Var.b + z58Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            z58Var.N(A);
            this.d = 0;
        }
        while (z58Var.a() > 0) {
            int i2 = this.d;
            z58 z58Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = z58Var.A();
                    z58Var.N(z58Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(z58Var.a(), 3 - this.d);
                z58Var.k(this.d, min, z58Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    z58Var2.N(0);
                    z58Var2.M(3);
                    z58Var2.O(1);
                    int A3 = z58Var2.A();
                    int A4 = z58Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = z58Var2.a;
                    if (bArr.length < i4) {
                        z58Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(z58Var.a(), this.c - this.d);
                z58Var.k(this.d, min2, z58Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        z58Var2.M(i6);
                    } else {
                        if (wkc.p(0, i6, -1, z58Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        z58Var2.M(this.c - 4);
                    }
                    z58Var2.N(0);
                    this.a.b(z58Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // zec
    public final void c(i1c i1cVar, oa4 oa4Var, yec yecVar) {
        this.a.c(i1cVar, oa4Var, yecVar);
        this.f = true;
    }

    @Override // zec
    public final void d() {
        this.f = true;
    }
}
