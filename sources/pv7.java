// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pv7 implements iha {
    public final long a;
    public final qv7[] b;
    public final int c;

    public pv7(long j, qv7[] qv7VarArr, int i) {
        this.a = j;
        this.b = qv7VarArr;
        this.c = i;
    }

    @Override // iha
    public final boolean c() {
        return true;
    }

    @Override // iha
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // iha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hha f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        qv7[] qv7VarArr = this.b;
        int length = qv7VarArr.length;
        kha khaVar = kha.c;
        if (length == 0) {
            return new hha(khaVar, khaVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            wmc wmcVar = qv7VarArr[i2].b;
            int a = wmcVar.a(j);
            if (a == -1) {
                a = wmcVar.b(j);
            }
            long[] jArr = wmcVar.c;
            long[] jArr2 = wmcVar.f;
            if (a == -1) {
                return new hha(khaVar, khaVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < wmcVar.b - 1 && (b = wmcVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < qv7VarArr.length; i++) {
                    if (i != i2) {
                        wmc wmcVar2 = qv7VarArr[i].b;
                        long[] jArr3 = wmcVar2.c;
                        int a2 = wmcVar2.a(j3);
                        if (a2 == -1) {
                            a2 = wmcVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = wmcVar2.a(j5);
                            if (a3 == -1) {
                                a3 = wmcVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                kha khaVar2 = new kha(j3, j6);
                return j5 != -9223372036854775807L ? new hha(khaVar2, khaVar2) : new hha(khaVar2, new kha(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < qv7VarArr.length) {
        }
        kha khaVar22 = new kha(j3, j62);
        return j5 != -9223372036854775807L ? new hha(khaVar22, khaVar22) : new hha(khaVar22, new kha(j5, j4));
    }

    @Override // iha
    public final long h() {
        return this.a;
    }
}
