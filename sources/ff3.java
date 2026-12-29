// default package

import java.io.EOFException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ff3 implements r18 {
    public final q18 a;
    public final long b;
    public final long c;
    public final umb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public ff3(umb umbVar, long j, long j2, long j3, long j4, boolean z) {
        wyh.f(j >= 0 && j2 > j);
        this.d = umbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new q18();
    }

    @Override // r18
    public final void M0(long j) {
        this.n = lbf.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override // r18
    public final b9a U() {
        if (this.f != 0) {
            return new ef3(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int, short] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // r18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i(td3 td3Var) {
        long j;
        q18 q18Var;
        ?? r14;
        long j2;
        long j3;
        q18 q18Var2;
        long j4;
        long k;
        byte b = this.e;
        long j5 = this.c;
        q18 q18Var3 = this.a;
        if (b == 0) {
            j = 0;
            q18Var = q18Var3;
            long j6 = td3Var.d;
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
                    q18Var2 = q18Var3;
                    k = -1;
                    j4 = -1;
                } else {
                    long j10 = td3Var.d;
                    if (q18Var3.b(td3Var, j9)) {
                        q18Var3.a(td3Var, false);
                        td3Var.f = 0;
                        long j11 = this.n;
                        long j12 = q18Var3.b;
                        long j13 = j11 - j12;
                        j3 = 2;
                        int i = q18Var3.d + q18Var3.e;
                        if (0 > j13 || j13 >= 72000) {
                            if (j13 < 0) {
                                this.s = j10;
                                this.x = j12;
                            } else {
                                this.r = td3Var.d + i;
                                this.w = j12;
                            }
                            long j14 = this.s;
                            long j15 = this.r;
                            if (j14 - j15 < 100000) {
                                this.s = j15;
                                q18Var2 = q18Var3;
                                j4 = -1;
                                k = j15;
                            } else {
                                q18Var2 = q18Var3;
                                j4 = -1;
                                k = lbf.k((((j14 - j15) * j13) / (this.x - this.w)) + (td3Var.d - (i * (j13 <= 0 ? 2L : 1L))), j15, j14 - 1);
                            }
                        } else {
                            q18Var2 = q18Var3;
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
                            ej6.n("No ogg page can be found.");
                            return 0L;
                        }
                        q18Var2 = q18Var3;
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
                    rfe.a();
                    return 0L;
                }
                q18Var2 = q18Var3;
                j4 = -1;
                j3 = 2;
            }
            q18 q18Var4 = q18Var2;
            long j16 = j4;
            while (true) {
                q18Var4.b(td3Var, j16);
                q18Var4.a(td3Var, false);
                if (q18Var4.b > this.n) {
                    td3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                td3Var.h(q18Var4.d + q18Var4.e, false);
                this.r = td3Var.d;
                this.w = q18Var4.b;
                j16 = -1;
            }
        } else {
            j = 0;
            q18Var = q18Var3;
            r14 = 0;
        }
        q18Var.a = r14;
        q18Var.b = j;
        q18Var.c = r14;
        q18Var.d = r14;
        q18Var.e = r14;
        if (!q18Var.b(td3Var, -1L)) {
            throw new EOFException();
        }
        q18Var.a(td3Var, r14);
        td3Var.h(q18Var.d + q18Var.e, r14);
        while (true) {
            j2 = q18Var.b;
            if ((q18Var.a & 4) == 4 || !q18Var.b(td3Var, -1L) || td3Var.d >= j5 || !q18Var.a(td3Var, true)) {
                break;
            }
            try {
                td3Var.h(q18Var.d + q18Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }
}
