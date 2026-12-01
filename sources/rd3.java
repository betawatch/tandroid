// default package

import java.io.EOFException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rd3 implements sv7 {
    public final rv7 a;
    public final long b;
    public final long c;
    public final xhb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public rd3(xhb xhbVar, long j, long j2, long j3, long j4, boolean z) {
        x1f.f(j >= 0 && j2 > j);
        this.d = xhbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new rv7();
    }

    @Override // sv7
    public final t3a D() {
        if (this.f != 0) {
            return new qd3(this);
        }
        return null;
    }

    @Override // sv7
    public final void n0(long j) {
        this.n = jhc.j(j, 0L, this.f - 1);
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
    @Override // sv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long p(ic3 ic3Var) {
        long j;
        rv7 rv7Var;
        ?? r14;
        long j2;
        long j3;
        rv7 rv7Var2;
        long j4;
        long j5;
        byte b = this.e;
        long j6 = this.c;
        rv7 rv7Var3 = this.a;
        if (b == 0) {
            j = 0;
            rv7Var = rv7Var3;
            long j7 = ic3Var.d;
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
                    rv7Var2 = rv7Var3;
                    j5 = -1;
                    j4 = -1;
                } else {
                    long j11 = ic3Var.d;
                    if (rv7Var3.b(ic3Var, j10)) {
                        rv7Var3.a(ic3Var, false);
                        ic3Var.f = 0;
                        long j12 = this.n;
                        long j13 = rv7Var3.b;
                        long j14 = j12 - j13;
                        j3 = 2;
                        int i = rv7Var3.d + rv7Var3.e;
                        if (0 > j14 || j14 >= 72000) {
                            if (j14 < 0) {
                                this.s = j11;
                                this.x = j13;
                            } else {
                                this.r = ic3Var.d + i;
                                this.w = j13;
                            }
                            long j15 = this.s;
                            long j16 = this.r;
                            if (j15 - j16 < 100000) {
                                this.s = j16;
                                rv7Var2 = rv7Var3;
                                j4 = -1;
                                j5 = j16;
                            } else {
                                rv7Var2 = rv7Var3;
                                j4 = -1;
                                j5 = jhc.j((((j15 - j16) * j14) / (this.x - this.w)) + (ic3Var.d - (i * (j14 <= 0 ? 2L : 1L))), j16, j15 - 1);
                            }
                        } else {
                            rv7Var2 = rv7Var3;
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
                            et3.d("No ogg page can be found.");
                            return 0L;
                        }
                        rv7Var2 = rv7Var3;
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
                    qmb.c();
                    return 0L;
                }
                rv7Var2 = rv7Var3;
                j4 = -1;
                j3 = 2;
            }
            rv7 rv7Var4 = rv7Var2;
            long j17 = j4;
            while (true) {
                rv7Var4.b(ic3Var, j17);
                rv7Var4.a(ic3Var, false);
                if (rv7Var4.b > this.n) {
                    ic3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                ic3Var.l(rv7Var4.d + rv7Var4.e, false);
                this.r = ic3Var.d;
                this.w = rv7Var4.b;
                j17 = -1;
            }
        } else {
            j = 0;
            rv7Var = rv7Var3;
            r14 = 0;
        }
        rv7Var.a = r14;
        rv7Var.b = j;
        rv7Var.c = r14;
        rv7Var.d = r14;
        rv7Var.e = r14;
        if (!rv7Var.b(ic3Var, -1L)) {
            throw new EOFException();
        }
        rv7Var.a(ic3Var, r14);
        ic3Var.l(rv7Var.d + rv7Var.e, r14);
        while (true) {
            j2 = rv7Var.b;
            if ((rv7Var.a & 4) == 4 || !rv7Var.b(ic3Var, -1L) || ic3Var.d >= j6 || !rv7Var.a(ic3Var, true)) {
                break;
            }
            try {
                ic3Var.l(rv7Var.d + rv7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }
}
