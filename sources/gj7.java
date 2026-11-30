// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gj7 implements k1a {
    public final long a;
    public final hj7[] b;
    public final int c;

    public gj7(long j, hj7[] hj7VarArr, int i) {
        this.a = j;
        this.b = hj7VarArr;
        this.c = i;
    }

    @Override // k1a
    public final boolean c() {
        return true;
    }

    @Override // k1a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // k1a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j1a e(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        hj7[] hj7VarArr = this.b;
        int length = hj7VarArr.length;
        m1a m1aVar = m1a.c;
        if (length == 0) {
            return new j1a(m1aVar, m1aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            p4c p4cVar = hj7VarArr[i2].b;
            int a = p4cVar.a(j);
            if (a == -1) {
                a = p4cVar.b(j);
            }
            long[] jArr = p4cVar.c;
            long[] jArr2 = p4cVar.f;
            if (a == -1) {
                return new j1a(m1aVar, m1aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < p4cVar.b - 1 && (b = p4cVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < hj7VarArr.length; i++) {
                    if (i != i2) {
                        p4c p4cVar2 = hj7VarArr[i].b;
                        long[] jArr3 = p4cVar2.c;
                        int a2 = p4cVar2.a(j3);
                        if (a2 == -1) {
                            a2 = p4cVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = p4cVar2.a(j5);
                            if (a3 == -1) {
                                a3 = p4cVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                m1a m1aVar2 = new m1a(j3, j6);
                return j5 != -9223372036854775807L ? new j1a(m1aVar2, m1aVar2) : new j1a(m1aVar2, new m1a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < hj7VarArr.length) {
        }
        m1a m1aVar22 = new m1a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // k1a
    public final long h() {
        return this.a;
    }
}
