// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jw5 extends mj2 {
    public final g51 s;
    public c57 w;
    public long x;
    public volatile boolean y;

    public jw5(i93 i93Var, o93 o93Var, et4 et4Var, int i, Object obj, g51 g51Var) {
        super(i93Var, o93Var, 2, et4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = g51Var;
    }

    @Override // nh6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            o93 b = this.b.b(this.x);
            vbb vbbVar = this.r;
            td3 td3Var = new td3(vbbVar, b.e, vbbVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(td3Var, g51.s);
                    boolean z = false;
                    wyh.q(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = td3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            zjh.a(this.r);
        }
    }

    @Override // nh6
    public final void e() {
        this.y = true;
    }
}
