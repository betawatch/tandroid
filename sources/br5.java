// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class br5 extends eh2 {
    public final o41 s;
    public xy6 w;
    public long x;
    public volatile boolean y;

    public br5(p63 p63Var, v63 v63Var, wo4 wo4Var, int i, Object obj, o41 o41Var) {
        super(p63Var, v63Var, 2, wo4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = o41Var;
    }

    @Override // xb6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            v63 b = this.b.b(this.x);
            wza wzaVar = this.r;
            ab3 ab3Var = new ab3(wzaVar, b.e, wzaVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(ab3Var, o41.s);
                    boolean z = false;
                    d7i.q(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = ab3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            gsh.a(this.r);
        }
    }

    @Override // xb6
    public final void b() {
        this.y = true;
    }
}
