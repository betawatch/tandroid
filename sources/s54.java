// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class s54 implements rw9 {
    public final np4 a;
    public long[] c;
    public boolean d;
    public t54 e;
    public boolean f;
    public int h;
    public final vz6 b = new vz6((byte) 25);
    public long n = -9223372036854775807L;

    public s54(t54 t54Var, np4 np4Var, boolean z) {
        this.a = np4Var;
        this.e = t54Var;
        this.c = t54Var.b;
        b(t54Var, z);
    }

    @Override // rw9
    public final int a() {
        return 0;
    }

    public final void b(t54 t54Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = t54Var;
        long[] jArr = t54Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = egc.b(jArr, j2, false);
            }
        } else {
            int b = egc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // rw9
    public final int h(ao4 ao4Var, ea3 ea3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            ea3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            ao4Var.c = this.a;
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
            byte[] t = this.b.t(this.e.a[i2]);
            ea3Var.c(t.length);
            ea3Var.c.put(t);
        }
        ea3Var.e = this.c[i2];
        ea3Var.setFlags(1);
        return -4;
    }

    @Override // rw9
    public final boolean j() {
        return true;
    }

    @Override // rw9
    public final int n(long j) {
        int max = Math.max(this.h, egc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // rw9
    public final void g() {
    }
}
