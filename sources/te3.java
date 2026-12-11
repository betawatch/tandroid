// default package

import java.io.EOFException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class te3 implements ry7 {
    public final qy7 a;
    public final long b;
    public final long c;
    public final dlb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public te3(dlb dlbVar, long j, long j2, long j3, long j4, boolean z) {
        g5f.f(j >= 0 && j2 > j);
        this.d = dlbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new qy7();
    }

    @Override // ry7
    public final q6a C() {
        if (this.f != 0) {
            return new se3(this);
        }
        return null;
    }

    @Override // ry7
    public final void h0(long j) {
        this.n = nkc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // ry7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long o(kd3 kd3Var) {
        long j;
        qy7 qy7Var;
        ?? r14;
        long j2;
        long j3;
        qy7 qy7Var2;
        long j4;
        long j5;
        byte b = this.e;
        long j6 = this.c;
        qy7 qy7Var3 = this.a;
        if (b == 0) {
            j = 0;
            qy7Var = qy7Var3;
            long j7 = kd3Var.d;
            this.h = j7;
            this.e = (byte) 1;
            long j8 = j6 - 65307;
            if (j8 > j7) {
                return j8;
            }
            r14 = 0;
        } else if (b != 1) {
            if (b == 2) {
                long j9 = this.r;
                long j10 = this.s;
                if (j9 == j10) {
                    qy7Var2 = qy7Var3;
                    j5 = -1;
                    j4 = -1;
                } else {
                    long j11 = kd3Var.d;
                    if (qy7Var3.b(kd3Var, j10)) {
                        qy7Var3.a(kd3Var, false);
                        kd3Var.f = 0;
                        long j12 = this.n;
                        long j13 = qy7Var3.b;
                        long j14 = j12 - j13;
                        j3 = 2;
                        int i = qy7Var3.d + qy7Var3.e;
                        if (0 > j14 || j14 >= 72000) {
                            if (j14 < 0) {
                                this.s = j11;
                                this.x = j13;
                            } else {
                                this.r = kd3Var.d + i;
                                this.w = j13;
                            }
                            long j15 = this.s;
                            long j16 = this.r;
                            if (j15 - j16 < 100000) {
                                this.s = j16;
                                qy7Var2 = qy7Var3;
                                j4 = -1;
                                j5 = j16;
                            } else {
                                qy7Var2 = qy7Var3;
                                j4 = -1;
                                j5 = nkc.j((((j15 - j16) * j14) / (this.x - this.w)) + (kd3Var.d - (i * (j14 <= 0 ? 2L : 1L))), j16, j15 - 1);
                            }
                        } else {
                            qy7Var2 = qy7Var3;
                            j5 = -1;
                            j4 = -1;
                        }
                        if (j5 == j4) {
                            return j5;
                        }
                        this.e = (byte) 3;
                    } else {
                        j5 = this.r;
                        if (j5 == j11) {
                            fu3.d("No ogg page can be found.");
                            return 0L;
                        }
                        qy7Var2 = qy7Var3;
                        j4 = -1;
                    }
                }
                j3 = 2;
                if (j5 == j4) {
                }
            } else {
                if (b != 3) {
                    if (b == 4) {
                        return -1L;
                    }
                    xpb.b();
                    return 0L;
                }
                qy7Var2 = qy7Var3;
                j4 = -1;
                j3 = 2;
            }
            qy7 qy7Var4 = qy7Var2;
            long j17 = j4;
            while (true) {
                qy7Var4.b(kd3Var, j17);
                qy7Var4.a(kd3Var, false);
                if (qy7Var4.b > this.n) {
                    kd3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                kd3Var.l(qy7Var4.d + qy7Var4.e, false);
                this.r = kd3Var.d;
                this.w = qy7Var4.b;
                j17 = -1;
            }
        } else {
            j = 0;
            qy7Var = qy7Var3;
            r14 = 0;
        }
        qy7Var.a = r14;
        qy7Var.b = j;
        qy7Var.c = r14;
        qy7Var.d = r14;
        qy7Var.e = r14;
        if (!qy7Var.b(kd3Var, -1L)) {
            throw new EOFException();
        }
        qy7Var.a(kd3Var, r14);
        kd3Var.l(qy7Var.d + qy7Var.e, r14);
        while (true) {
            j2 = qy7Var.b;
            if ((qy7Var.a & 4) == 4 || !qy7Var.b(kd3Var, -1L) || kd3Var.d >= j6 || !qy7Var.a(kd3Var, true)) {
                break;
            }
            try {
                kd3Var.l(qy7Var.d + qy7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }
}
