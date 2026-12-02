// default package

import java.io.EOFException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class rd3 implements tv7 {
    public final sv7 a;
    public final long b;
    public final long c;
    public final yhb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public rd3(yhb yhbVar, long j, long j2, long j3, long j4, boolean z) {
        y1f.f(j >= 0 && j2 > j);
        this.d = yhbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new sv7();
    }

    @Override // tv7
    public final u3a D() {
        if (this.f != 0) {
            return new qd3(this);
        }
        return null;
    }

    @Override // tv7
    public final void n0(long j) {
        this.n = mhc.j(j, 0L, this.f - 1);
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
    @Override // tv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long p(ic3 ic3Var) {
        long j;
        sv7 sv7Var;
        ?? r14;
        long j2;
        long j3;
        sv7 sv7Var2;
        long j4;
        long j5;
        byte b = this.e;
        long j6 = this.c;
        sv7 sv7Var3 = this.a;
        if (b == 0) {
            j = 0;
            sv7Var = sv7Var3;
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
                    sv7Var2 = sv7Var3;
                    j5 = -1;
                    j4 = -1;
                } else {
                    long j11 = ic3Var.d;
                    if (sv7Var3.b(ic3Var, j10)) {
                        sv7Var3.a(ic3Var, false);
                        ic3Var.f = 0;
                        long j12 = this.n;
                        long j13 = sv7Var3.b;
                        long j14 = j12 - j13;
                        j3 = 2;
                        int i = sv7Var3.d + sv7Var3.e;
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
                                sv7Var2 = sv7Var3;
                                j4 = -1;
                                j5 = j16;
                            } else {
                                sv7Var2 = sv7Var3;
                                j4 = -1;
                                j5 = mhc.j((((j15 - j16) * j14) / (this.x - this.w)) + (ic3Var.d - (i * (j14 <= 0 ? 2L : 1L))), j16, j15 - 1);
                            }
                        } else {
                            sv7Var2 = sv7Var3;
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
                            dt3.e("No ogg page can be found.");
                            return 0L;
                        }
                        sv7Var2 = sv7Var3;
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
                    rmb.c();
                    return 0L;
                }
                sv7Var2 = sv7Var3;
                j4 = -1;
                j3 = 2;
            }
            sv7 sv7Var4 = sv7Var2;
            long j17 = j4;
            while (true) {
                sv7Var4.b(ic3Var, j17);
                sv7Var4.a(ic3Var, false);
                if (sv7Var4.b > this.n) {
                    ic3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                ic3Var.l(sv7Var4.d + sv7Var4.e, false);
                this.r = ic3Var.d;
                this.w = sv7Var4.b;
                j17 = -1;
            }
        } else {
            j = 0;
            sv7Var = sv7Var3;
            r14 = 0;
        }
        sv7Var.a = r14;
        sv7Var.b = j;
        sv7Var.c = r14;
        sv7Var.d = r14;
        sv7Var.e = r14;
        if (!sv7Var.b(ic3Var, -1L)) {
            throw new EOFException();
        }
        sv7Var.a(ic3Var, r14);
        ic3Var.l(sv7Var.d + sv7Var.e, r14);
        while (true) {
            j2 = sv7Var.b;
            if ((sv7Var.a & 4) == 4 || !sv7Var.b(ic3Var, -1L) || ic3Var.d >= j6 || !sv7Var.a(ic3Var, true)) {
                break;
            }
            try {
                ic3Var.l(sv7Var.d + sv7Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }
}
