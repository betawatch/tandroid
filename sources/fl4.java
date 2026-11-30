// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fl4 implements p84 {
    public r84 f;
    public v5c g;
    public fi7 i;
    public hl4 j;
    public int k;
    public int l;
    public el4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final i18 b = new i18(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final w11 e = new w11();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(q84 q84Var, w11 w11Var) {
        hl4 hl4Var;
        int i;
        r2a qc0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((ob3) q84Var).f = 0;
            ob3 ob3Var = (ob3) q84Var;
            long e = ob3Var.e();
            fi7 a = iqe.a(ob3Var, z3, z2);
            ob3Var.m((int) (ob3Var.e() - e), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((ob3) q84Var).d(bArr, 0, bArr.length, false);
            ((ob3) q84Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            i18 i18Var = new i18(4);
            ((ob3) q84Var).c(i18Var.a, 0, 4, false);
            if (i18Var.C() != 1716281667) {
                throw l18.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            hl4 hl4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((ob3) q84Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                ae1 ae1Var = new ae1(i2, bArr2);
                ob3 ob3Var2 = (ob3) q84Var;
                ob3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e2 = ae1Var.e();
                int f = ae1Var.f(r10);
                int f2 = ae1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    ob3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    hl4Var2 = new hl4(i2, bArr3);
                } else {
                    if (hl4Var2 == null) {
                        vd8.d();
                        return z4 ? 1 : 0;
                    }
                    fi7 fi7Var = hl4Var2.l;
                    if (f == i3) {
                        i18 i18Var2 = new i18(f2);
                        ob3Var2.c(i18Var2.a, z4 ? 1 : 0, f2, z4);
                        hl4Var2 = new hl4(hl4Var2.a, hl4Var2.b, hl4Var2.c, hl4Var2.d, hl4Var2.e, hl4Var2.g, hl4Var2.h, hl4Var2.j, iqe.b(i18Var2), hl4Var2.l);
                    } else {
                        if (f == i2) {
                            i18 i18Var3 = new i18(f2);
                            ob3Var2.c(i18Var3.a, 0, f2, false);
                            i18Var3.O(i2);
                            fi7 a2 = qsc.a(Arrays.asList((String[]) k7f.b(i18Var3, false, false).b));
                            if (fi7Var != null) {
                                a2 = fi7Var.b(a2);
                            }
                            hl4Var = new hl4(hl4Var2.a, hl4Var2.b, hl4Var2.c, hl4Var2.d, hl4Var2.e, hl4Var2.g, hl4Var2.h, hl4Var2.j, hl4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                ob3Var2.m(f2, false);
                            } else if (z2) {
                                ob3Var2.m(f2, false);
                            } else {
                                i18 i18Var4 = new i18(f2);
                                ob3Var2.c(i18Var4.a, 0, f2, false);
                                i18Var4.O(4);
                                fi7 fi7Var2 = new fi7(sq5.u(zg8.d(i18Var4)));
                                if (fi7Var != null) {
                                    fi7Var2 = fi7Var.b(fi7Var2);
                                }
                                hl4Var = new hl4(hl4Var2.a, hl4Var2.b, hl4Var2.c, hl4Var2.d, hl4Var2.e, hl4Var2.g, hl4Var2.h, hl4Var2.j, hl4Var2.k, fi7Var2);
                            }
                        }
                        hl4Var2 = hl4Var;
                    }
                    z4 = false;
                }
                String str = egc.a;
                this.j = hl4Var2;
                z5 = e2;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            np4 c = this.j.c(bArr, this.i);
            v5c v5cVar = this.g;
            String str2 = egc.a;
            mp4 a3 = c.a();
            a3.r = oi7.n("audio/flac");
            irb.w(a3, v5cVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((ob3) q84Var).f = 0;
            i18 i18Var5 = new i18(2);
            ob3 ob3Var3 = (ob3) q84Var;
            ob3Var3.d(i18Var5.a, 0, 2, false);
            int H = i18Var5.H();
            if ((H >> 2) != 16382) {
                ob3Var3.f = 0;
                throw l18.a("First frame does not start with sync code.", null);
            }
            ob3Var3.f = 0;
            this.l = H;
            r84 r84Var = this.f;
            String str3 = egc.a;
            long j5 = ob3Var3.d;
            long j6 = ob3Var3.c;
            this.j.getClass();
            hl4 hl4Var3 = this.j;
            uh2 uh2Var = hl4Var3.k;
            if (uh2Var != null && ((long[]) uh2Var.b).length > 0) {
                qc0Var = new qc0(hl4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || hl4Var3.j <= 0) {
                i = 0;
                qc0Var = new qc0(hl4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = hl4Var3.c;
                yu3 yu3Var = new yu3(hl4Var3, (byte) 21);
                kp kpVar = new kp(hl4Var3, i5);
                long b2 = hl4Var3.b();
                long j7 = hl4Var3.j;
                int i7 = hl4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = hl4Var3.a;
                    j = 64 + (((((i8 != hl4Var3.b || i8 <= 0) ? 4096L : i8) * hl4Var3.g) * hl4Var3.h) / 8);
                }
                el4 el4Var = new el4(yu3Var, kpVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = el4Var;
                qc0Var = el4Var.a;
            }
            r84Var.m0(qc0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            llb.c();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        el4 el4Var2 = this.m;
        if (el4Var2 != null && el4Var2.c != null) {
            return el4Var2.a((ob3) q84Var, w11Var);
        }
        if (this.o == -1) {
            hl4 hl4Var4 = this.j;
            ((ob3) q84Var).f = 0;
            ob3 ob3Var4 = (ob3) q84Var;
            ob3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            ob3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            ob3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            i18 i18Var6 = new i18(r10);
            byte[] bArr5 = i18Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int j8 = ob3Var4.j(i9, r10 - i9, bArr5);
                if (j8 == -1) {
                    break;
                }
                i9 += j8;
            }
            i18Var6.M(i9);
            ob3Var4.f = 0;
            try {
                I = i18Var6.I();
                if (objArr == false) {
                    I *= hl4Var4.b;
                }
                j3 = hl4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw l18.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            i18 i18Var7 = this.b;
            int i10 = i18Var7.c;
            if (i10 < 32768) {
                int read = ((ob3) q84Var).read(i18Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    i18Var7.M(i10 + read);
                } else if (i18Var7.a() == 0) {
                    long j9 = this.o * 1000000;
                    hl4 hl4Var5 = this.j;
                    String str4 = egc.a;
                    this.g.a(j9 / hl4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = i18Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                i18Var7.O(Math.min(i13 - i12, i18Var7.a()));
            }
            this.j.getClass();
            int i14 = i18Var7.b;
            while (true) {
                int i15 = i18Var7.c - 16;
                w11 w11Var2 = this.e;
                if (i14 <= i15) {
                    i18Var7.N(i14);
                    if (cqe.a(i18Var7, this.j, this.l, w11Var2)) {
                        i18Var7.N(i14);
                        j2 = w11Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = i18Var7.c;
                            if (i14 > i16 - this.k) {
                                i18Var7.N(i16);
                                break;
                            }
                            i18Var7.N(i14);
                            try {
                                z = cqe.a(i18Var7, this.j, this.l, w11Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (i18Var7.b > i18Var7.c) {
                                z = false;
                            }
                            if (z) {
                                i18Var7.N(i14);
                                j2 = w11Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        i18Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = i18Var7.b - i11;
            i18Var7.N(i11);
            this.g.e(i17, i18Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j10 = this.o * 1000000;
                hl4 hl4Var6 = this.j;
                String str5 = egc.a;
                this.g.a(j10 / hl4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = i18Var7.a.length - i18Var7.c;
            if (i18Var7.a() < 16 && length < 16) {
                int a4 = i18Var7.a();
                byte[] bArr6 = i18Var7.a;
                System.arraycopy(bArr6, i18Var7.b, bArr6, 0, a4);
                i18Var7.N(0);
                i18Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        ob3 ob3Var = (ob3) q84Var;
        iqe.a(ob3Var, false, false);
        i18 i18Var = new i18(4);
        ob3Var.d(i18Var.a, 0, 4, false);
        return i18Var.C() == 1716281667;
    }

    @Override // p84
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            el4 el4Var = this.m;
            if (el4Var != null) {
                el4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.f = r84Var;
        this.g = r84Var.e0(0, 1);
        r84Var.C();
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
