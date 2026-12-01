// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class qs5 extends ti2 {
    public final a41 s;
    public ni2 w;
    public long x;
    public volatile boolean y;

    public qs5(n83 n83Var, t83 t83Var, jq4 jq4Var, int i, Object obj, a41 a41Var) {
        super(n83Var, t83Var, 2, jq4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = a41Var;
    }

    @Override // td6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            t83 b = this.b.b(this.x);
            b7b b7bVar = this.r;
            ic3 ic3Var = new ic3(b7bVar, b.e, b7bVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(ic3Var, a41.s);
                    boolean z = false;
                    y1f.p(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = ic3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            dne.a(this.r);
        }
    }

    @Override // td6
    public final void e() {
        this.y = true;
    }
}
