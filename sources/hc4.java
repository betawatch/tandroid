// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hc4 implements caa {
    public final gx4 a;
    public long[] c;
    public boolean d;
    public ic4 e;
    public boolean f;
    public int h;
    public final la7 b = new la7((byte) 29);
    public long n = -9223372036854775807L;

    public hc4(ic4 ic4Var, gx4 gx4Var, boolean z) {
        this.a = gx4Var;
        this.e = ic4Var;
        this.c = ic4Var.b;
        b(ic4Var, z);
    }

    @Override // caa
    public final int a() {
        return 0;
    }

    public final void b(ic4 ic4Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = ic4Var;
        long[] jArr = ic4Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = swc.b(jArr, j2, false);
            }
        } else {
            int b = swc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // caa
    public final boolean j() {
        return true;
    }

    @Override // caa
    public final int o(long j) {
        int max = Math.max(this.h, swc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // caa
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            ze3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            yi4Var.c = this.a;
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
            byte[] n = this.b.n(this.e.a[i2]);
            ze3Var.b(n.length);
            ze3Var.c.put(n);
        }
        ze3Var.e = this.c[i2];
        ze3Var.setFlags(1);
        return -4;
    }

    @Override // caa
    public final void g() {
    }
}
