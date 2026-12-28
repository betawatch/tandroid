// default package

import java.io.EOFException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ef3 implements a08 {
    public final zz7 a;
    public final long b;
    public final long c;
    public final zkb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public ef3(zkb zkbVar, long j, long j2, long j3, long j4, boolean z) {
        evh.f(j >= 0 && j2 > j);
        this.d = zkbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new zz7();
    }

    @Override // a08
    public final void L0(long j) {
        this.n = t7f.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override // a08
    public final f7a U() {
        if (this.f != 0) {
            return new df3(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // a08
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i(sd3 sd3Var) {
        long j;
        zz7 zz7Var;
        ?? r14;
        long j2;
        long j3;
        zz7 zz7Var2;
        long j4;
        long k;
        byte b = this.e;
        long j5 = this.c;
        zz7 zz7Var3 = this.a;
        if (b == 0) {
            j = 0;
            zz7Var = zz7Var3;
            long j6 = sd3Var.d;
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
                    zz7Var2 = zz7Var3;
                    k = -1;
                    j4 = -1;
                } else {
                    long j10 = sd3Var.d;
                    if (zz7Var3.b(sd3Var, j9)) {
                        zz7Var3.a(sd3Var, false);
                        sd3Var.f = 0;
                        long j11 = this.n;
                        long j12 = zz7Var3.b;
                        long j13 = j11 - j12;
                        j3 = 2;
                        int i = zz7Var3.d + zz7Var3.e;
                        if (0 > j13 || j13 >= 72000) {
                            if (j13 < 0) {
                                this.s = j10;
                                this.x = j12;
                            } else {
                                this.r = sd3Var.d + i;
                                this.w = j12;
                            }
                            long j14 = this.s;
                            long j15 = this.r;
                            if (j14 - j15 < 100000) {
                                this.s = j15;
                                zz7Var2 = zz7Var3;
                                j4 = -1;
                                k = j15;
                            } else {
                                zz7Var2 = zz7Var3;
                                j4 = -1;
                                k = t7f.k((((j14 - j15) * j13) / (this.x - this.w)) + (sd3Var.d - (i * (j13 <= 0 ? 2L : 1L))), j15, j14 - 1);
                            }
                        } else {
                            zz7Var2 = zz7Var3;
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
                            as3.d("No ogg page can be found.");
                            return 0L;
                        }
                        zz7Var2 = zz7Var3;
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
                    vce.a();
                    return 0L;
                }
                zz7Var2 = zz7Var3;
                j4 = -1;
                j3 = 2;
            }
            zz7 zz7Var4 = zz7Var2;
            long j16 = j4;
            while (true) {
                zz7Var4.b(sd3Var, j16);
                zz7Var4.a(sd3Var, false);
                if (zz7Var4.b > this.n) {
                    sd3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                sd3Var.h(zz7Var4.d + zz7Var4.e, false);
                this.r = sd3Var.d;
                this.w = zz7Var4.b;
                j16 = -1;
            }
        } else {
            j = 0;
            zz7Var = zz7Var3;
            r14 = 0;
        }
        zz7Var.a = r14;
        zz7Var.b = j;
        zz7Var.c = r14;
        zz7Var.d = r14;
        zz7Var.e = r14;
        if (!zz7Var.b(sd3Var, -1L)) {
            throw new EOFException();
        }
        zz7Var.a(sd3Var, r14);
        sd3Var.h(zz7Var.d + zz7Var.e, r14);
        while (true) {
            j2 = zz7Var.b;
            if ((zz7Var.a & 4) == 4 || !zz7Var.b(sd3Var, -1L) || sd3Var.d >= j5 || !zz7Var.a(sd3Var, true)) {
                break;
            }
            try {
                sd3Var.h(zz7Var.d + zz7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }
}
