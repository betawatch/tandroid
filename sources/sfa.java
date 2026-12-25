// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sfa implements jqc {
    public final rfa a;
    public final yd8 b = new yd8(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public sfa(rfa rfaVar) {
        this.a = rfaVar;
    }

    @Override // jqc
    public final void a(int i, yd8 yd8Var) {
        boolean z = (i & 1) != 0;
        int A = z ? yd8Var.b + yd8Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            yd8Var.N(A);
            this.d = 0;
        }
        while (yd8Var.a() > 0) {
            int i2 = this.d;
            yd8 yd8Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = yd8Var.A();
                    yd8Var.N(yd8Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(yd8Var.a(), 3 - this.d);
                yd8Var.k(this.d, min, yd8Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    yd8Var2.N(0);
                    yd8Var2.M(3);
                    yd8Var2.O(1);
                    int A3 = yd8Var2.A();
                    int A4 = yd8Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = yd8Var2.a;
                    if (bArr.length < i4) {
                        yd8Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(yd8Var.a(), this.c - this.d);
                yd8Var.k(this.d, min2, yd8Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        yd8Var2.M(i6);
                    } else {
                        if (swc.q(0, i6, -1, yd8Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        yd8Var2.M(this.c - 4);
                    }
                    yd8Var2.N(0);
                    this.a.a(yd8Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // jqc
    public final void b(kcc kccVar, tf4 tf4Var, iqc iqcVar) {
        this.a.b(kccVar, tf4Var, iqcVar);
        this.f = true;
    }

    @Override // jqc
    public final void c() {
        this.f = true;
    }
}
