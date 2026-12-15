// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class aw5 extends bk2 {
    public final x41 s;
    public vj2 w;
    public long x;
    public volatile boolean y;

    public aw5(ca3 ca3Var, ia3 ia3Var, hs4 hs4Var, int i, Object obj, x41 x41Var) {
        super(ca3Var, ia3Var, 2, hs4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = x41Var;
    }

    @Override // gh6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            ia3 b = this.b.b(this.x);
            xbb xbbVar = this.r;
            yd3 yd3Var = new yd3(xbbVar, b.e, xbbVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(yd3Var, x41.s);
                    boolean z = false;
                    k7f.p(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = yd3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            qse.a(this.r);
        }
    }

    @Override // gh6
    public final void c() {
        this.y = true;
    }
}
