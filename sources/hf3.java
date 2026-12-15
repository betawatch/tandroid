// default package

import java.io.EOFException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hf3 implements uz7 {
    public final tz7 a;
    public final long b;
    public final long c;
    public final zmb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public hf3(zmb zmbVar, long j, long j2, long j3, long j4, boolean z) {
        m7f.f(j >= 0 && j2 > j);
        this.d = zmbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new tz7();
    }

    @Override // uz7
    public final void T(long j) {
        this.n = pmc.j(j, 0L, this.f - 1);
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
    @Override // uz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g(yd3 yd3Var) {
        long j;
        tz7 tz7Var;
        ?? r14;
        long j2;
        long j3;
        tz7 tz7Var2;
        long j4;
        long j5;
        byte b = this.e;
        long j6 = this.c;
        tz7 tz7Var3 = this.a;
        if (b == 0) {
            j = 0;
            tz7Var = tz7Var3;
            long j7 = yd3Var.d;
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
                    tz7Var2 = tz7Var3;
                    j5 = -1;
                    j4 = -1;
                } else {
                    long j11 = yd3Var.d;
                    if (tz7Var3.b(yd3Var, j10)) {
                        tz7Var3.a(yd3Var, false);
                        yd3Var.f = 0;
                        long j12 = this.n;
                        long j13 = tz7Var3.b;
                        long j14 = j12 - j13;
                        j3 = 2;
                        int i = tz7Var3.d + tz7Var3.e;
                        if (0 > j14 || j14 >= 72000) {
                            if (j14 < 0) {
                                this.s = j11;
                                this.x = j13;
                            } else {
                                this.r = yd3Var.d + i;
                                this.w = j13;
                            }
                            long j15 = this.s;
                            long j16 = this.r;
                            if (j15 - j16 < 100000) {
                                this.s = j16;
                                tz7Var2 = tz7Var3;
                                j4 = -1;
                                j5 = j16;
                            } else {
                                tz7Var2 = tz7Var3;
                                j4 = -1;
                                j5 = pmc.j((((j15 - j16) * j14) / (this.x - this.w)) + (yd3Var.d - (i * (j14 <= 0 ? 2L : 1L))), j16, j15 - 1);
                            }
                        } else {
                            tz7Var2 = tz7Var3;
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
                            wu3.d("No ogg page can be found.");
                            return 0L;
                        }
                        tz7Var2 = tz7Var3;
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
                    trb.a();
                    return 0L;
                }
                tz7Var2 = tz7Var3;
                j4 = -1;
                j3 = 2;
            }
            tz7 tz7Var4 = tz7Var2;
            long j17 = j4;
            while (true) {
                tz7Var4.b(yd3Var, j17);
                tz7Var4.a(yd3Var, false);
                if (tz7Var4.b > this.n) {
                    yd3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                yd3Var.l(tz7Var4.d + tz7Var4.e, false);
                this.r = yd3Var.d;
                this.w = tz7Var4.b;
                j17 = -1;
            }
        } else {
            j = 0;
            tz7Var = tz7Var3;
            r14 = 0;
        }
        tz7Var.a = r14;
        tz7Var.b = j;
        tz7Var.c = r14;
        tz7Var.d = r14;
        tz7Var.e = r14;
        if (!tz7Var.b(yd3Var, -1L)) {
            throw new EOFException();
        }
        tz7Var.a(yd3Var, r14);
        yd3Var.l(tz7Var.d + tz7Var.e, r14);
        while (true) {
            j2 = tz7Var.b;
            if ((tz7Var.a & 4) == 4 || !tz7Var.b(yd3Var, -1L) || yd3Var.d >= j6 || !tz7Var.a(yd3Var, true)) {
                break;
            }
            try {
                yd3Var.l(tz7Var.d + tz7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }

    @Override // uz7
    public final y7a j() {
        if (this.f != 0) {
            return new gf3(this);
        }
        return null;
    }
}
