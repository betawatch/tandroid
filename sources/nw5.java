// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class nw5 extends bk2 {
    public final u41 s;
    public vj2 w;
    public long x;
    public volatile boolean y;

    public nw5(x93 x93Var, da3 da3Var, is4 is4Var, int i, Object obj, u41 u41Var) {
        super(x93Var, da3Var, 2, is4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = u41Var;
    }

    @Override // vh6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            da3 b = this.b.b(this.x);
            udb udbVar = this.r;
            sd3 sd3Var = new sd3(udbVar, b.e, udbVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(sd3Var, u41.s);
                    boolean z = false;
                    vaf.p(b2 != 1);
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
            pve.a(this.r);
        }
    }

    @Override // vh6
    public final void c() {
        this.y = true;
    }
}
