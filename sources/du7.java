// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class du7 implements sfa {
    public final long a;
    public final eu7[] b;
    public final int c;

    public du7(long j, eu7[] eu7VarArr, int i) {
        this.a = j;
        this.b = eu7VarArr;
        this.c = i;
    }

    @Override // sfa
    public final boolean c() {
        return true;
    }

    @Override // sfa
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // sfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rfa f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        eu7[] eu7VarArr = this.b;
        int length = eu7VarArr.length;
        ufa ufaVar = ufa.c;
        if (length == 0) {
            return new rfa(ufaVar, ufaVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            skc skcVar = eu7VarArr[i2].b;
            int a = skcVar.a(j);
            if (a == -1) {
                a = skcVar.b(j);
            }
            long[] jArr = skcVar.c;
            long[] jArr2 = skcVar.f;
            if (a == -1) {
                return new rfa(ufaVar, ufaVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < skcVar.b - 1 && (b = skcVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < eu7VarArr.length; i++) {
                    if (i != i2) {
                        skc skcVar2 = eu7VarArr[i].b;
                        long[] jArr3 = skcVar2.c;
                        int a2 = skcVar2.a(j3);
                        if (a2 == -1) {
                            a2 = skcVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = skcVar2.a(j5);
                            if (a3 == -1) {
                                a3 = skcVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                ufa ufaVar2 = new ufa(j3, j6);
                return j5 != -9223372036854775807L ? new rfa(ufaVar2, ufaVar2) : new rfa(ufaVar2, new ufa(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < eu7VarArr.length) {
        }
        ufa ufaVar22 = new ufa(j3, j62);
        return j5 != -9223372036854775807L ? new rfa(ufaVar22, ufaVar22) : new rfa(ufaVar22, new ufa(j5, j4));
    }

    @Override // sfa
    public final long h() {
        return this.a;
    }
}
