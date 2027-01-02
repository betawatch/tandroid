// default package

import java.io.EOFException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jc3 implements tu7 {
    public final su7 a;
    public final long b;
    public final long c;
    public final cab d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public jc3(cab cabVar, long j, long j2, long j3, long j4, boolean z) {
        d7i.f(j >= 0 && j2 > j);
        this.d = cabVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new su7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // tu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long f(ab3 ab3Var) {
        long j;
        su7 su7Var;
        ?? r14;
        long j2;
        long j3;
        su7 su7Var2;
        long j4;
        long k;
        byte b = this.e;
        long j5 = this.c;
        su7 su7Var3 = this.a;
        if (b == 0) {
            j = 0;
            su7Var = su7Var3;
            long j6 = ab3Var.d;
            this.h = j6;
            this.e = (byte) 1;
            long j7 = j5 - 65307;
            if (j7 > j6) {
                return j7;
            }
            r14 = 0;
        } else if (b != 1) {
            if (b == 2) {
                long j8 = this.r;
                long j9 = this.s;
                if (j8 == j9) {
                    su7Var2 = su7Var3;
                    k = -1;
                    j4 = -1;
                } else {
                    long j10 = ab3Var.d;
                    if (su7Var3.b(ab3Var, j9)) {
                        su7Var3.a(ab3Var, false);
                        ab3Var.f = 0;
                        long j11 = this.n;
                        long j12 = su7Var3.b;
                        long j13 = j11 - j12;
                        j3 = 2;
                        int i = su7Var3.d + su7Var3.e;
                        if (0 > j13 || j13 >= 72000) {
                            if (j13 < 0) {
                                this.s = j10;
                                this.x = j12;
                            } else {
                                this.r = ab3Var.d + i;
                                this.w = j12;
                            }
                            long j14 = this.s;
                            long j15 = this.r;
                            if (j14 - j15 < 100000) {
                                this.s = j15;
                                su7Var2 = su7Var3;
                                j4 = -1;
                                k = j15;
                            } else {
                                su7Var2 = su7Var3;
                                j4 = -1;
                                k = ojf.k((((j14 - j15) * j13) / (this.x - this.w)) + (ab3Var.d - (i * (j13 <= 0 ? 2L : 1L))), j15, j14 - 1);
                            }
                        } else {
                            su7Var2 = su7Var3;
                            k = -1;
                            j4 = -1;
                        }
                        if (k == j4) {
                            return k;
                        }
                        this.e = (byte) 3;
                    } else {
                        k = this.r;
                        if (k == j10) {
                            ld6.o("No ogg page can be found.");
                            return 0L;
                        }
                        su7Var2 = su7Var3;
                        j4 = -1;
                    }
                }
                j3 = 2;
                if (k == j4) {
                }
            } else {
                if (b != 3) {
                    if (b == 4) {
                        return -1L;
                    }
                    fce.a();
                    return 0L;
                }
                su7Var2 = su7Var3;
                j4 = -1;
                j3 = 2;
            }
            su7 su7Var4 = su7Var2;
            long j16 = j4;
            while (true) {
                su7Var4.b(ab3Var, j16);
                su7Var4.a(ab3Var, false);
                if (su7Var4.b > this.n) {
                    ab3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                ab3Var.h(su7Var4.d + su7Var4.e, false);
                this.r = ab3Var.d;
                this.w = su7Var4.b;
                j16 = -1;
            }
        } else {
            j = 0;
            su7Var = su7Var3;
            r14 = 0;
        }
        su7Var.a = r14;
        su7Var.b = j;
        su7Var.c = r14;
        su7Var.d = r14;
        su7Var.e = r14;
        if (!su7Var.b(ab3Var, -1L)) {
            throw new EOFException();
        }
        su7Var.a(ab3Var, r14);
        ab3Var.h(su7Var.d + su7Var.e, r14);
        while (true) {
            j2 = su7Var.b;
            if ((su7Var.a & 4) == 4 || !su7Var.b(ab3Var, -1L) || ab3Var.d >= j5 || !su7Var.a(ab3Var, true)) {
                break;
            }
            try {
                ab3Var.h(su7Var.d + su7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }

    @Override // tu7
    public final qy9 h() {
        if (this.f != 0) {
            return new ic3(this);
        }
        return null;
    }

    @Override // tu7
    public final void i(long j) {
        this.n = ojf.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
