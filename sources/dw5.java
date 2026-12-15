// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dw5 extends bk2 {
    public final x41 s;
    public vj2 w;
    public long x;
    public volatile boolean y;

    public dw5(ca3 ca3Var, ia3 ia3Var, is4 is4Var, int i, Object obj, x41 x41Var) {
        super(ca3Var, ia3Var, 2, is4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = x41Var;
    }

    @Override // jh6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            ia3 b = this.b.b(this.x);
            acb acbVar = this.r;
            yd3 yd3Var = new yd3(acbVar, b.e, acbVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(yd3Var, x41.s);
                    boolean z = false;
                    o7f.p(b2 != 1);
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
            use.a(this.r);
        }
    }

    @Override // jh6
    public final void c() {
        this.y = true;
    }
}
