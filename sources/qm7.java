// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qm7 implements c6a {
    public final long a;
    public final rm7[] b;
    public final int c;

    public qm7(long j, rm7[] rm7VarArr, int i) {
        this.a = j;
        this.b = rm7VarArr;
        this.c = i;
    }

    @Override // c6a
    public final boolean c() {
        return true;
    }

    @Override // c6a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // c6a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b6a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        rm7[] rm7VarArr = this.b;
        int length = rm7VarArr.length;
        e6a e6aVar = e6a.c;
        if (length == 0) {
            return new b6a(e6aVar, e6aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            q9c q9cVar = rm7VarArr[i2].b;
            int a = q9cVar.a(j);
            if (a == -1) {
                a = q9cVar.b(j);
            }
            long[] jArr = q9cVar.c;
            long[] jArr2 = q9cVar.f;
            if (a == -1) {
                return new b6a(e6aVar, e6aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < q9cVar.b - 1 && (b = q9cVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < rm7VarArr.length; i++) {
                    if (i != i2) {
                        q9c q9cVar2 = rm7VarArr[i].b;
                        long[] jArr3 = q9cVar2.c;
                        int a2 = q9cVar2.a(j3);
                        if (a2 == -1) {
                            a2 = q9cVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = q9cVar2.a(j5);
                            if (a3 == -1) {
                                a3 = q9cVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                e6a e6aVar2 = new e6a(j3, j6);
                return j5 != -9223372036854775807L ? new b6a(e6aVar2, e6aVar2) : new b6a(e6aVar2, new e6a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < rm7VarArr.length) {
        }
        e6a e6aVar22 = new e6a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // c6a
    public final long h() {
        return this.a;
    }
}
