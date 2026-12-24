// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class d84 implements t3a {
    public final is4 a;
    public long[] c;
    public boolean d;
    public e84 e;
    public boolean f;
    public int h;
    public final vj2 b = new vj2((byte) 27);
    public long n = -9223372036854775807L;

    public d84(e84 e84Var, is4 is4Var, boolean z) {
        this.a = is4Var;
        this.e = e84Var;
        this.c = e84Var.b;
        b(e84Var, z);
    }

    @Override // t3a
    public final int a() {
        return 0;
    }

    public final void b(e84 e84Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = e84Var;
        long[] jArr = e84Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = spc.b(jArr, j2, false);
            }
        } else {
            int b = spc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // t3a
    public final boolean j() {
        return true;
    }

    @Override // t3a
    public final int o(long j) {
        int max = Math.max(this.h, spc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // t3a
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            ic3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            fn4Var.c = this.a;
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
            byte[] H = this.b.H(this.e.a[i2]);
            ic3Var.c(H.length);
            ic3Var.c.put(H);
        }
        ic3Var.e = this.c[i2];
        ic3Var.setFlags(1);
        return -4;
    }

    @Override // t3a
    public final void f() {
    }
}
