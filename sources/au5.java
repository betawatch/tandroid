// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class au5 extends lj2 {
    public final s41 s;
    public fj2 w;
    public long x;
    public volatile boolean y;

    public au5(l93 l93Var, r93 r93Var, or4 or4Var, int i, Object obj, s41 s41Var) {
        super(l93Var, r93Var, 2, or4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = s41Var;
    }

    @Override // ef6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            r93 b = this.b.b(this.x);
            q9b q9bVar = this.r;
            hd3 hd3Var = new hd3(q9bVar, b.e, q9bVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(hd3Var, s41.s);
                    boolean z = false;
                    u4f.p(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = hd3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            wpe.a(this.r);
        }
    }

    @Override // ef6
    public final void c() {
        this.y = true;
    }
}
