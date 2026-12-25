// default package

import java.io.EOFException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fi3 implements y68 {
    public final x68 a;
    public final long b;
    public final long c;
    public final wvb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public fi3(wvb wvbVar, long j, long j2, long j3, long j4, boolean z) {
        tjf.f(j >= 0 && j2 > j);
        this.d = wvbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new x68();
    }

    @Override // y68
    public final void Z0(long j) {
        this.n = swc.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override // y68
    public final iga e0() {
        if (this.f != 0) {
            return new ei3(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // y68
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long u(vg3 vg3Var) {
        long j;
        x68 x68Var;
        ?? r14;
        long j2;
        long j3;
        x68 x68Var2;
        long j4;
        long k;
        byte b = this.e;
        long j5 = this.c;
        x68 x68Var3 = this.a;
        if (b == 0) {
            j = 0;
            x68Var = x68Var3;
            long j6 = vg3Var.d;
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
                    x68Var2 = x68Var3;
                    k = -1;
                    j4 = -1;
                } else {
                    long j10 = vg3Var.d;
                    if (x68Var3.b(vg3Var, j9)) {
                        x68Var3.a(vg3Var, false);
                        vg3Var.f = 0;
                        long j11 = this.n;
                        long j12 = x68Var3.b;
                        long j13 = j11 - j12;
                        j3 = 2;
                        int i = x68Var3.d + x68Var3.e;
                        if (0 > j13 || j13 >= 72000) {
                            if (j13 < 0) {
                                this.s = j10;
                                this.x = j12;
                            } else {
                                this.r = vg3Var.d + i;
                                this.w = j12;
                            }
                            long j14 = this.s;
                            long j15 = this.r;
                            if (j14 - j15 < 100000) {
                                this.s = j15;
                                x68Var2 = x68Var3;
                                j4 = -1;
                                k = j15;
                            } else {
                                x68Var2 = x68Var3;
                                j4 = -1;
                                k = swc.k((((j14 - j15) * j13) / (this.x - this.w)) + (vg3Var.d - (i * (j13 <= 0 ? 2L : 1L))), j15, j14 - 1);
                            }
                        } else {
                            x68Var2 = x68Var3;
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
                            fv3.e("No ogg page can be found.");
                            return 0L;
                        }
                        x68Var2 = x68Var3;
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
                    qac.e();
                    return 0L;
                }
                x68Var2 = x68Var3;
                j4 = -1;
                j3 = 2;
            }
            x68 x68Var4 = x68Var2;
            long j16 = j4;
            while (true) {
                x68Var4.b(vg3Var, j16);
                x68Var4.a(vg3Var, false);
                if (x68Var4.b > this.n) {
                    vg3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                vg3Var.i(x68Var4.d + x68Var4.e, false);
                this.r = vg3Var.d;
                this.w = x68Var4.b;
                j16 = -1;
            }
        } else {
            j = 0;
            x68Var = x68Var3;
            r14 = 0;
        }
        x68Var.a = r14;
        x68Var.b = j;
        x68Var.c = r14;
        x68Var.d = r14;
        x68Var.e = r14;
        if (!x68Var.b(vg3Var, -1L)) {
            throw new EOFException();
        }
        x68Var.a(vg3Var, r14);
        vg3Var.i(x68Var.d + x68Var.e, r14);
        while (true) {
            j2 = x68Var.b;
            if ((x68Var.a & 4) == 4 || !x68Var.b(vg3Var, -1L) || vg3Var.d >= j5 || !x68Var.a(vg3Var, true)) {
                break;
            }
            try {
                vg3Var.i(x68Var.d + x68Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }
}
