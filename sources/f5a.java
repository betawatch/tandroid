// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class f5a implements zdc {
    public final e5a a;
    public final l48 b = new l48(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public f5a(e5a e5aVar) {
        this.a = e5aVar;
    }

    @Override // zdc
    public final void a(int i, l48 l48Var) {
        boolean z = (i & 1) != 0;
        int A = z ? l48Var.b + l48Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            l48Var.N(A);
            this.d = 0;
        }
        while (l48Var.a() > 0) {
            int i2 = this.d;
            l48 l48Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = l48Var.A();
                    l48Var.N(l48Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(l48Var.a(), 3 - this.d);
                l48Var.k(this.d, min, l48Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    l48Var2.N(0);
                    l48Var2.M(3);
                    l48Var2.O(1);
                    int A3 = l48Var2.A();
                    int A4 = l48Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = l48Var2.a;
                    if (bArr.length < i4) {
                        l48Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(l48Var.a(), this.c - this.d);
                l48Var.k(this.d, min2, l48Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        l48Var2.M(i6);
                    } else {
                        if (wjc.p(0, i6, -1, l48Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        l48Var2.M(this.c - 4);
                    }
                    l48Var2.N(0);
                    this.a.b(l48Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // zdc
    public final void c(h0c h0cVar, ga4 ga4Var, ydc ydcVar) {
        this.a.c(h0cVar, ga4Var, ydcVar);
        this.f = true;
    }

    @Override // zdc
    public final void d() {
        this.f = true;
    }
}
