// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class v16 extends xl2 {
    public final h61 s;
    public ea7 w;
    public long x;
    public volatile boolean y;

    public v16(dc3 dc3Var, jc3 jc3Var, bx4 bx4Var, int i, Object obj, h61 h61Var) {
        super(dc3Var, jc3Var, 2, bx4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = h61Var;
    }

    @Override // nn6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            jc3 b = this.b.b(this.x);
            kkb kkbVar = this.r;
            og3 og3Var = new og3(kkbVar, b.e, kkbVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(og3Var, h61.s);
                    boolean z = false;
                    v2h.q(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = og3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            xng.a(this.r);
        }
    }

    @Override // nn6
    public final void p() {
        this.y = true;
    }
}
