// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class d84 implements u1a {
    public final fs4 a;
    public long[] c;
    public boolean d;
    public e84 e;
    public boolean f;
    public int h;
    public final vj2 b = new vj2((byte) 26);
    public long n = -9223372036854775807L;

    public d84(e84 e84Var, fs4 fs4Var, boolean z) {
        this.a = fs4Var;
        this.e = e84Var;
        this.c = e84Var.b;
        c(e84Var, z);
    }

    @Override // u1a
    public final int a() {
        return 0;
    }

    public final void c(e84 e84Var, boolean z) {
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
                this.h = gmc.b(jArr, j2, false);
            }
        } else {
            int b = gmc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // u1a
    public final boolean j() {
        return true;
    }

    @Override // u1a
    public final int o(long j) {
        int max = Math.max(this.h, gmc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // u1a
    public final int t(oq4 oq4Var, nc3 nc3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            nc3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            oq4Var.c = this.a;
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
            byte[] o = this.b.o(this.e.a[i2]);
            nc3Var.c(o.length);
            nc3Var.c.put(o);
        }
        nc3Var.e = this.c[i2];
        nc3Var.setFlags(1);
        return -4;
    }

    @Override // u1a
    public final void b() {
    }
}
