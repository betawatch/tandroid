// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o84 implements y2a {
    public final et4 a;
    public long[] c;
    public boolean d;
    public p84 e;
    public boolean f;
    public int h;
    public final ey3 b = new ey3((byte) 3);
    public long n = -9223372036854775807L;

    public o84(p84 p84Var, et4 et4Var, boolean z) {
        this.a = et4Var;
        this.e = p84Var;
        this.c = p84Var.b;
        b(p84Var, z);
    }

    @Override // y2a
    public final int a() {
        return 0;
    }

    public final void b(p84 p84Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = p84Var;
        long[] jArr = p84Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = lbf.b(jArr, j2, false);
            }
        } else {
            int b = lbf.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // y2a
    public final boolean d() {
        return true;
    }

    @Override // y2a
    public final int o(long j) {
        int max = Math.max(this.h, lbf.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // y2a
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            xb3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            ey3Var.c = this.a;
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
            byte[] m = this.b.m(this.e.a[i2]);
            xb3Var.b(m.length);
            xb3Var.c.put(m);
        }
        xb3Var.e = this.c[i2];
        xb3Var.setFlags(1);
        return -4;
    }

    @Override // y2a
    public final void e() {
    }
}
