// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class db4 implements o9a {
    public final ew4 a;
    public long[] c;
    public boolean d;
    public eb4 e;
    public boolean f;
    public int h;
    public final bb4 b = new bb4((byte) 0);
    public long n = -9223372036854775807L;

    public db4(eb4 eb4Var, ew4 ew4Var, boolean z) {
        this.a = ew4Var;
        this.e = eb4Var;
        this.c = eb4Var.b;
        c(eb4Var, z);
    }

    @Override // o9a
    public final int a() {
        return 0;
    }

    @Override // o9a
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            xd3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            bb4Var.c = this.a;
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
            byte[] h = this.b.h(this.e.a[i2]);
            xd3Var.c(h.length);
            xd3Var.c.put(h);
        }
        xd3Var.e = this.c[i2];
        xd3Var.setFlags(1);
        return -4;
    }

    public final void c(eb4 eb4Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = eb4Var;
        long[] jArr = eb4Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = ovc.b(jArr, j2, false);
            }
        } else {
            int b = ovc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // o9a
    public final boolean k() {
        return true;
    }

    @Override // o9a
    public final int p(long j) {
        int max = Math.max(this.h, ovc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // o9a
    public final void g() {
    }
}
