// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class km7 implements s5a {
    public final long a;
    public final lm7[] b;
    public final int c;

    public km7(long j, lm7[] lm7VarArr, int i) {
        this.a = j;
        this.b = lm7VarArr;
        this.c = i;
    }

    @Override // s5a
    public final boolean c() {
        return true;
    }

    @Override // s5a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // s5a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final r5a e(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        lm7[] lm7VarArr = this.b;
        int length = lm7VarArr.length;
        u5a u5aVar = u5a.c;
        if (length == 0) {
            return new r5a(u5aVar, u5aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            k9c k9cVar = lm7VarArr[i2].b;
            int a = k9cVar.a(j);
            if (a == -1) {
                a = k9cVar.b(j);
            }
            long[] jArr = k9cVar.c;
            long[] jArr2 = k9cVar.f;
            if (a == -1) {
                return new r5a(u5aVar, u5aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < k9cVar.b - 1 && (b = k9cVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < lm7VarArr.length; i++) {
                    if (i != i2) {
                        k9c k9cVar2 = lm7VarArr[i].b;
                        long[] jArr3 = k9cVar2.c;
                        int a2 = k9cVar2.a(j3);
                        if (a2 == -1) {
                            a2 = k9cVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = k9cVar2.a(j5);
                            if (a3 == -1) {
                                a3 = k9cVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                u5a u5aVar2 = new u5a(j3, j6);
                return j5 != -9223372036854775807L ? new r5a(u5aVar2, u5aVar2) : new r5a(u5aVar2, new u5a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < lm7VarArr.length) {
        }
        u5a u5aVar22 = new u5a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // s5a
    public final long h() {
        return this.a;
    }
}
