// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class np7 implements b9a {
    public final long a;
    public final op7[] b;
    public final int c;

    public np7(long j, op7[] op7VarArr, int i) {
        this.a = j;
        this.b = op7VarArr;
        this.c = i;
    }

    @Override // b9a
    public final boolean d() {
        return true;
    }

    @Override // b9a
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // b9a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a9a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        op7[] op7VarArr = this.b;
        int length = op7VarArr.length;
        d9a d9aVar = d9a.c;
        if (length == 0) {
            return new a9a(d9aVar, d9aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            f0f f0fVar = op7VarArr[i2].b;
            int a = f0fVar.a(j);
            if (a == -1) {
                a = f0fVar.b(j);
            }
            long[] jArr = f0fVar.c;
            long[] jArr2 = f0fVar.f;
            if (a == -1) {
                return new a9a(d9aVar, d9aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < f0fVar.b - 1 && (b = f0fVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < op7VarArr.length; i++) {
                    if (i != i2) {
                        f0f f0fVar2 = op7VarArr[i].b;
                        long[] jArr3 = f0fVar2.c;
                        int a2 = f0fVar2.a(j3);
                        if (a2 == -1) {
                            a2 = f0fVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = f0fVar2.a(j5);
                            if (a3 == -1) {
                                a3 = f0fVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                d9a d9aVar2 = new d9a(j3, j6);
                return j5 != -9223372036854775807L ? new a9a(d9aVar2, d9aVar2) : new a9a(d9aVar2, new d9a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < op7VarArr.length) {
        }
        d9a d9aVar22 = new d9a(j3, j62);
        return j5 != -9223372036854775807L ? new a9a(d9aVar22, d9aVar22) : new a9a(d9aVar22, new d9a(j5, j4));
    }

    @Override // b9a
    public final long h() {
        return this.a;
    }
}
