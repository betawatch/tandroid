// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ko7 implements y7a {
    public final long a;
    public final lo7[] b;
    public final int c;

    public ko7(long j, lo7[] lo7VarArr, int i) {
        this.a = j;
        this.b = lo7VarArr;
        this.c = i;
    }

    @Override // y7a
    public final boolean d() {
        return true;
    }

    @Override // y7a
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // y7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final x7a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        lo7[] lo7VarArr = this.b;
        int length = lo7VarArr.length;
        a8a a8aVar = a8a.c;
        if (length == 0) {
            return new x7a(a8aVar, a8aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            gcc gccVar = lo7VarArr[i2].b;
            int a = gccVar.a(j);
            if (a == -1) {
                a = gccVar.b(j);
            }
            long[] jArr = gccVar.c;
            long[] jArr2 = gccVar.f;
            if (a == -1) {
                return new x7a(a8aVar, a8aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < gccVar.b - 1 && (b = gccVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < lo7VarArr.length; i++) {
                    if (i != i2) {
                        gcc gccVar2 = lo7VarArr[i].b;
                        long[] jArr3 = gccVar2.c;
                        int a2 = gccVar2.a(j3);
                        if (a2 == -1) {
                            a2 = gccVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = gccVar2.a(j5);
                            if (a3 == -1) {
                                a3 = gccVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                a8a a8aVar2 = new a8a(j3, j6);
                return j5 != -9223372036854775807L ? new x7a(a8aVar2, a8aVar2) : new x7a(a8aVar2, new a8a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < lo7VarArr.length) {
        }
        a8a a8aVar22 = new a8a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // y7a
    public final long h() {
        return this.a;
    }
}
