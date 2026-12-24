// default package

import java.io.EOFException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class df3 implements j18 {
    public final i18 a;
    public final long b;
    public final long c;
    public final apb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public df3(apb apbVar, long j, long j2, long j3, long j4, boolean z) {
        uaf.f(j >= 0 && j2 > j);
        this.d = apbVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new i18();
    }

    @Override // j18
    public final void S(long j) {
        this.n = spc.j(j, 0L, this.f - 1);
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
    @Override // j18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g(sd3 sd3Var) {
        long j;
        i18 i18Var;
        ?? r14;
        long j2;
        long j3;
        i18 i18Var2;
        long j4;
        long j5;
        byte b = this.e;
        long j6 = this.c;
        i18 i18Var3 = this.a;
        if (b == 0) {
            j = 0;
            i18Var = i18Var3;
            long j7 = sd3Var.d;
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
                    i18Var2 = i18Var3;
                    j5 = -1;
                    j4 = -1;
                } else {
                    long j11 = sd3Var.d;
                    if (i18Var3.b(sd3Var, j10)) {
                        i18Var3.a(sd3Var, false);
                        sd3Var.f = 0;
                        long j12 = this.n;
                        long j13 = i18Var3.b;
                        long j14 = j12 - j13;
                        j3 = 2;
                        int i = i18Var3.d + i18Var3.e;
                        if (0 > j14 || j14 >= 72000) {
                            if (j14 < 0) {
                                this.s = j11;
                                this.x = j13;
                            } else {
                                this.r = sd3Var.d + i;
                                this.w = j13;
                            }
                            long j15 = this.s;
                            long j16 = this.r;
                            if (j15 - j16 < 100000) {
                                this.s = j16;
                                i18Var2 = i18Var3;
                                j4 = -1;
                                j5 = j16;
                            } else {
                                i18Var2 = i18Var3;
                                j4 = -1;
                                j5 = spc.j((((j15 - j16) * j14) / (this.x - this.w)) + (sd3Var.d - (i * (j14 <= 0 ? 2L : 1L))), j16, j15 - 1);
                            }
                        } else {
                            i18Var2 = i18Var3;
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
                            vi6.l("No ogg page can be found.");
                            return 0L;
                        }
                        i18Var2 = i18Var3;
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
                    cub.a();
                    return 0L;
                }
                i18Var2 = i18Var3;
                j4 = -1;
                j3 = 2;
            }
            i18 i18Var4 = i18Var2;
            long j17 = j4;
            while (true) {
                i18Var4.b(sd3Var, j17);
                i18Var4.a(sd3Var, false);
                if (i18Var4.b > this.n) {
                    sd3Var.f = 0;
                    this.e = (byte) 4;
                    return -(this.w + j3);
                }
                sd3Var.m(i18Var4.d + i18Var4.e, false);
                this.r = sd3Var.d;
                this.w = i18Var4.b;
                j17 = -1;
            }
        } else {
            j = 0;
            i18Var = i18Var3;
            r14 = 0;
        }
        i18Var.a = r14;
        i18Var.b = j;
        i18Var.c = r14;
        i18Var.d = r14;
        i18Var.e = r14;
        if (!i18Var.b(sd3Var, -1L)) {
            throw new EOFException();
        }
        i18Var.a(sd3Var, r14);
        sd3Var.m(i18Var.d + i18Var.e, r14);
        while (true) {
            j2 = i18Var.b;
            if ((i18Var.a & 4) == 4 || !i18Var.b(sd3Var, -1L) || sd3Var.d >= j6 || !i18Var.a(sd3Var, true)) {
                break;
            }
            try {
                sd3Var.m(i18Var.d + i18Var.e, false);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;
    }

    @Override // j18
    public final v9a x() {
        if (this.f != 0) {
            return new cf3(this);
        }
        return null;
    }
}
