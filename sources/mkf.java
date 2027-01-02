// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mkf implements vy9 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public mkf(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = r4i.a(j3 - j2, j);
    }

    @Override // vy9
    public final long a() {
        return this.e;
    }

    @Override // vy9
    public final long b() {
        return this.d;
    }

    @Override // vy9
    public final long c(long j) {
        return this.a[ojf.f(this.b, j, true)];
    }

    @Override // qy9
    public final boolean d() {
        return true;
    }

    @Override // qy9
    public final boolean e() {
        return false;
    }

    @Override // qy9
    public final py9 f(long j) {
        long[] jArr = this.a;
        int f = ojf.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        sy9 sy9Var = new sy9(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new py9(sy9Var, sy9Var);
        }
        int i = f + 1;
        return new py9(sy9Var, new sy9(jArr[i], jArr2[i]));
    }

    @Override // vy9
    public final int g() {
        return this.f;
    }

    @Override // qy9
    public final long h() {
        return this.c;
    }
}
