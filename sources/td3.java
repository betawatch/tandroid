// default package

import java.io.EOFException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class td3 implements qt7 {
    public final pt7 a;
    public final long b;
    public final long c;
    public final vfb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public td3(vfb vfbVar, long j, long j2, long j3, long j4, boolean z) {
        kze.f(j >= 0 && j2 > j);
        this.d = vfbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new pt7();
    }

    @Override // qt7
    public final s1a D() {
        if (this.f != 0) {
            return new sd3(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // qt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long p(kc3 kc3Var) {
        long j;
        pt7 pt7Var;
        ?? r14;
        long j2;
        long j3;
        pt7 pt7Var2;
        long j4;
        long j5;
        byte b = this.e;
        long j6 = this.c;
        pt7 pt7Var3 = this.a;
        if (b == 0) {
            j = 0;
            pt7Var = pt7Var3;
            long j7 = kc3Var.d;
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
                    pt7Var2 = pt7Var3;
                    j5 = -1;
                    j4 = -1;
                } else {
                    long j11 = kc3Var.d;
                    if (pt7Var3.b(kc3Var, j10)) {
                        pt7Var3.a(kc3Var, false);
                        kc3Var.f = 0;
                        long j12 = this.n;
                        long j13 = pt7Var3.b;
                        long j14 = j12 - j13;
                        j3 = 2;
                        int i = pt7Var3.d + pt7Var3.e;
                        if (0 > j14 || j14 >= 72000) {
                            if (j14 < 0) {
                                this.s = j11;
                                this.x = j13;
                            } else {
                                this.r = kc3Var.d + i;
                                this.w = j13;
                            }
                            long j15 = this.s;
                            long j16 = this.r;
                            if (j15 - j16 < 100000) {
                                this.s = j16;
                                pt7Var2 = pt7Var3;
                                j4 = -1;
                                j5 = j16;
                            } else {
                                pt7Var2 = pt7Var3;
                                j4 = -1;
                                j5 = ifc.j((((j15 - j16) * j14) / (this.x - this.w)) + (kc3Var.d - (i * (j14 <= 0 ? 2L : 1L))), j16, j15 - 1);
                            }
                        } else {
                            pt7Var2 = pt7Var3;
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
                        pt7Var2 = pt7Var3;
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
                    okb.c();
                    return 0L;
                }
                pt7Var2 = pt7Var3;
                j4 = -1;
                j3 = 2;
            }
            pt7 pt7Var4 = pt7Var2;
            long j17 = j4;
            while (true) {
                pt7Var4.b(kc3Var, j17);
                pt7Var4.a(kc3Var, false);
                if (pt7Var4.b > this.n) {
                    kc3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                kc3Var.m(pt7Var4.d + pt7Var4.e, false);
                this.r = kc3Var.d;
                this.w = pt7Var4.b;
                j17 = -1;
            }
        } else {
            j = 0;
            pt7Var = pt7Var3;
            r14 = 0;
        }
        pt7Var.a = r14;
        pt7Var.b = j;
        pt7Var.c = r14;
        pt7Var.d = r14;
        pt7Var.e = r14;
        if (!pt7Var.b(kc3Var, -1L)) {
            throw new EOFException();
        }
        pt7Var.a(kc3Var, r14);
        kc3Var.m(pt7Var.d + pt7Var.e, r14);
        while (true) {
            j2 = pt7Var.b;
            if ((pt7Var.a & 4) == 4 || !pt7Var.b(kc3Var, -1L) || kc3Var.d >= j6 || !pt7Var.a(kc3Var, true)) {
                break;
            }
            try {
                kc3Var.m(pt7Var.d + pt7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }

    @Override // qt7
    public final void p0(long j) {
        this.n = ifc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
