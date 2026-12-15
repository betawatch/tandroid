// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mo7 implements a8a {
    public final long a;
    public final no7[] b;
    public final int c;

    public mo7(long j, no7[] no7VarArr, int i) {
        this.a = j;
        this.b = no7VarArr;
        this.c = i;
    }

    @Override // a8a
    public final boolean d() {
        return true;
    }

    @Override // a8a
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // a8a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z7a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        no7[] no7VarArr = this.b;
        int length = no7VarArr.length;
        c8a c8aVar = c8a.c;
        if (length == 0) {
            return new z7a(c8aVar, c8aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            icc iccVar = no7VarArr[i2].b;
            int a = iccVar.a(j);
            if (a == -1) {
                a = iccVar.b(j);
            }
            long[] jArr = iccVar.c;
            long[] jArr2 = iccVar.f;
            if (a == -1) {
                return new z7a(c8aVar, c8aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < iccVar.b - 1 && (b = iccVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < no7VarArr.length; i++) {
                    if (i != i2) {
                        icc iccVar2 = no7VarArr[i].b;
                        long[] jArr3 = iccVar2.c;
                        int a2 = iccVar2.a(j3);
                        if (a2 == -1) {
                            a2 = iccVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = iccVar2.a(j5);
                            if (a3 == -1) {
                                a3 = iccVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                c8a c8aVar2 = new c8a(j3, j6);
                return j5 != -9223372036854775807L ? new z7a(c8aVar2, c8aVar2) : new z7a(c8aVar2, new c8a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < no7VarArr.length) {
        }
        c8a c8aVar22 = new c8a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // a8a
    public final long h() {
        return this.a;
    }
}
