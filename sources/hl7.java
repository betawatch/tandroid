// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hl7 implements a3a {
    public final long a;
    public final il7[] b;
    public final int c;

    public hl7(long j, il7[] il7VarArr, int i) {
        this.a = j;
        this.b = il7VarArr;
        this.c = i;
    }

    @Override // a3a
    public final boolean d() {
        return true;
    }

    @Override // a3a
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // a3a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z2a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        il7[] il7VarArr = this.b;
        int length = il7VarArr.length;
        c3a c3aVar = c3a.c;
        if (length == 0) {
            return new z2a(c3aVar, c3aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            n8f n8fVar = il7VarArr[i2].b;
            int a = n8fVar.a(j);
            if (a == -1) {
                a = n8fVar.b(j);
            }
            long[] jArr = n8fVar.c;
            long[] jArr2 = n8fVar.f;
            if (a == -1) {
                return new z2a(c3aVar, c3aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < n8fVar.b - 1 && (b = n8fVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < il7VarArr.length; i++) {
                    if (i != i2) {
                        n8f n8fVar2 = il7VarArr[i].b;
                        long[] jArr3 = n8fVar2.c;
                        int a2 = n8fVar2.a(j3);
                        if (a2 == -1) {
                            a2 = n8fVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = n8fVar2.a(j5);
                            if (a3 == -1) {
                                a3 = n8fVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                c3a c3aVar2 = new c3a(j3, j6);
                return j5 != -9223372036854775807L ? new z2a(c3aVar2, c3aVar2) : new z2a(c3aVar2, new c3a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < il7VarArr.length) {
        }
        c3a c3aVar22 = new c3a(j3, j62);
        return j5 != -9223372036854775807L ? new z2a(c3aVar22, c3aVar22) : new z2a(c3aVar22, new c3a(j5, j4));
    }

    @Override // a3a
    public final long h() {
        return this.a;
    }
}
