// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jl7 implements t3a {
    public final long a;
    public final kl7[] b;
    public final int c;

    public jl7(long j, kl7[] kl7VarArr, int i) {
        this.a = j;
        this.b = kl7VarArr;
        this.c = i;
    }

    @Override // t3a
    public final boolean c() {
        return true;
    }

    @Override // t3a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // t3a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final s3a e(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        kl7[] kl7VarArr = this.b;
        int length = kl7VarArr.length;
        v3a v3aVar = v3a.c;
        if (length == 0) {
            return new s3a(v3aVar, v3aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            b7c b7cVar = kl7VarArr[i2].b;
            int a = b7cVar.a(j);
            if (a == -1) {
                a = b7cVar.b(j);
            }
            long[] jArr = b7cVar.c;
            long[] jArr2 = b7cVar.f;
            if (a == -1) {
                return new s3a(v3aVar, v3aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < b7cVar.b - 1 && (b = b7cVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < kl7VarArr.length; i++) {
                    if (i != i2) {
                        b7c b7cVar2 = kl7VarArr[i].b;
                        long[] jArr3 = b7cVar2.c;
                        int a2 = b7cVar2.a(j3);
                        if (a2 == -1) {
                            a2 = b7cVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = b7cVar2.a(j5);
                            if (a3 == -1) {
                                a3 = b7cVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                v3a v3aVar2 = new v3a(j3, j6);
                return j5 != -9223372036854775807L ? new s3a(v3aVar2, v3aVar2) : new s3a(v3aVar2, new v3a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < kl7VarArr.length) {
        }
        v3a v3aVar22 = new v3a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // t3a
    public final long h() {
        return this.a;
    }
}
