// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class op7 implements v9a {
    public final long a;
    public final pp7[] b;
    public final int c;

    public op7(long j, pp7[] pp7VarArr, int i) {
        this.a = j;
        this.b = pp7VarArr;
        this.c = i;
    }

    @Override // v9a
    public final boolean d() {
        return true;
    }

    @Override // v9a
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // v9a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final u9a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        pp7[] pp7VarArr = this.b;
        int length = pp7VarArr.length;
        x9a x9aVar = x9a.c;
        if (length == 0) {
            return new u9a(x9aVar, x9aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            xec xecVar = pp7VarArr[i2].b;
            int a = xecVar.a(j);
            if (a == -1) {
                a = xecVar.b(j);
            }
            long[] jArr = xecVar.c;
            long[] jArr2 = xecVar.f;
            if (a == -1) {
                return new u9a(x9aVar, x9aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < xecVar.b - 1 && (b = xecVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < pp7VarArr.length; i++) {
                    if (i != i2) {
                        xec xecVar2 = pp7VarArr[i].b;
                        long[] jArr3 = xecVar2.c;
                        int a2 = xecVar2.a(j3);
                        if (a2 == -1) {
                            a2 = xecVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = xecVar2.a(j5);
                            if (a3 == -1) {
                                a3 = xecVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                x9a x9aVar2 = new x9a(j3, j6);
                return j5 != -9223372036854775807L ? new u9a(x9aVar2, x9aVar2) : new u9a(x9aVar2, new x9a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < pp7VarArr.length) {
        }
        x9a x9aVar22 = new x9a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // v9a
    public final long h() {
        return this.a;
    }
}
