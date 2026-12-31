// default package

import java.io.EOFException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nd3 implements jx7 {
    public final ix7 a;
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

    public nd3(lfb lfbVar, long j, long j2, long j3, long j4, boolean z) {
        a7i.f(j >= 0 && j2 > j);
        this.d = lfbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new ix7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // jx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long f(ec3 ec3Var) {
        long j;
        ix7 ix7Var;
        ?? r14;
        long j2;
        long j3;
        ix7 ix7Var2;
        long j4;
        long k;
        byte b = this.e;
        long j5 = this.c;
        ix7 ix7Var3 = this.a;
        if (b == 0) {
            j = 0;
            ix7Var = ix7Var3;
            long j6 = ec3Var.d;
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
                    ix7Var2 = ix7Var3;
                    k = -1;
                    j4 = -1;
                } else {
                    long j10 = ec3Var.d;
                    if (ix7Var3.b(ec3Var, j9)) {
                        ix7Var3.a(ec3Var, false);
                        ec3Var.f = 0;
                        long j11 = this.n;
                        long j12 = ix7Var3.b;
                        long j13 = j11 - j12;
                        j3 = 2;
                        int i = ix7Var3.d + ix7Var3.e;
                        if (0 > j13 || j13 >= 72000) {
                            if (j13 < 0) {
                                this.s = j10;
                                this.x = j12;
                            } else {
                                this.r = ec3Var.d + i;
                                this.w = j12;
                            }
                            long j14 = this.s;
                            long j15 = this.r;
                            if (j14 - j15 < 100000) {
                                this.s = j15;
                                ix7Var2 = ix7Var3;
                                j4 = -1;
                                k = j15;
                            } else {
                                ix7Var2 = ix7Var3;
                                j4 = -1;
                                k = pjf.k((((j14 - j15) * j13) / (this.x - this.w)) + (ec3Var.d - (i * (j13 <= 0 ? 2L : 1L))), j15, j14 - 1);
                            }
                        } else {
                            ix7Var2 = ix7Var3;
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
                            qf6.o("No ogg page can be found.");
                            return 0L;
                        }
                        ix7Var2 = ix7Var3;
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
                    une.a();
                    return 0L;
                }
                ix7Var2 = ix7Var3;
                j4 = -1;
                j3 = 2;
            }
            ix7 ix7Var4 = ix7Var2;
            long j16 = j4;
            while (true) {
                ix7Var4.b(ec3Var, j16);
                ix7Var4.a(ec3Var, false);
                if (ix7Var4.b > this.n) {
                    ec3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                ec3Var.j(ix7Var4.d + ix7Var4.e, false);
                this.r = ec3Var.d;
                this.w = ix7Var4.b;
                j16 = -1;
            }
        } else {
            j = 0;
            ix7Var = ix7Var3;
            r14 = 0;
        }
        ix7Var.a = r14;
        ix7Var.b = j;
        ix7Var.c = r14;
        ix7Var.d = r14;
        ix7Var.e = r14;
        if (!ix7Var.b(ec3Var, -1L)) {
            throw new EOFException();
        }
        ix7Var.a(ec3Var, r14);
        ec3Var.j(ix7Var.d + ix7Var.e, r14);
        while (true) {
            j2 = ix7Var.b;
            if ((ix7Var.a & 4) == 4 || !ix7Var.b(ec3Var, -1L) || ec3Var.d >= j5 || !ix7Var.a(ec3Var, true)) {
                break;
            }
            try {
                ec3Var.j(ix7Var.d + ix7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }

    @Override // jx7
    public final a3a h() {
        if (this.f != 0) {
            return new md3(this);
        }
        return null;
    }

    @Override // jx7
    public final void v(long j) {
        this.n = pjf.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
