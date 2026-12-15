// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class f84 implements x1a {
    public final hs4 a;
    public long[] c;
    public boolean d;
    public g84 e;
    public boolean f;
    public int h;
    public final vj2 b = new vj2((byte) 26);
    public long n = -9223372036854775807L;

    public f84(g84 g84Var, hs4 hs4Var, boolean z) {
        this.a = hs4Var;
        this.e = g84Var;
        this.c = g84Var.b;
        c(g84Var, z);
    }

    @Override // x1a
    public final int a() {
        return 0;
    }

    public final void c(g84 g84Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = g84Var;
        long[] jArr = g84Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = nmc.b(jArr, j2, false);
            }
        } else {
            int b = nmc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // x1a
    public final boolean j() {
        return true;
    }

    @Override // x1a
    public final int o(long j) {
        int max = Math.max(this.h, nmc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // x1a
    public final int t(qq4 qq4Var, nc3 nc3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            nc3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            qq4Var.c = this.a;
            this.f = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        if ((i & 1) == 0) {
            this.h = i2 + 1;
        }
        if ((i & 4) == 0) {
            byte[] o = this.b.o(this.e.a[i2]);
            nc3Var.c(o.length);
            nc3Var.c.put(o);
        }
        nc3Var.e = this.c[i2];
        nc3Var.setFlags(1);
        return -4;
    }

    @Override // x1a
    public final void b() {
    }
}
