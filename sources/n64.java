// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class n64 implements ux9 {
    public final jq4 a;
    public long[] c;
    public boolean d;
    public o64 e;
    public boolean f;
    public int h;
    public final ni2 b = new ni2((byte) 27);
    public long n = -9223372036854775807L;

    public n64(o64 o64Var, jq4 jq4Var, boolean z) {
        this.a = jq4Var;
        this.e = o64Var;
        this.c = o64Var.b;
        b(o64Var, z);
    }

    @Override // ux9
    public final int a() {
        return 0;
    }

    public final void b(o64 o64Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = o64Var;
        long[] jArr = o64Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = mhc.b(jArr, j2, false);
            }
        } else {
            int b = mhc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // ux9
    public final boolean i() {
        return true;
    }

    @Override // ux9
    public final int m(long j) {
        int max = Math.max(this.h, mhc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // ux9
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            ya3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            jl4Var.c = this.a;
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
            byte[] p = this.b.p(this.e.a[i2]);
            ya3Var.b(p.length);
            ya3Var.c.put(p);
        }
        ya3Var.e = this.c[i2];
        ya3Var.setFlags(1);
        return -4;
    }

    @Override // ux9
    public final void g() {
    }
}
