// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cv2 extends ii0 {
    public final int I;
    public final long J;
    public final o41 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public cv2(p63 p63Var, v63 v63Var, wo4 wo4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, o41 o41Var) {
        super(p63Var, v63Var, wo4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = o41Var;
    }

    @Override // xb6
    public final void a() {
        xy6 xy6Var = this.y;
        xy6Var.getClass();
        if (this.L == 0) {
            long j = this.J;
            for (qs9 qs9Var : (qs9[]) xy6Var.c) {
                if (qs9Var.I != j) {
                    qs9Var.I = j;
                    qs9Var.C = true;
                }
            }
            o41 o41Var = this.K;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.J;
            long j4 = this.x;
            o41Var.b(xy6Var, j3, j4 != -9223372036854775807L ? j4 - this.J : -9223372036854775807L);
        }
        try {
            v63 b = this.b.b(this.L);
            wza wzaVar = this.r;
            ab3 ab3Var = new ab3(wzaVar, b.e, wzaVar.open(b));
            while (!this.M) {
                try {
                    int b2 = this.K.a.b(ab3Var, o41.s);
                    d7i.q(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.L = ab3Var.d - this.b.e;
                }
            }
            wo4 wo4Var = this.d;
            String str = wo4Var.s;
            int i = wo4Var.V;
            int i2 = wo4Var.W;
            if (ch7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                p8f V = xy6Var.V(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    V.e(0, new r18());
                    V.a(i4 * j5, 0, 0, 0, null);
                }
            }
            gsh.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            gsh.a(this.r);
            throw th;
        }
    }

    @Override // xb6
    public final void b() {
        this.M = true;
    }

    @Override // eo6
    public final long c() {
        return this.s + this.I;
    }

    @Override // eo6
    public final boolean d() {
        return this.N;
    }
}
