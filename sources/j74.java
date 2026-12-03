// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class j74 implements ky9 {
    public final er4 a;
    public long[] c;
    public boolean d;
    public k74 e;
    public boolean f;
    public int h;
    public final bj2 b = new bj2((byte) 27);
    public long n = -9223372036854775807L;

    public j74(k74 k74Var, er4 er4Var, boolean z) {
        this.a = er4Var;
        this.e = k74Var;
        this.c = k74Var.b;
        b(k74Var, z);
    }

    @Override // ky9
    public final int a() {
        return 0;
    }

    public final void b(k74 k74Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = k74Var;
        long[] jArr = k74Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = hic.b(jArr, j2, false);
            }
        } else {
            int b = hic.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // ky9
    public final boolean i() {
        return true;
    }

    @Override // ky9
    public final int m(long j) {
        int max = Math.max(this.h, hic.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // ky9
    public final int p(em4 em4Var, sb3 sb3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            sb3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            em4Var.c = this.a;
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
            byte[] v = this.b.v(this.e.a[i2]);
            sb3Var.c(v.length);
            sb3Var.c.put(v);
        }
        sb3Var.e = this.c[i2];
        sb3Var.setFlags(1);
        return -4;
    }

    @Override // ky9
    public final void g() {
    }
}
