// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class i74 implements rz9 {
    public final mr4 a;
    public long[] c;
    public boolean d;
    public j74 e;
    public boolean f;
    public int h;
    public final aj2 b = new aj2((byte) 27);
    public long n = -9223372036854775807L;

    public i74(j74 j74Var, mr4 mr4Var, boolean z) {
        this.a = mr4Var;
        this.e = j74Var;
        this.c = j74Var.b;
        b(j74Var, z);
    }

    @Override // rz9
    public final int a() {
        return 0;
    }

    public final void b(j74 j74Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = j74Var;
        long[] jArr = j74Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = wjc.b(jArr, j2, false);
            }
        } else {
            int b = wjc.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // rz9
    public final boolean i() {
        return true;
    }

    @Override // rz9
    public final int m(long j) {
        int max = Math.max(this.h, wjc.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // rz9
    public final int p(nm4 nm4Var, rb3 rb3Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            rb3Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            nm4Var.c = this.a;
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
            byte[] v = this.b.v(this.e.a[i2]);
            rb3Var.b(v.length);
            rb3Var.c.put(v);
        }
        rb3Var.e = this.c[i2];
        rb3Var.setFlags(1);
        return -4;
    }

    @Override // rz9
    public final void g() {
    }
}
