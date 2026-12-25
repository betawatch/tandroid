// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class b26 extends fm2 {
    public final m61 s;
    public la7 w;
    public long x;
    public volatile boolean y;

    public b26(kc3 kc3Var, qc3 qc3Var, gx4 gx4Var, int i, Object obj, m61 m61Var) {
        super(kc3Var, qc3Var, 2, gx4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = m61Var;
    }

    @Override // tn6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            qc3 b = this.b.b(this.x);
            rkb rkbVar = this.r;
            vg3 vg3Var = new vg3(rkbVar, b.e, rkbVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(vg3Var, m61.s);
                    boolean z = false;
                    tjf.q(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = vg3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            w4f.a(this.r);
        }
    }

    @Override // tn6
    public final void i() {
        this.y = true;
    }
}
