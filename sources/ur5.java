// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ur5 extends ai2 {
    public final p31 s;
    public uh2 w;
    public long x;
    public volatile boolean y;

    public ur5(t73 t73Var, z73 z73Var, np4 np4Var, int i, Object obj, p31 p31Var) {
        super(t73Var, z73Var, 2, np4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = p31Var;
    }

    @Override // wc6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            z73 b = this.b.b(this.x);
            v5b v5bVar = this.r;
            ob3 ob3Var = new ob3(v5bVar, b.e, v5bVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(ob3Var, p31.s);
                    boolean z = false;
                    u0f.p(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = ob3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            tle.a(this.r);
        }
    }

    @Override // wc6
    public final void c() {
        this.y = true;
    }
}
