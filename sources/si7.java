// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class si7 implements qy9 {
    public final long a;
    public final ti7[] b;
    public final int c;

    public si7(long j, ti7[] ti7VarArr, int i) {
        this.a = j;
        this.b = ti7VarArr;
        this.c = i;
    }

    @Override // qy9
    public final boolean d() {
        return true;
    }

    @Override // qy9
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // qy9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final py9 f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        ti7[] ti7VarArr = this.b;
        int length = ti7VarArr.length;
        sy9 sy9Var = sy9.c;
        if (length == 0) {
            return new py9(sy9Var, sy9Var);
        }
        int i2 = this.c;
        if (i2 != -1) {
            q8f q8fVar = ti7VarArr[i2].b;
            int a = q8fVar.a(j);
            if (a == -1) {
                a = q8fVar.b(j);
            }
            long[] jArr = q8fVar.c;
            long[] jArr2 = q8fVar.f;
            if (a == -1) {
                return new py9(sy9Var, sy9Var);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < q8fVar.b - 1 && (b = q8fVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < ti7VarArr.length; i++) {
                    if (i != i2) {
                        q8f q8fVar2 = ti7VarArr[i].b;
                        long[] jArr3 = q8fVar2.c;
                        int a2 = q8fVar2.a(j3);
                        if (a2 == -1) {
                            a2 = q8fVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = q8fVar2.a(j5);
                            if (a3 == -1) {
                                a3 = q8fVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                sy9 sy9Var2 = new sy9(j3, j6);
                return j5 != -9223372036854775807L ? new py9(sy9Var2, sy9Var2) : new py9(sy9Var2, new sy9(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < ti7VarArr.length) {
        }
        sy9 sy9Var22 = new sy9(j3, j62);
        return j5 != -9223372036854775807L ? new py9(sy9Var22, sy9Var22) : new py9(sy9Var22, new sy9(j5, j4));
    }

    @Override // qy9
    public final long h() {
        return this.a;
    }
}
