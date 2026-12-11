// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dv5 extends pj2 {
    public final x41 s;
    public jj2 w;
    public long x;
    public volatile boolean y;

    public dv5(o93 o93Var, u93 u93Var, sr4 sr4Var, int i, Object obj, x41 x41Var) {
        super(o93Var, u93Var, 2, sr4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = x41Var;
    }

    @Override // ig6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            u93 b = this.b.b(this.x);
            hab habVar = this.r;
            kd3 kd3Var = new kd3(habVar, b.e, habVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(kd3Var, x41.s);
                    boolean z = false;
                    g5f.p(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = kd3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            hqe.a(this.r);
        }
    }

    @Override // ig6
    public final void c() {
        this.y = true;
    }
}
