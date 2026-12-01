// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rs5 extends ti2 {
    public final a41 s;
    public ni2 w;
    public long x;
    public volatile boolean y;

    public rs5(n83 n83Var, t83 t83Var, kq4 kq4Var, int i, Object obj, a41 a41Var) {
        super(n83Var, t83Var, 2, kq4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = a41Var;
    }

    @Override // ud6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            t83 b = this.b.b(this.x);
            a7b a7bVar = this.r;
            ic3 ic3Var = new ic3(a7bVar, b.e, a7bVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(ic3Var, a41.s);
                    boolean z = false;
                    x1f.p(b2 != 1);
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
            cne.a(this.r);
        }
    }

    @Override // ud6
    public final void e() {
        this.y = true;
    }
}
