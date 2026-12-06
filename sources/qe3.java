// default package

import java.io.EOFException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qe3 implements zx7 {
    public final yx7 a;
    public final long b;
    public final long c;
    public final mkb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public qe3(mkb mkbVar, long j, long j2, long j3, long j4, boolean z) {
        u4f.f(j >= 0 && j2 > j);
        this.d = mkbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new yx7();
    }

    @Override // zx7
    public final c6a C() {
        if (this.f != 0) {
            return new pe3(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // zx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long o(hd3 hd3Var) {
        long j;
        yx7 yx7Var;
        ?? r14;
        long j2;
        long j3;
        yx7 yx7Var2;
        long j4;
        long j5;
        byte b = this.e;
        long j6 = this.c;
        yx7 yx7Var3 = this.a;
        if (b == 0) {
            j = 0;
            yx7Var = yx7Var3;
            long j7 = hd3Var.d;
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
                    yx7Var2 = yx7Var3;
                    j5 = -1;
                    j4 = -1;
                } else {
                    long j11 = hd3Var.d;
                    if (yx7Var3.b(hd3Var, j10)) {
                        yx7Var3.a(hd3Var, false);
                        hd3Var.f = 0;
                        long j12 = this.n;
                        long j13 = yx7Var3.b;
                        long j14 = j12 - j13;
                        j3 = 2;
                        int i = yx7Var3.d + yx7Var3.e;
                        if (0 > j14 || j14 >= 72000) {
                            if (j14 < 0) {
                                this.s = j11;
                                this.x = j13;
                            } else {
                                this.r = hd3Var.d + i;
                                this.w = j13;
                            }
                            long j15 = this.s;
                            long j16 = this.r;
                            if (j15 - j16 < 100000) {
                                this.s = j16;
                                yx7Var2 = yx7Var3;
                                j4 = -1;
                                j5 = j16;
                            } else {
                                yx7Var2 = yx7Var3;
                                j4 = -1;
                                j5 = dkc.j((((j15 - j16) * j14) / (this.x - this.w)) + (hd3Var.d - (i * (j14 <= 0 ? 2L : 1L))), j16, j15 - 1);
                            }
                        } else {
                            yx7Var2 = yx7Var3;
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
                            du3.d("No ogg page can be found.");
                            return 0L;
                        }
                        yx7Var2 = yx7Var3;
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
                    fpb.b();
                    return 0L;
                }
                yx7Var2 = yx7Var3;
                j4 = -1;
                j3 = 2;
            }
            yx7 yx7Var4 = yx7Var2;
            long j17 = j4;
            while (true) {
                yx7Var4.b(hd3Var, j17);
                yx7Var4.a(hd3Var, false);
                if (yx7Var4.b > this.n) {
                    hd3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                hd3Var.l(yx7Var4.d + yx7Var4.e, false);
                this.r = hd3Var.d;
                this.w = yx7Var4.b;
                j17 = -1;
            }
        } else {
            j = 0;
            yx7Var = yx7Var3;
            r14 = 0;
        }
        yx7Var.a = r14;
        yx7Var.b = j;
        yx7Var.c = r14;
        yx7Var.d = r14;
        yx7Var.e = r14;
        if (!yx7Var.b(hd3Var, -1L)) {
            throw new EOFException();
        }
        yx7Var.a(hd3Var, r14);
        hd3Var.l(yx7Var.d + yx7Var.e, r14);
        while (true) {
            j2 = yx7Var.b;
            if ((yx7Var.a & 4) == 4 || !yx7Var.b(hd3Var, -1L) || hd3Var.d >= j6 || !yx7Var.a(hd3Var, true)) {
                break;
            }
            try {
                hd3Var.l(yx7Var.d + yx7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }

    @Override // zx7
    public final void o0(long j) {
        this.n = dkc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
