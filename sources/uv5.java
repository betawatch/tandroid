// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uv5 implements x7a {
    public final qd a;
    public final qd b;
    public long c;

    public uv5(long j, long[] jArr, long[] jArr2) {
        qd qdVar;
        qd qdVar2;
        k7f.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            qdVar = new qd(length, (byte) 9);
            this.a = qdVar;
            qdVar2 = new qd(length, (byte) 9);
            this.b = qdVar2;
        } else {
            int i = length + 1;
            qdVar = new qd(i, (byte) 9);
            this.a = qdVar;
            qdVar2 = new qd(i, (byte) 9);
            this.b = qdVar2;
            qdVar.W(0L);
            qdVar2.W(0L);
        }
        qdVar.X(jArr);
        qdVar2.X(jArr2);
        this.c = j;
    }

    @Override // x7a
    public final boolean d() {
        return this.b.b > 0;
    }

    @Override // x7a
    public final boolean e() {
        return false;
    }

    @Override // x7a
    public final w7a f(long j) {
        qd qdVar = this.b;
        if (qdVar.b == 0) {
            z7a z7aVar = z7a.c;
            return new w7a(z7aVar, z7aVar);
        }
        int c = nmc.c(qdVar, j);
        long g0 = qdVar.g0(c);
        qd qdVar2 = this.a;
        z7a z7aVar2 = new z7a(g0, qdVar2.g0(c));
        if (g0 == j || c == qdVar.b - 1) {
            return new w7a(z7aVar2, z7aVar2);
        }
        int i = c + 1;
        return new w7a(z7aVar2, new z7a(qdVar.g0(i), qdVar2.g0(i)));
    }

    @Override // x7a
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        qd qdVar = this.b;
        int i = qdVar.b;
        qd qdVar2 = this.a;
        if (i == 0 && j > 0) {
            qdVar2.W(0L);
            qdVar.W(0L);
        }
        qdVar2.W(j2);
        qdVar.W(j);
    }
}
