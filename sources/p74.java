// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class p74 implements o0a {
    public final sr4 a;
    public long[] c;
    public boolean d;
    public q74 e;
    public boolean f;
    public int h;
    public final jj2 b = new jj2((byte) 26);
    public long n = -9223372036854775807L;

    public p74(q74 q74Var, sr4 sr4Var, boolean z) {
        this.a = sr4Var;
        this.e = q74Var;
        this.c = q74Var.b;
        b(q74Var, z);
    }

    @Override // o0a
    public final int a() {
        return 0;
    }

    public final void b(q74 q74Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = q74Var;
        long[] jArr = q74Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = nkc.b(jArr, j2, false);
            }
        } else {
            int b = nkc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // o0a
    public final boolean j() {
        return true;
    }

    @Override // o0a
    public final int n(long j) {
        int max = Math.max(this.h, nkc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // o0a
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            zb3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            bq4Var.c = this.a;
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
            byte[] u = this.b.u(this.e.a[i2]);
            zb3Var.b(u.length);
            zb3Var.c.put(u);
        }
        zb3Var.e = this.c[i2];
        zb3Var.setFlags(1);
        return -4;
    }

    @Override // o0a
    public final void f() {
    }
}
