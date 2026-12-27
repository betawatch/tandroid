// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bc4 implements v9a {
    public final bx4 a;
    public long[] c;
    public boolean d;
    public cc4 e;
    public boolean f;
    public int h;
    public final ea7 b = new ea7((byte) 29);
    public long n = -9223372036854775807L;

    public bc4(cc4 cc4Var, bx4 bx4Var, boolean z) {
        this.a = bx4Var;
        this.e = cc4Var;
        this.c = cc4Var.b;
        c(cc4Var, z);
    }

    @Override // v9a
    public final int a() {
        return 0;
    }

    public final void c(cc4 cc4Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = cc4Var;
        long[] jArr = cc4Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = ufe.b(jArr, j2, false);
            }
        } else {
            int b = ufe.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // v9a
    public final boolean j() {
        return true;
    }

    @Override // v9a
    public final int n(long j) {
        int max = Math.max(this.h, ufe.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // v9a
    public final int u(si4 si4Var, se3 se3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            se3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            si4Var.c = this.a;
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
            se3Var.b(i3.length);
            se3Var.c.put(i3);
        }
        se3Var.e = this.c[i2];
        se3Var.setFlags(1);
        return -4;
    }

    @Override // v9a
    public final void b() {
    }
}
