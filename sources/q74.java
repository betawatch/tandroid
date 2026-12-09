// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class q74 implements x0a {
    public final ur4 a;
    public long[] c;
    public boolean d;
    public r74 e;
    public boolean f;
    public int h;
    public final jj2 b = new jj2((byte) 26);
    public long n = -9223372036854775807L;

    public q74(r74 r74Var, ur4 ur4Var, boolean z) {
        this.a = ur4Var;
        this.e = r74Var;
        this.c = r74Var.b;
        b(r74Var, z);
    }

    @Override // x0a
    public final int a() {
        return 0;
    }

    public final void b(r74 r74Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = r74Var;
        long[] jArr = r74Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = wkc.b(jArr, j2, false);
            }
        } else {
            int b = wkc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // x0a
    public final boolean j() {
        return true;
    }

    @Override // x0a
    public final int n(long j) {
        int max = Math.max(this.h, wkc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // x0a
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            bc3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            dq4Var.c = this.a;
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
            byte[] k = this.b.k(this.e.a[i2]);
            bc3Var.b(k.length);
            bc3Var.c.put(k);
        }
        bc3Var.e = this.c[i2];
        bc3Var.setFlags(1);
        return -4;
    }

    @Override // x0a
    public final void f() {
    }
}
