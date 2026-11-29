// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class l64 implements tv9 {
    public final np4 a;
    public long[] c;
    public boolean d;
    public m64 e;
    public boolean f;
    public int h;
    public final si2 b = new si2((byte) 27);
    public long n = -9223372036854775807L;

    public l64(m64 m64Var, np4 np4Var, boolean z) {
        this.a = np4Var;
        this.e = m64Var;
        this.c = m64Var.b;
        b(m64Var, z);
    }

    @Override // tv9
    public final int a() {
        return 0;
    }

    public final void b(m64 m64Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = m64Var;
        long[] jArr = m64Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = ifc.b(jArr, j2, false);
            }
        } else {
            int b = ifc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // tv9
    public final boolean i() {
        return true;
    }

    @Override // tv9
    public final int m(long j) {
        int max = Math.max(this.h, ifc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // tv9
    public final int p(pk4 pk4Var, ab3 ab3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            ab3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            pk4Var.c = this.a;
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
            byte[] B = this.b.B(this.e.a[i2]);
            ab3Var.c(B.length);
            ab3Var.c.put(B);
        }
        ab3Var.e = this.c[i2];
        ab3Var.setFlags(1);
        return -4;
    }

    @Override // tv9
    public final void g() {
    }
}
