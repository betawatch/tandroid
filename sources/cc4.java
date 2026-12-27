// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cc4 implements uaa {
    public final cx4 a;
    public long[] c;
    public boolean d;
    public dc4 e;
    public boolean f;
    public int h;
    public final sa7 b = new sa7((byte) 29);
    public long n = -9223372036854775807L;

    public cc4(dc4 dc4Var, cx4 cx4Var, boolean z) {
        this.a = cx4Var;
        this.e = dc4Var;
        this.c = dc4Var.b;
        c(dc4Var, z);
    }

    @Override // uaa
    public final int a() {
        return 0;
    }

    public final void c(dc4 dc4Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = dc4Var;
        long[] jArr = dc4Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = ghe.b(jArr, j2, false);
            }
        } else {
            int b = ghe.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // uaa
    public final boolean j() {
        return true;
    }

    @Override // uaa
    public final int n(long j) {
        int max = Math.max(this.h, ghe.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // uaa
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            te3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            ti4Var.c = this.a;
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
            byte[] i3 = this.b.i(this.e.a[i2]);
            te3Var.b(i3.length);
            te3Var.c.put(i3);
        }
        te3Var.e = this.c[i2];
        te3Var.setFlags(1);
        return -4;
    }

    @Override // uaa
    public final void b() {
    }
}
