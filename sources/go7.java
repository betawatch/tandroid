// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class go7 implements u7a {
    public final long a;
    public final ho7[] b;
    public final int c;

    public go7(long j, ho7[] ho7VarArr, int i) {
        this.a = j;
        this.b = ho7VarArr;
        this.c = i;
    }

    @Override // u7a
    public final boolean d() {
        return true;
    }

    @Override // u7a
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // u7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final t7a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        ho7[] ho7VarArr = this.b;
        int length = ho7VarArr.length;
        w7a w7aVar = w7a.c;
        if (length == 0) {
            return new t7a(w7aVar, w7aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            xbc xbcVar = ho7VarArr[i2].b;
            int a = xbcVar.a(j);
            if (a == -1) {
                a = xbcVar.b(j);
            }
            long[] jArr = xbcVar.c;
            long[] jArr2 = xbcVar.f;
            if (a == -1) {
                return new t7a(w7aVar, w7aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < xbcVar.b - 1 && (b = xbcVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < ho7VarArr.length; i++) {
                    if (i != i2) {
                        xbc xbcVar2 = ho7VarArr[i].b;
                        long[] jArr3 = xbcVar2.c;
                        int a2 = xbcVar2.a(j3);
                        if (a2 == -1) {
                            a2 = xbcVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = xbcVar2.a(j5);
                            if (a3 == -1) {
                                a3 = xbcVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                w7a w7aVar2 = new w7a(j3, j6);
                return j5 != -9223372036854775807L ? new t7a(w7aVar2, w7aVar2) : new t7a(w7aVar2, new w7a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < ho7VarArr.length) {
        }
        w7a w7aVar22 = new w7a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // u7a
    public final long h() {
        return this.a;
    }
}
