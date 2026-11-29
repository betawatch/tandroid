// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bk7 implements s1a {
    public final long a;
    public final ck7[] b;
    public final int c;

    public bk7(long j, ck7[] ck7VarArr, int i) {
        this.a = j;
        this.b = ck7VarArr;
        this.c = i;
    }

    @Override // s1a
    public final boolean c() {
        return true;
    }

    @Override // s1a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // s1a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final r1a e(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        ck7[] ck7VarArr = this.b;
        int length = ck7VarArr.length;
        u1a u1aVar = u1a.c;
        if (length == 0) {
            return new r1a(u1aVar, u1aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            z4c z4cVar = ck7VarArr[i2].b;
            int a = z4cVar.a(j);
            if (a == -1) {
                a = z4cVar.b(j);
            }
            long[] jArr = z4cVar.c;
            long[] jArr2 = z4cVar.f;
            if (a == -1) {
                return new r1a(u1aVar, u1aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < z4cVar.b - 1 && (b = z4cVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < ck7VarArr.length; i++) {
                    if (i != i2) {
                        z4c z4cVar2 = ck7VarArr[i].b;
                        long[] jArr3 = z4cVar2.c;
                        int a2 = z4cVar2.a(j3);
                        if (a2 == -1) {
                            a2 = z4cVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = z4cVar2.a(j5);
                            if (a3 == -1) {
                                a3 = z4cVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                u1a u1aVar2 = new u1a(j3, j6);
                return j5 != -9223372036854775807L ? new r1a(u1aVar2, u1aVar2) : new r1a(u1aVar2, new u1a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < ck7VarArr.length) {
        }
        u1a u1aVar22 = new u1a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // s1a
    public final long h() {
        return this.a;
    }
}
