// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ls5 implements t3a {
    public final dd a;
    public final dd b;
    public long c;

    public ls5(long j, long[] jArr, long[] jArr2) {
        dd ddVar;
        dd ddVar2;
        x1f.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            ddVar = new dd(length, (byte) 9);
            this.a = ddVar;
            ddVar2 = new dd(length, (byte) 9);
            this.b = ddVar2;
        } else {
            int i = length + 1;
            ddVar = new dd(i, (byte) 9);
            this.a = ddVar;
            ddVar2 = new dd(i, (byte) 9);
            this.b = ddVar2;
            ddVar.Y(0L);
            ddVar2.Y(0L);
        }
        ddVar.Z(jArr);
        ddVar2.Z(jArr2);
        this.c = j;
    }

    @Override // t3a
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // t3a
    public final boolean d() {
        return false;
    }

    @Override // t3a
    public final s3a e(long j) {
        dd ddVar = this.b;
        if (ddVar.b == 0) {
            v3a v3aVar = v3a.c;
            return new s3a(v3aVar, v3aVar);
        }
        int c = jhc.c(ddVar, j);
        long h0 = ddVar.h0(c);
        dd ddVar2 = this.a;
        v3a v3aVar2 = new v3a(h0, ddVar2.h0(c));
        if (h0 == j || c == ddVar.b - 1) {
            return new s3a(v3aVar2, v3aVar2);
        }
        int i = c + 1;
        return new s3a(v3aVar2, new v3a(ddVar.h0(i), ddVar2.h0(i)));
    }

    @Override // t3a
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        dd ddVar = this.b;
        int i = ddVar.b;
        dd ddVar2 = this.a;
        if (i == 0 && j > 0) {
            ddVar2.Y(0L);
            ddVar.Y(0L);
        }
        ddVar2.Y(j2);
        ddVar.Y(j);
    }
}
