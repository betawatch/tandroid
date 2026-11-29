// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class il4 implements h94 {
    public j94 f;
    public y4c g;
    public yh7 i;
    public kl4 j;
    public int k;
    public int l;
    public hl4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final n08 b = new n08(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final v21 e = new v21();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
        kl4 kl4Var;
        int i;
        s1a qd0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((kc3) i94Var).f = 0;
            kc3 kc3Var = (kc3) i94Var;
            long e = kc3Var.e();
            yh7 a = woe.a(kc3Var, z3, z2);
            kc3Var.m((int) (kc3Var.e() - e), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((kc3) i94Var).d(bArr, 0, bArr.length, false);
            ((kc3) i94Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            n08 n08Var = new n08(4);
            ((kc3) i94Var).c(n08Var.a, 0, 4, false);
            if (n08Var.C() != 1716281667) {
                throw q08.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            kl4 kl4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((kc3) i94Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                ze1 ze1Var = new ze1(i2, bArr2);
                kc3 kc3Var2 = (kc3) i94Var;
                kc3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e2 = ze1Var.e();
                int f = ze1Var.f(r10);
                int f2 = ze1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    kc3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    kl4Var2 = new kl4(i2, bArr3);
                } else {
                    if (kl4Var2 == null) {
                        vr8.c();
                        return z4 ? 1 : 0;
                    }
                    yh7 yh7Var = kl4Var2.l;
                    if (f == i3) {
                        n08 n08Var2 = new n08(f2);
                        kc3Var2.c(n08Var2.a, z4 ? 1 : 0, f2, z4);
                        kl4Var2 = new kl4(kl4Var2.a, kl4Var2.b, kl4Var2.c, kl4Var2.d, kl4Var2.e, kl4Var2.g, kl4Var2.h, kl4Var2.j, woe.b(n08Var2), kl4Var2.l);
                    } else {
                        if (f == i2) {
                            n08 n08Var3 = new n08(f2);
                            kc3Var2.c(n08Var3.a, 0, f2, false);
                            n08Var3.O(i2);
                            yh7 a2 = qrc.a(Arrays.asList((String[]) d6f.b(n08Var3, false, false).b));
                            if (yh7Var != null) {
                                a2 = yh7Var.b(a2);
                            }
                            kl4Var = new kl4(kl4Var2.a, kl4Var2.b, kl4Var2.c, kl4Var2.d, kl4Var2.e, kl4Var2.g, kl4Var2.h, kl4Var2.j, kl4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                kc3Var2.m(f2, false);
                            } else if (z2) {
                                kc3Var2.m(f2, false);
                            } else {
                                n08 n08Var4 = new n08(f2);
                                kc3Var2.c(n08Var4.a, 0, f2, false);
                                n08Var4.O(4);
                                yh7 yh7Var2 = new yh7(kq5.u(bg8.d(n08Var4)));
                                if (yh7Var != null) {
                                    yh7Var2 = yh7Var.b(yh7Var2);
                                }
                                kl4Var = new kl4(kl4Var2.a, kl4Var2.b, kl4Var2.c, kl4Var2.d, kl4Var2.e, kl4Var2.g, kl4Var2.h, kl4Var2.j, kl4Var2.k, yh7Var2);
                            }
                        }
                        kl4Var2 = kl4Var;
                    }
                    z4 = false;
                }
                String str = ifc.a;
                this.j = kl4Var2;
                z5 = e2;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            np4 c = this.j.c(bArr, this.i);
            y4c y4cVar = this.g;
            String str2 = ifc.a;
            mp4 a3 = c.a();
            a3.r = hi7.n("audio/flac");
            yqb.v(a3, y4cVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((kc3) i94Var).f = 0;
            n08 n08Var5 = new n08(2);
            kc3 kc3Var3 = (kc3) i94Var;
            kc3Var3.d(n08Var5.a, 0, 2, false);
            int H = n08Var5.H();
            if ((H >> 2) != 16382) {
                kc3Var3.f = 0;
                throw q08.a("First frame does not start with sync code.", null);
            }
            kc3Var3.f = 0;
            this.l = H;
            j94 j94Var = this.f;
            String str3 = ifc.a;
            long j5 = kc3Var3.d;
            long j6 = kc3Var3.c;
            this.j.getClass();
            kl4 kl4Var3 = this.j;
            nz6 nz6Var = kl4Var3.k;
            if (nz6Var != null && ((long[]) nz6Var.b).length > 0) {
                qd0Var = new qd0(kl4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || kl4Var3.j <= 0) {
                i = 0;
                qd0Var = new qd0(kl4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = kl4Var3.c;
                ks3 ks3Var = new ks3(kl4Var3, (byte) 25);
                kq kqVar = new kq(kl4Var3, i5);
                long b2 = kl4Var3.b();
                long j7 = kl4Var3.j;
                int i7 = kl4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = kl4Var3.a;
                    j = 64 + (((((i8 != kl4Var3.b || i8 <= 0) ? 4096L : i8) * kl4Var3.g) * kl4Var3.h) / 8);
                }
                hl4 hl4Var = new hl4(ks3Var, kqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = hl4Var;
                qd0Var = hl4Var.a;
            }
            j94Var.m0(qd0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            okb.c();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        hl4 hl4Var2 = this.m;
        if (hl4Var2 != null && hl4Var2.c != null) {
            return hl4Var2.a((kc3) i94Var, v21Var);
        }
        if (this.o == -1) {
            kl4 kl4Var4 = this.j;
            ((kc3) i94Var).f = 0;
            kc3 kc3Var4 = (kc3) i94Var;
            kc3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            kc3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            kc3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            n08 n08Var6 = new n08(r10);
            byte[] bArr5 = n08Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int j8 = kc3Var4.j(i9, r10 - i9, bArr5);
                if (j8 == -1) {
                    break;
                }
                i9 += j8;
            }
            n08Var6.M(i9);
            kc3Var4.f = 0;
            try {
                I = n08Var6.I();
                if (objArr == false) {
                    I *= kl4Var4.b;
                }
                j3 = kl4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw q08.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            n08 n08Var7 = this.b;
            int i10 = n08Var7.c;
            if (i10 < 32768) {
                int read = ((kc3) i94Var).read(n08Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    n08Var7.M(i10 + read);
                } else if (n08Var7.a() == 0) {
                    long j9 = this.o * 1000000;
                    kl4 kl4Var5 = this.j;
                    String str4 = ifc.a;
                    this.g.a(j9 / kl4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = n08Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                n08Var7.O(Math.min(i13 - i12, n08Var7.a()));
            }
            this.j.getClass();
            int i14 = n08Var7.b;
            while (true) {
                int i15 = n08Var7.c - 16;
                v21 v21Var2 = this.e;
                if (i14 <= i15) {
                    n08Var7.N(i14);
                    if (uoe.a(n08Var7, this.j, this.l, v21Var2)) {
                        n08Var7.N(i14);
                        j2 = v21Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = n08Var7.c;
                            if (i14 > i16 - this.k) {
                                n08Var7.N(i16);
                                break;
                            }
                            n08Var7.N(i14);
                            try {
                                z = uoe.a(n08Var7, this.j, this.l, v21Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (n08Var7.b > n08Var7.c) {
                                z = false;
                            }
                            if (z) {
                                n08Var7.N(i14);
                                j2 = v21Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        n08Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = n08Var7.b - i11;
            n08Var7.N(i11);
            this.g.e(i17, n08Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j10 = this.o * 1000000;
                kl4 kl4Var6 = this.j;
                String str5 = ifc.a;
                this.g.a(j10 / kl4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = n08Var7.a.length - n08Var7.c;
            if (n08Var7.a() < 16 && length < 16) {
                int a4 = n08Var7.a();
                byte[] bArr6 = n08Var7.a;
                System.arraycopy(bArr6, n08Var7.b, bArr6, 0, a4);
                n08Var7.N(0);
                n08Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        kc3 kc3Var = (kc3) i94Var;
        woe.a(kc3Var, false, false);
        n08 n08Var = new n08(4);
        kc3Var.d(n08Var.a, 0, 4, false);
        return n08Var.C() == 1716281667;
    }

    @Override // h94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            hl4 hl4Var = this.m;
            if (hl4Var != null) {
                hl4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.f = j94Var;
        this.g = j94Var.e0(0, 1);
        j94Var.B();
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
