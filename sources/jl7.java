// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class jl7 implements u3a {
    public final long a;
    public final kl7[] b;
    public final int c;

    public jl7(long j, kl7[] kl7VarArr, int i) {
        this.a = j;
        this.b = kl7VarArr;
        this.c = i;
    }

    @Override // u3a
    public final boolean c() {
        return true;
    }

    @Override // u3a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // u3a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final t3a e(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        kl7[] kl7VarArr = this.b;
        int length = kl7VarArr.length;
        w3a w3aVar = w3a.c;
        if (length == 0) {
            return new t3a(w3aVar, w3aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            d7c d7cVar = kl7VarArr[i2].b;
            int a = d7cVar.a(j);
            if (a == -1) {
                a = d7cVar.b(j);
            }
            long[] jArr = d7cVar.c;
            long[] jArr2 = d7cVar.f;
            if (a == -1) {
                return new t3a(w3aVar, w3aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < d7cVar.b - 1 && (b = d7cVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < kl7VarArr.length; i++) {
                    if (i != i2) {
                        d7c d7cVar2 = kl7VarArr[i].b;
                        long[] jArr3 = d7cVar2.c;
                        int a2 = d7cVar2.a(j3);
                        if (a2 == -1) {
                            a2 = d7cVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = d7cVar2.a(j5);
                            if (a3 == -1) {
                                a3 = d7cVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                w3a w3aVar2 = new w3a(j3, j6);
                return j5 != -9223372036854775807L ? new t3a(w3aVar2, w3aVar2) : new t3a(w3aVar2, new w3a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < kl7VarArr.length) {
        }
        w3a w3aVar22 = new w3a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // u3a
    public final long h() {
        return this.a;
    }
}
