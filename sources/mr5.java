// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mr5 extends yi2 {
    public final o41 s;
    public nz6 w;
    public long x;
    public volatile boolean y;

    public mr5(p83 p83Var, v83 v83Var, np4 np4Var, int i, Object obj, o41 o41Var) {
        super(p83Var, v83Var, 2, np4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = o41Var;
    }

    @Override // nc6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            v83 b = this.b.b(this.x);
            v4b v4bVar = this.r;
            kc3 kc3Var = new kc3(v4bVar, b.e, v4bVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(kc3Var, o41.s);
                    boolean z = false;
                    kze.p(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = kc3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            wje.a(this.r);
        }
    }

    @Override // nc6
    public final void c() {
        this.y = true;
    }
}
