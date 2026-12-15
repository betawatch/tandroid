// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class g84 implements a2a {
    public final is4 a;
    public long[] c;
    public boolean d;
    public h84 e;
    public boolean f;
    public int h;
    public final vj2 b = new vj2((byte) 26);
    public long n = -9223372036854775807L;

    public g84(h84 h84Var, is4 is4Var, boolean z) {
        this.a = is4Var;
        this.e = h84Var;
        this.c = h84Var.b;
        c(h84Var, z);
    }

    @Override // a2a
    public final int a() {
        return 0;
    }

    public final void c(h84 h84Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = h84Var;
        long[] jArr = h84Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = smc.b(jArr, j2, false);
            }
        } else {
            int b = smc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // a2a
    public final boolean j() {
        return true;
    }

    @Override // a2a
    public final int o(long j) {
        int max = Math.max(this.h, smc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // a2a
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            nc3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            rq4Var.c = this.a;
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

    @Override // a2a
    public final void b() {
    }
}
