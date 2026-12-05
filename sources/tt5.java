// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tt5 extends gj2 {
    public final n41 s;
    public aj2 w;
    public long x;
    public volatile boolean y;

    public tt5(g93 g93Var, m93 m93Var, mr4 mr4Var, int i, Object obj, n41 n41Var) {
        super(g93Var, m93Var, 2, mr4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = n41Var;
    }

    @Override // ze6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            m93 b = this.b.b(this.x);
            h9b h9bVar = this.r;
            bd3 bd3Var = new bd3(h9bVar, b.e, h9bVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(bd3Var, n41.s);
                    boolean z = false;
                    q4f.p(b2 != 1);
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
            rpe.a(this.r);
        }
    }

    @Override // ze6
    public final void e() {
        this.y = true;
    }
}
