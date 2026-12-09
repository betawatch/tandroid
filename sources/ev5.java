// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ev5 extends pj2 {
    public final x41 s;
    public jj2 w;
    public long x;
    public volatile boolean y;

    public ev5(q93 q93Var, w93 w93Var, ur4 ur4Var, int i, Object obj, x41 x41Var) {
        super(q93Var, w93Var, 2, ur4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = x41Var;
    }

    @Override // jg6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            w93 b = this.b.b(this.x);
            mab mabVar = this.r;
            md3 md3Var = new md3(mabVar, b.e, mabVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(md3Var, x41.s);
                    boolean z = false;
                    p5f.p(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = md3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            pqe.a(this.r);
        }
    }

    @Override // jg6
    public final void c() {
        this.y = true;
    }
}
