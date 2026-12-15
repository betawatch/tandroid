// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bw5 extends bk2 {
    public final x41 s;
    public vj2 w;
    public long x;
    public volatile boolean y;

    public bw5(ca3 ca3Var, ia3 ia3Var, is4 is4Var, int i, Object obj, x41 x41Var) {
        super(ca3Var, ia3Var, 2, is4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = x41Var;
    }

    @Override // hh6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            ia3 b = this.b.b(this.x);
            ybb ybbVar = this.r;
            yd3 yd3Var = new yd3(ybbVar, b.e, ybbVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(yd3Var, x41.s);
                    boolean z = false;
                    m7f.p(b2 != 1);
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
            sse.a(this.r);
        }
    }

    @Override // hh6
    public final void c() {
        this.y = true;
    }
}
