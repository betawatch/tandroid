// default package

import java.io.EOFException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hi3 implements v78 {
    public final u78 a;
    public final long b;
    public final long c;
    public final uwb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public hi3(uwb uwbVar, long j, long j2, long j3, long j4, boolean z) {
        alf.f(j >= 0 && j2 > j);
        this.d = uwbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new u78();
    }

    @Override // v78
    public final void a1(long j) {
        this.n = ayc.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override // v78
    public final iha f0() {
        if (this.f != 0) {
            return new gi3(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // v78
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long u(xg3 xg3Var) {
        long j;
        u78 u78Var;
        ?? r14;
        long j2;
        long j3;
        u78 u78Var2;
        long j4;
        long k;
        byte b = this.e;
        long j5 = this.c;
        u78 u78Var3 = this.a;
        if (b == 0) {
            j = 0;
            u78Var = u78Var3;
            long j6 = xg3Var.d;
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
                    u78Var2 = u78Var3;
                    k = -1;
                    j4 = -1;
                } else {
                    long j10 = xg3Var.d;
                    if (u78Var3.b(xg3Var, j9)) {
                        u78Var3.a(xg3Var, false);
                        xg3Var.f = 0;
                        long j11 = this.n;
                        long j12 = u78Var3.b;
                        long j13 = j11 - j12;
                        j3 = 2;
                        int i = u78Var3.d + u78Var3.e;
                        if (0 > j13 || j13 >= 72000) {
                            if (j13 < 0) {
                                this.s = j10;
                                this.x = j12;
                            } else {
                                this.r = xg3Var.d + i;
                                this.w = j12;
                            }
                            long j14 = this.s;
                            long j15 = this.r;
                            if (j14 - j15 < 100000) {
                                this.s = j15;
                                u78Var2 = u78Var3;
                                j4 = -1;
                                k = j15;
                            } else {
                                u78Var2 = u78Var3;
                                j4 = -1;
                                k = ayc.k((((j14 - j15) * j13) / (this.x - this.w)) + (xg3Var.d - (i * (j13 <= 0 ? 2L : 1L))), j15, j14 - 1);
                            }
                        } else {
                            u78Var2 = u78Var3;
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
                            wo6.o("No ogg page can be found.");
                            return 0L;
                        }
                        u78Var2 = u78Var3;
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
                    w5c.e();
                    return 0L;
                }
                u78Var2 = u78Var3;
                j4 = -1;
                j3 = 2;
            }
            u78 u78Var4 = u78Var2;
            long j16 = j4;
            while (true) {
                u78Var4.b(xg3Var, j16);
                u78Var4.a(xg3Var, false);
                if (u78Var4.b > this.n) {
                    xg3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                xg3Var.i(u78Var4.d + u78Var4.e, false);
                this.r = xg3Var.d;
                this.w = u78Var4.b;
                j16 = -1;
            }
        } else {
            j = 0;
            u78Var = u78Var3;
            r14 = 0;
        }
        u78Var.a = r14;
        u78Var.b = j;
        u78Var.c = r14;
        u78Var.d = r14;
        u78Var.e = r14;
        if (!u78Var.b(xg3Var, -1L)) {
            throw new EOFException();
        }
        u78Var.a(xg3Var, r14);
        xg3Var.i(u78Var.d + u78Var.e, r14);
        while (true) {
            j2 = u78Var.b;
            if ((u78Var.a & 4) == 4 || !u78Var.b(xg3Var, -1L) || xg3Var.d >= j5 || !u78Var.a(xg3Var, true)) {
                break;
            }
            try {
                xg3Var.i(u78Var.d + u78Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }
}
