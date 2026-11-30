// default package

import java.io.EOFException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uc3 implements gt7 {
    public final ft7 a;
    public final long b;
    public final long c;
    public final lfb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public uc3(lfb lfbVar, long j, long j2, long j3, long j4, boolean z) {
        yye.f(j >= 0 && j2 > j);
        this.d = lfbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new ft7();
    }

    @Override // gt7
    public final k1a C() {
        if (this.f != 0) {
            return new tc3(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // gt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long p(lb3 lb3Var) {
        long j;
        ft7 ft7Var;
        ?? r14;
        long j2;
        long j3;
        ft7 ft7Var2;
        long j4;
        long j5;
        byte b = this.e;
        long j6 = this.c;
        ft7 ft7Var3 = this.a;
        if (b == 0) {
            j = 0;
            ft7Var = ft7Var3;
            long j7 = lb3Var.d;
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
                    ft7Var2 = ft7Var3;
                    j5 = -1;
                    j4 = -1;
                } else {
                    long j11 = lb3Var.d;
                    if (ft7Var3.b(lb3Var, j10)) {
                        ft7Var3.a(lb3Var, false);
                        lb3Var.f = 0;
                        long j12 = this.n;
                        long j13 = ft7Var3.b;
                        long j14 = j12 - j13;
                        j3 = 2;
                        int i = ft7Var3.d + ft7Var3.e;
                        if (0 > j14 || j14 >= 72000) {
                            if (j14 < 0) {
                                this.s = j11;
                                this.x = j13;
                            } else {
                                this.r = lb3Var.d + i;
                                this.w = j13;
                            }
                            long j15 = this.s;
                            long j16 = this.r;
                            if (j15 - j16 < 100000) {
                                this.s = j16;
                                ft7Var2 = ft7Var3;
                                j4 = -1;
                                j5 = j16;
                            } else {
                                ft7Var2 = ft7Var3;
                                j4 = -1;
                                j5 = xec.j((((j15 - j16) * j14) / (this.x - this.w)) + (lb3Var.d - (i * (j14 <= 0 ? 2L : 1L))), j16, j15 - 1);
                            }
                        } else {
                            ft7Var2 = ft7Var3;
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
                            bv3.e("No ogg page can be found.");
                            return 0L;
                        }
                        ft7Var2 = ft7Var3;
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
                    wtb.g();
                    return 0L;
                }
                ft7Var2 = ft7Var3;
                j4 = -1;
                j3 = 2;
            }
            ft7 ft7Var4 = ft7Var2;
            long j17 = j4;
            while (true) {
                ft7Var4.b(lb3Var, j17);
                ft7Var4.a(lb3Var, false);
                if (ft7Var4.b > this.n) {
                    lb3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                lb3Var.m(ft7Var4.d + ft7Var4.e, false);
                this.r = lb3Var.d;
                this.w = ft7Var4.b;
                j17 = -1;
            }
        } else {
            j = 0;
            ft7Var = ft7Var3;
            r14 = 0;
        }
        ft7Var.a = r14;
        ft7Var.b = j;
        ft7Var.c = r14;
        ft7Var.d = r14;
        ft7Var.e = r14;
        if (!ft7Var.b(lb3Var, -1L)) {
            throw new EOFException();
        }
        ft7Var.a(lb3Var, r14);
        lb3Var.m(ft7Var.d + ft7Var.e, r14);
        while (true) {
            j2 = ft7Var.b;
            if ((ft7Var.a & 4) == 4 || !ft7Var.b(lb3Var, -1L) || lb3Var.d >= j6 || !ft7Var.a(lb3Var, true)) {
                break;
            }
            try {
                lb3Var.m(ft7Var.d + ft7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }

    @Override // gt7
    public final void p0(long j) {
        this.n = xec.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
