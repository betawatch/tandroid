// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v44 implements ss9 {
    public final wo4 a;
    public long[] c;
    public boolean d;
    public w44 e;
    public boolean f;
    public int h;
    public final cu3 b = new cu3((byte) 4);
    public long n = -9223372036854775807L;

    public v44(w44 w44Var, wo4 wo4Var, boolean z) {
        this.a = wo4Var;
        this.e = w44Var;
        this.c = w44Var.b;
        b(w44Var, z);
    }

    @Override // ss9
    public final int a() {
        return 0;
    }

    public final void b(w44 w44Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = w44Var;
        long[] jArr = w44Var.b;
        this.c = jArr;
        long j3 = this.n;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = ojf.b(jArr, j2, false);
            }
        } else {
            int b = ojf.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.n = j;
        }
    }

    @Override // ss9
    public final boolean j() {
        return true;
    }

    @Override // ss9
    public final int n(long j) {
        int max = Math.max(this.h, ojf.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // ss9
    public final int o(nf3 nf3Var, d93 d93Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            d93Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            nf3Var.c = this.a;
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
            byte[] x = this.b.x(this.e.a[i2]);
            d93Var.c(x.length);
            d93Var.c.put(x);
        }
        d93Var.e = this.c[i2];
        d93Var.setFlags(1);
        return -4;
    }

    @Override // ss9
    public final void e() {
    }
}
