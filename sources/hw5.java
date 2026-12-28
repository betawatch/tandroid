// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hw5 extends lj2 {
    public final f51 s;
    public v37 w;
    public long x;
    public volatile boolean y;

    public hw5(h93 h93Var, n93 n93Var, dt4 dt4Var, int i, Object obj, f51 f51Var) {
        super(h93Var, n93Var, 2, dt4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = f51Var;
    }

    @Override // jh6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            n93 b = this.b.b(this.x);
            cab cabVar = this.r;
            sd3 sd3Var = new sd3(cabVar, b.e, cabVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(sd3Var, f51.s);
                    boolean z = false;
                    evh.q(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = sd3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            ggh.a(this.r);
        }
    }

    @Override // jh6
    public final void e() {
        this.y = true;
    }
}
