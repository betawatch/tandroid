// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bv7 implements iga {
    public final long a;
    public final cv7[] b;
    public final int c;

    public bv7(long j, cv7[] cv7VarArr, int i) {
        this.a = j;
        this.b = cv7VarArr;
        this.c = i;
    }

    @Override // iga
    public final boolean c() {
        return true;
    }

    @Override // iga
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // iga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hga f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        cv7[] cv7VarArr = this.b;
        int length = cv7VarArr.length;
        kga kgaVar = kga.c;
        if (length == 0) {
            return new hga(kgaVar, kgaVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            mlc mlcVar = cv7VarArr[i2].b;
            int a = mlcVar.a(j);
            if (a == -1) {
                a = mlcVar.b(j);
            }
            long[] jArr = mlcVar.c;
            long[] jArr2 = mlcVar.f;
            if (a == -1) {
                return new hga(kgaVar, kgaVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < mlcVar.b - 1 && (b = mlcVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < cv7VarArr.length; i++) {
                    if (i != i2) {
                        mlc mlcVar2 = cv7VarArr[i].b;
                        long[] jArr3 = mlcVar2.c;
                        int a2 = mlcVar2.a(j3);
                        if (a2 == -1) {
                            a2 = mlcVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = mlcVar2.a(j5);
                            if (a3 == -1) {
                                a3 = mlcVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                kga kgaVar2 = new kga(j3, j6);
                return j5 != -9223372036854775807L ? new hga(kgaVar2, kgaVar2) : new hga(kgaVar2, new kga(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < cv7VarArr.length) {
        }
        kga kgaVar22 = new kga(j3, j62);
        return j5 != -9223372036854775807L ? new hga(kgaVar22, kgaVar22) : new hga(kgaVar22, new kga(j5, j4));
    }

    @Override // iga
    public final long h() {
        return this.a;
    }
}
