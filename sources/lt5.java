// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lt5 extends gj2 {
    public final m41 s;
    public aj2 w;
    public long x;
    public volatile boolean y;

    public lt5(g93 g93Var, m93 m93Var, dr4 dr4Var, int i, Object obj, m41 m41Var) {
        super(g93Var, m93Var, 2, dr4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = m41Var;
    }

    @Override // oe6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            m93 b = this.b.b(this.x);
            u7b u7bVar = this.r;
            bd3 bd3Var = new bd3(u7bVar, b.e, u7bVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(bd3Var, m41.s);
                    boolean z = false;
                    w2f.p(b2 != 1);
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
            coe.a(this.r);
        }
    }

    @Override // oe6
    public final void e() {
        this.y = true;
    }
}
