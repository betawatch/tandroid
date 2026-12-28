// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n84 implements f1a {
    public final dt4 a;
    public long[] c;
    public boolean d;
    public o84 e;
    public boolean f;
    public int h;
    public final dy3 b = new dy3((byte) 3);
    public long n = -9223372036854775807L;

    public n84(o84 o84Var, dt4 dt4Var, boolean z) {
        this.a = dt4Var;
        this.e = o84Var;
        this.c = o84Var.b;
        b(o84Var, z);
    }

    @Override // f1a
    public final int a() {
        return 0;
    }

    public final void b(o84 o84Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = o84Var;
        long[] jArr = o84Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = t7f.b(jArr, j2, false);
            }
        } else {
            int b = t7f.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // f1a
    public final boolean d() {
        return true;
    }

    @Override // f1a
    public final int o(long j) {
        int max = Math.max(this.h, t7f.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // f1a
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            wb3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            dy3Var.c = this.a;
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
            wb3Var.b(m.length);
            wb3Var.c.put(m);
        }
        wb3Var.e = this.c[i2];
        wb3Var.setFlags(1);
        return -4;
    }

    @Override // f1a
    public final void e() {
    }
}
