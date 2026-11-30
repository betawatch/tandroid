// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ik7 implements r2a {
    public final long a;
    public final jk7[] b;
    public final int c;

    public ik7(long j, jk7[] jk7VarArr, int i) {
        this.a = j;
        this.b = jk7VarArr;
        this.c = i;
    }

    @Override // r2a
    public final boolean c() {
        return true;
    }

    @Override // r2a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // r2a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q2a e(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        jk7[] jk7VarArr = this.b;
        int length = jk7VarArr.length;
        t2a t2aVar = t2a.c;
        if (length == 0) {
            return new q2a(t2aVar, t2aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            w5c w5cVar = jk7VarArr[i2].b;
            int a = w5cVar.a(j);
            if (a == -1) {
                a = w5cVar.b(j);
            }
            long[] jArr = w5cVar.c;
            long[] jArr2 = w5cVar.f;
            if (a == -1) {
                return new q2a(t2aVar, t2aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < w5cVar.b - 1 && (b = w5cVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < jk7VarArr.length; i++) {
                    if (i != i2) {
                        w5c w5cVar2 = jk7VarArr[i].b;
                        long[] jArr3 = w5cVar2.c;
                        int a2 = w5cVar2.a(j3);
                        if (a2 == -1) {
                            a2 = w5cVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = w5cVar2.a(j5);
                            if (a3 == -1) {
                                a3 = w5cVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                t2a t2aVar2 = new t2a(j3, j6);
                return j5 != -9223372036854775807L ? new q2a(t2aVar2, t2aVar2) : new q2a(t2aVar2, new t2a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < jk7VarArr.length) {
        }
        t2a t2aVar22 = new t2a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // r2a
    public final long h() {
        return this.a;
    }
}
