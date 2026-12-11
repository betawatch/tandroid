// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ln4 implements la4 {
    public na4 f;
    public dac g;
    public kl7 i;
    public nn4 j;
    public int k;
    public int l;
    public kn4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final o58 b = new o58(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final e31 e = new e31();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ma4 ma4Var, e31 e31Var) {
        nn4 nn4Var;
        int i;
        q6a yd0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((kd3) ma4Var).f = 0;
            kd3 kd3Var = (kd3) ma4Var;
            long f = kd3Var.f();
            kl7 a = tue.a(kd3Var, z3, z2);
            kd3Var.l((int) (kd3Var.f() - f), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((kd3) ma4Var).d(bArr, 0, bArr.length, false);
            ((kd3) ma4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            o58 o58Var = new o58(4);
            ((kd3) ma4Var).c(o58Var.a, 0, 4, false);
            if (o58Var.C() != 1716281667) {
                throw r58.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            nn4 nn4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((kd3) ma4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                jf1 jf1Var = new jf1(i2, bArr2);
                kd3 kd3Var2 = (kd3) ma4Var;
                kd3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = jf1Var.e();
                int f2 = jf1Var.f(r10);
                int f3 = jf1Var.f(24) + i2;
                if (f2 == 0) {
                    byte[] bArr3 = new byte[38];
                    kd3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    nn4Var2 = new nn4(i2, bArr3);
                } else {
                    if (nn4Var2 == null) {
                        dc8.i();
                        return z4 ? 1 : 0;
                    }
                    kl7 kl7Var = nn4Var2.l;
                    if (f2 == i3) {
                        o58 o58Var2 = new o58(f3);
                        kd3Var2.c(o58Var2.a, z4 ? 1 : 0, f3, z4);
                        nn4Var2 = new nn4(nn4Var2.a, nn4Var2.b, nn4Var2.c, nn4Var2.d, nn4Var2.e, nn4Var2.g, nn4Var2.h, nn4Var2.j, tue.b(o58Var2), nn4Var2.l);
                    } else {
                        if (f2 == i2) {
                            o58 o58Var3 = new o58(f3);
                            kd3Var2.c(o58Var3.a, 0, f3, false);
                            o58Var3.O(i2);
                            kl7 a2 = xwc.a(Arrays.asList((String[]) zbf.b(o58Var3, false, false).b));
                            if (kl7Var != null) {
                                a2 = kl7Var.b(a2);
                            }
                            nn4Var = new nn4(nn4Var2.a, nn4Var2.b, nn4Var2.c, nn4Var2.d, nn4Var2.e, nn4Var2.g, nn4Var2.h, nn4Var2.j, nn4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f2 != i4) {
                                kd3Var2.l(f3, false);
                            } else if (z2) {
                                kd3Var2.l(f3, false);
                            } else {
                                o58 o58Var4 = new o58(f3);
                                kd3Var2.c(o58Var4.a, 0, f3, false);
                                o58Var4.O(4);
                                kl7 kl7Var2 = new kl7(bu5.u(hl8.d(o58Var4)));
                                if (kl7Var != null) {
                                    kl7Var2 = kl7Var.b(kl7Var2);
                                }
                                nn4Var = new nn4(nn4Var2.a, nn4Var2.b, nn4Var2.c, nn4Var2.d, nn4Var2.e, nn4Var2.g, nn4Var2.h, nn4Var2.j, nn4Var2.k, kl7Var2);
                            }
                        }
                        nn4Var2 = nn4Var;
                    }
                    z4 = false;
                }
                String str = nkc.a;
                this.j = nn4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            sr4 c = this.j.c(bArr, this.i);
            dac dacVar = this.g;
            String str2 = nkc.a;
            rr4 a3 = c.a();
            a3.r = tl7.n("audio/flac");
            gwb.v(a3, dacVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((kd3) ma4Var).f = 0;
            o58 o58Var5 = new o58(2);
            kd3 kd3Var3 = (kd3) ma4Var;
            kd3Var3.d(o58Var5.a, 0, 2, false);
            int H = o58Var5.H();
            if ((H >> 2) != 16382) {
                kd3Var3.f = 0;
                throw r58.a("First frame does not start with sync code.", null);
            }
            kd3Var3.f = 0;
            this.l = H;
            na4 na4Var = this.f;
            String str3 = nkc.a;
            long j5 = kd3Var3.d;
            long j6 = kd3Var3.c;
            this.j.getClass();
            nn4 nn4Var3 = this.j;
            w27 w27Var = nn4Var3.k;
            if (w27Var != null && ((long[]) w27Var.b).length > 0) {
                yd0Var = new yd0(nn4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || nn4Var3.j <= 0) {
                i = 0;
                yd0Var = new yd0(nn4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = nn4Var3.c;
                lw3 lw3Var = new lw3(nn4Var3, (byte) 23);
                jq jqVar = new jq(nn4Var3, i5);
                long b2 = nn4Var3.b();
                long j7 = nn4Var3.j;
                int i7 = nn4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = nn4Var3.a;
                    j = 64 + (((((i8 != nn4Var3.b || i8 <= 0) ? 4096L : i8) * nn4Var3.g) * nn4Var3.h) / 8);
                }
                kn4 kn4Var = new kn4(lw3Var, jqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = kn4Var;
                yd0Var = kn4Var.a;
            }
            na4Var.Q0(yd0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            xpb.b();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        kn4 kn4Var2 = this.m;
        if (kn4Var2 != null && kn4Var2.c != null) {
            return kn4Var2.a((kd3) ma4Var, e31Var);
        }
        if (this.o == -1) {
            nn4 nn4Var4 = this.j;
            ((kd3) ma4Var).f = 0;
            kd3 kd3Var4 = (kd3) ma4Var;
            kd3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            kd3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            kd3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            o58 o58Var6 = new o58(r10);
            byte[] bArr5 = o58Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int h = kd3Var4.h(i9, r10 - i9, bArr5);
                if (h == -1) {
                    break;
                }
                i9 += h;
            }
            o58Var6.M(i9);
            kd3Var4.f = 0;
            try {
                I = o58Var6.I();
                if (objArr == false) {
                    I *= nn4Var4.b;
                }
                j3 = nn4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw r58.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            o58 o58Var7 = this.b;
            int i10 = o58Var7.c;
            if (i10 < 32768) {
                int read = ((kd3) ma4Var).read(o58Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    o58Var7.M(i10 + read);
                } else if (o58Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    nn4 nn4Var5 = this.j;
                    String str4 = nkc.a;
                    this.g.a(j8 / nn4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = o58Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                o58Var7.O(Math.min(i13 - i12, o58Var7.a()));
            }
            this.j.getClass();
            int i14 = o58Var7.b;
            while (true) {
                int i15 = o58Var7.c - 16;
                e31 e31Var2 = this.e;
                if (i14 <= i15) {
                    o58Var7.N(i14);
                    if (pue.a(o58Var7, this.j, this.l, e31Var2)) {
                        o58Var7.N(i14);
                        j2 = e31Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = o58Var7.c;
                            if (i14 > i16 - this.k) {
                                o58Var7.N(i16);
                                break;
                            }
                            o58Var7.N(i14);
                            try {
                                z = pue.a(o58Var7, this.j, this.l, e31Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (o58Var7.b > o58Var7.c) {
                                z = false;
                            }
                            if (z) {
                                o58Var7.N(i14);
                                j2 = e31Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        o58Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = o58Var7.b - i11;
            o58Var7.N(i11);
            this.g.e(i17, o58Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                nn4 nn4Var6 = this.j;
                String str5 = nkc.a;
                this.g.a(j9 / nn4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = o58Var7.a.length - o58Var7.c;
            if (o58Var7.a() < 16 && length < 16) {
                int a4 = o58Var7.a();
                byte[] bArr6 = o58Var7.a;
                System.arraycopy(bArr6, o58Var7.b, bArr6, 0, a4);
                o58Var7.N(0);
                o58Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        kd3 kd3Var = (kd3) ma4Var;
        tue.a(kd3Var, false, false);
        o58 o58Var = new o58(4);
        kd3Var.d(o58Var.a, 0, 4, false);
        return o58Var.C() == 1716281667;
    }

    @Override // la4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            kn4 kn4Var = this.m;
            if (kn4Var != null) {
                kn4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.f = na4Var;
        this.g = na4Var.o0(0, 1);
        na4Var.B();
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
