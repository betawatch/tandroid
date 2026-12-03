// default package

import java.io.EOFException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ke3 implements iw7 {
    public final hw7 a;
    public final long b;
    public final long c;
    public final qib d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public ke3(qib qibVar, long j, long j2, long j3, long j4, boolean z) {
        v2f.f(j >= 0 && j2 > j);
        this.d = qibVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new hw7();
    }

    @Override // iw7
    public final j4a D() {
        if (this.f != 0) {
            return new je3(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // iw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long o(bd3 bd3Var) {
        long j;
        hw7 hw7Var;
        ?? r14;
        long j2;
        long j3;
        hw7 hw7Var2;
        long j4;
        long j5;
        byte b = this.e;
        long j6 = this.c;
        hw7 hw7Var3 = this.a;
        if (b == 0) {
            j = 0;
            hw7Var = hw7Var3;
            long j7 = bd3Var.d;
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
                    hw7Var2 = hw7Var3;
                    j5 = -1;
                    j4 = -1;
                } else {
                    long j11 = bd3Var.d;
                    if (hw7Var3.b(bd3Var, j10)) {
                        hw7Var3.a(bd3Var, false);
                        bd3Var.f = 0;
                        long j12 = this.n;
                        long j13 = hw7Var3.b;
                        long j14 = j12 - j13;
                        j3 = 2;
                        int i = hw7Var3.d + hw7Var3.e;
                        if (0 > j14 || j14 >= 72000) {
                            if (j14 < 0) {
                                this.s = j11;
                                this.x = j13;
                            } else {
                                this.r = bd3Var.d + i;
                                this.w = j13;
                            }
                            long j15 = this.s;
                            long j16 = this.r;
                            if (j15 - j16 < 100000) {
                                this.s = j16;
                                hw7Var2 = hw7Var3;
                                j4 = -1;
                                j5 = j16;
                            } else {
                                hw7Var2 = hw7Var3;
                                j4 = -1;
                                j5 = gic.j((((j15 - j16) * j14) / (this.x - this.w)) + (bd3Var.d - (i * (j14 <= 0 ? 2L : 1L))), j16, j15 - 1);
                            }
                        } else {
                            hw7Var2 = hw7Var3;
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
                            xt3.e("No ogg page can be found.");
                            return 0L;
                        }
                        hw7Var2 = hw7Var3;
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
                    jnb.c();
                    return 0L;
                }
                hw7Var2 = hw7Var3;
                j4 = -1;
                j3 = 2;
            }
            hw7 hw7Var4 = hw7Var2;
            long j17 = j4;
            while (true) {
                hw7Var4.b(bd3Var, j17);
                hw7Var4.a(bd3Var, false);
                if (hw7Var4.b > this.n) {
                    bd3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                bd3Var.l(hw7Var4.d + hw7Var4.e, false);
                this.r = bd3Var.d;
                this.w = hw7Var4.b;
                j17 = -1;
            }
        } else {
            j = 0;
            hw7Var = hw7Var3;
            r14 = 0;
        }
        hw7Var.a = r14;
        hw7Var.b = j;
        hw7Var.c = r14;
        hw7Var.d = r14;
        hw7Var.e = r14;
        if (!hw7Var.b(bd3Var, -1L)) {
            throw new EOFException();
        }
        hw7Var.a(bd3Var, r14);
        bd3Var.l(hw7Var.d + hw7Var.e, r14);
        while (true) {
            j2 = hw7Var.b;
            if ((hw7Var.a & 4) == 4 || !hw7Var.b(bd3Var, -1L) || bd3Var.d >= j6 || !hw7Var.a(bd3Var, true)) {
                break;
            }
            try {
                bd3Var.l(hw7Var.d + hw7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }

    @Override // iw7
    public final void p0(long j) {
        this.n = gic.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
