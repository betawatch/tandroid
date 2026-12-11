// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jn7 implements q6a {
    public final long a;
    public final kn7[] b;
    public final int c;

    public jn7(long j, kn7[] kn7VarArr, int i) {
        this.a = j;
        this.b = kn7VarArr;
        this.c = i;
    }

    @Override // q6a
    public final boolean c() {
        return true;
    }

    @Override // q6a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // q6a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p6a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        kn7[] kn7VarArr = this.b;
        int length = kn7VarArr.length;
        s6a s6aVar = s6a.c;
        if (length == 0) {
            return new p6a(s6aVar, s6aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            eac eacVar = kn7VarArr[i2].b;
            int a = eacVar.a(j);
            if (a == -1) {
                a = eacVar.b(j);
            }
            long[] jArr = eacVar.c;
            long[] jArr2 = eacVar.f;
            if (a == -1) {
                return new p6a(s6aVar, s6aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < eacVar.b - 1 && (b = eacVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < kn7VarArr.length; i++) {
                    if (i != i2) {
                        eac eacVar2 = kn7VarArr[i].b;
                        long[] jArr3 = eacVar2.c;
                        int a2 = eacVar2.a(j3);
                        if (a2 == -1) {
                            a2 = eacVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = eacVar2.a(j5);
                            if (a3 == -1) {
                                a3 = eacVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                s6a s6aVar2 = new s6a(j3, j6);
                return j5 != -9223372036854775807L ? new p6a(s6aVar2, s6aVar2) : new p6a(s6aVar2, new s6a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < kn7VarArr.length) {
        }
        s6a s6aVar22 = new s6a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // q6a
    public final long h() {
        return this.a;
    }
}
