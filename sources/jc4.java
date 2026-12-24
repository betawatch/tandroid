// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jc4 implements cba {
    public final ix4 a;
    public long[] c;
    public boolean d;
    public kc4 e;
    public boolean f;
    public int h;
    public final ab7 b = new ab7((byte) 29);
    public long n = -9223372036854775807L;

    public jc4(kc4 kc4Var, ix4 ix4Var, boolean z) {
        this.a = ix4Var;
        this.e = kc4Var;
        this.c = kc4Var.b;
        b(kc4Var, z);
    }

    @Override // cba
    public final int a() {
        return 0;
    }

    public final void b(kc4 kc4Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = kc4Var;
        long[] jArr = kc4Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = ayc.b(jArr, j2, false);
            }
        } else {
            int b = ayc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // cba
    public final boolean j() {
        return true;
    }

    @Override // cba
    public final int o(long j) {
        int max = Math.max(this.h, ayc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // cba
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            bf3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            aj4Var.c = this.a;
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
            bf3Var.b(n.length);
            bf3Var.c.put(n);
        }
        bf3Var.e = this.c[i2];
        bf3Var.setFlags(1);
        return -4;
    }

    @Override // cba
    public final void g() {
    }
}
