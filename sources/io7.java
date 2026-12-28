// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class io7 implements f7a {
    public final long a;
    public final jo7[] b;
    public final int c;

    public io7(long j, jo7[] jo7VarArr, int i) {
        this.a = j;
        this.b = jo7VarArr;
        this.c = i;
    }

    @Override // f7a
    public final boolean d() {
        return true;
    }

    @Override // f7a
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // f7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e7a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        jo7[] jo7VarArr = this.b;
        int length = jo7VarArr.length;
        h7a h7aVar = h7a.c;
        if (length == 0) {
            return new e7a(h7aVar, h7aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            bxe bxeVar = jo7VarArr[i2].b;
            int a = bxeVar.a(j);
            if (a == -1) {
                a = bxeVar.b(j);
            }
            long[] jArr = bxeVar.c;
            long[] jArr2 = bxeVar.f;
            if (a == -1) {
                return new e7a(h7aVar, h7aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < bxeVar.b - 1 && (b = bxeVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < jo7VarArr.length; i++) {
                    if (i != i2) {
                        bxe bxeVar2 = jo7VarArr[i].b;
                        long[] jArr3 = bxeVar2.c;
                        int a2 = bxeVar2.a(j3);
                        if (a2 == -1) {
                            a2 = bxeVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = bxeVar2.a(j5);
                            if (a3 == -1) {
                                a3 = bxeVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                h7a h7aVar2 = new h7a(j3, j6);
                return j5 != -9223372036854775807L ? new e7a(h7aVar2, h7aVar2) : new e7a(h7aVar2, new h7a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < jo7VarArr.length) {
        }
        h7a h7aVar22 = new h7a(j3, j62);
        return j5 != -9223372036854775807L ? new e7a(h7aVar22, h7aVar22) : new e7a(h7aVar22, new h7a(j5, j4));
    }

    @Override // f7a
    public final long h() {
        return this.a;
    }
}
