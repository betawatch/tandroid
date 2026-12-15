// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jo7 implements x7a {
    public final long a;
    public final ko7[] b;
    public final int c;

    public jo7(long j, ko7[] ko7VarArr, int i) {
        this.a = j;
        this.b = ko7VarArr;
        this.c = i;
    }

    @Override // x7a
    public final boolean d() {
        return true;
    }

    @Override // x7a
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // x7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w7a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        ko7[] ko7VarArr = this.b;
        int length = ko7VarArr.length;
        z7a z7aVar = z7a.c;
        if (length == 0) {
            return new w7a(z7aVar, z7aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            ecc eccVar = ko7VarArr[i2].b;
            int a = eccVar.a(j);
            if (a == -1) {
                a = eccVar.b(j);
            }
            long[] jArr = eccVar.c;
            long[] jArr2 = eccVar.f;
            if (a == -1) {
                return new w7a(z7aVar, z7aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < eccVar.b - 1 && (b = eccVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < ko7VarArr.length; i++) {
                    if (i != i2) {
                        ecc eccVar2 = ko7VarArr[i].b;
                        long[] jArr3 = eccVar2.c;
                        int a2 = eccVar2.a(j3);
                        if (a2 == -1) {
                            a2 = eccVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = eccVar2.a(j5);
                            if (a3 == -1) {
                                a3 = eccVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                z7a z7aVar2 = new z7a(j3, j6);
                return j5 != -9223372036854775807L ? new w7a(z7aVar2, z7aVar2) : new w7a(z7aVar2, new z7a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < ko7VarArr.length) {
        }
        z7a z7aVar22 = new z7a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // x7a
    public final long h() {
        return this.a;
    }
}
