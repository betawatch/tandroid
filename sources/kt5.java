// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kt5 extends gj2 {
    public final m41 s;
    public aj2 w;
    public long x;
    public volatile boolean y;

    public kt5(g93 g93Var, m93 m93Var, cr4 cr4Var, int i, Object obj, m41 m41Var) {
        super(g93Var, m93Var, 2, cr4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = m41Var;
    }

    @Override // ne6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            m93 b = this.b.b(this.x);
            t7b t7bVar = this.r;
            bd3 bd3Var = new bd3(t7bVar, b.e, t7bVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(bd3Var, m41.s);
                    boolean z = false;
                    v2f.p(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = bd3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            boe.a(this.r);
        }
    }

    @Override // ne6
    public final void e() {
        this.y = true;
    }
}
