// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class or5 implements r2a {
    public final ed a;
    public final ed b;
    public long c;

    public or5(long j, long[] jArr, long[] jArr2) {
        ed edVar;
        ed edVar2;
        u0f.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            edVar = new ed(length, (byte) 9);
            this.a = edVar;
            edVar2 = new ed(length, (byte) 9);
            this.b = edVar2;
        } else {
            int i = length + 1;
            edVar = new ed(i, (byte) 9);
            this.a = edVar;
            edVar2 = new ed(i, (byte) 9);
            this.b = edVar2;
            edVar.X(0L);
            edVar2.X(0L);
        }
        edVar.Y(jArr);
        edVar2.Y(jArr2);
        this.c = j;
    }

    @Override // r2a
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // r2a
    public final boolean d() {
        return false;
    }

    @Override // r2a
    public final q2a e(long j) {
        ed edVar = this.b;
        if (edVar.b == 0) {
            t2a t2aVar = t2a.c;
            return new q2a(t2aVar, t2aVar);
        }
        int c = egc.c(edVar, j);
        long h0 = edVar.h0(c);
        ed edVar2 = this.a;
        t2a t2aVar2 = new t2a(h0, edVar2.h0(c));
        if (h0 == j || c == edVar.b - 1) {
            return new q2a(t2aVar2, t2aVar2);
        }
        int i = c + 1;
        return new q2a(t2aVar2, new t2a(edVar.h0(i), edVar2.h0(i)));
    }

    @Override // r2a
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        ed edVar = this.b;
        int i = edVar.b;
        ed edVar2 = this.a;
        if (i == 0 && j > 0) {
            edVar2.X(0L);
            edVar.X(0L);
        }
        edVar2.X(j2);
        edVar.X(j);
    }
}
