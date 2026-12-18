// default package

import java.io.EOFException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dh3 implements g68 {
    public final f68 a;
    public final long b;
    public final long c;
    public final tub d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public dh3(tub tubVar, long j, long j2, long j3, long j4, boolean z) {
        nif.f(j >= 0 && j2 > j);
        this.d = tubVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new f68();
    }

    @Override // g68
    public final sfa N() {
        if (this.f != 0) {
            return new ch3(this);
        }
        return null;
    }

    @Override // g68
    public final void m1(long j) {
        this.n = ovc.k(j, 0L, this.f - 1);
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
    @Override // g68
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long u(tf3 tf3Var) {
        long j;
        f68 f68Var;
        ?? r14;
        long j2;
        long j3;
        f68 f68Var2;
        long j4;
        long k;
        byte b = this.e;
        long j5 = this.c;
        f68 f68Var3 = this.a;
        if (b == 0) {
            j = 0;
            f68Var = f68Var3;
            long j6 = tf3Var.d;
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
                    f68Var2 = f68Var3;
                    k = -1;
                    j4 = -1;
                } else {
                    long j10 = tf3Var.d;
                    if (f68Var3.b(tf3Var, j9)) {
                        f68Var3.a(tf3Var, false);
                        tf3Var.f = 0;
                        long j11 = this.n;
                        long j12 = f68Var3.b;
                        long j13 = j11 - j12;
                        j3 = 2;
                        int i = f68Var3.d + f68Var3.e;
                        if (0 > j13 || j13 >= 72000) {
                            if (j13 < 0) {
                                this.s = j10;
                                this.x = j12;
                            } else {
                                this.r = tf3Var.d + i;
                                this.w = j12;
                            }
                            long j14 = this.s;
                            long j15 = this.r;
                            if (j14 - j15 < 100000) {
                                this.s = j15;
                                f68Var2 = f68Var3;
                                j4 = -1;
                                k = j15;
                            } else {
                                f68Var2 = f68Var3;
                                j4 = -1;
                                k = ovc.k((((j14 - j15) * j13) / (this.x - this.w)) + (tf3Var.d - (i * (j13 <= 0 ? 2L : 1L))), j15, j14 - 1);
                            }
                        } else {
                            f68Var2 = f68Var3;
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
                            nn6.o("No ogg page can be found.");
                            return 0L;
                        }
                        f68Var2 = f68Var3;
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
                    wzb.a();
                    return 0L;
                }
                f68Var2 = f68Var3;
                j4 = -1;
                j3 = 2;
            }
            f68 f68Var4 = f68Var2;
            long j16 = j4;
            while (true) {
                f68Var4.b(tf3Var, j16);
                f68Var4.a(tf3Var, false);
                if (f68Var4.b > this.n) {
                    tf3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                tf3Var.h(f68Var4.d + f68Var4.e, false);
                this.r = tf3Var.d;
                this.w = f68Var4.b;
                j16 = -1;
            }
        } else {
            j = 0;
            f68Var = f68Var3;
            r14 = 0;
        }
        f68Var.a = r14;
        f68Var.b = j;
        f68Var.c = r14;
        f68Var.d = r14;
        f68Var.e = r14;
        if (!f68Var.b(tf3Var, -1L)) {
            throw new EOFException();
        }
        f68Var.a(tf3Var, r14);
        tf3Var.h(f68Var.d + f68Var.e, r14);
        while (true) {
            j2 = f68Var.b;
            if ((f68Var.a & 4) == 4 || !f68Var.b(tf3Var, -1L) || tf3Var.d >= j5 || !f68Var.a(tf3Var, true)) {
                break;
            }
            try {
                tf3Var.h(f68Var.d + f68Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }
}
