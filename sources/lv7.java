// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lv7 implements aha {
    public final long a;
    public final mv7[] b;
    public final int c;

    public lv7(long j, mv7[] mv7VarArr, int i) {
        this.a = j;
        this.b = mv7VarArr;
        this.c = i;
    }

    @Override // aha
    public final boolean c() {
        return true;
    }

    @Override // aha
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // aha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zga e(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        mv7[] mv7VarArr = this.b;
        int length = mv7VarArr.length;
        cha chaVar = cha.c;
        if (length == 0) {
            return new zga(chaVar, chaVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            a6e a6eVar = mv7VarArr[i2].b;
            int a = a6eVar.a(j);
            if (a == -1) {
                a = a6eVar.b(j);
            }
            long[] jArr = a6eVar.c;
            long[] jArr2 = a6eVar.f;
            if (a == -1) {
                return new zga(chaVar, chaVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < a6eVar.b - 1 && (b = a6eVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < mv7VarArr.length; i++) {
                    if (i != i2) {
                        a6e a6eVar2 = mv7VarArr[i].b;
                        long[] jArr3 = a6eVar2.c;
                        int a2 = a6eVar2.a(j3);
                        if (a2 == -1) {
                            a2 = a6eVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = a6eVar2.a(j5);
                            if (a3 == -1) {
                                a3 = a6eVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                cha chaVar2 = new cha(j3, j6);
                return j5 != -9223372036854775807L ? new zga(chaVar2, chaVar2) : new zga(chaVar2, new cha(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < mv7VarArr.length) {
        }
        cha chaVar22 = new cha(j3, j62);
        return j5 != -9223372036854775807L ? new zga(chaVar22, chaVar22) : new zga(chaVar22, new cha(j5, j4));
    }

    @Override // aha
    public final long h() {
        return this.a;
    }
}
