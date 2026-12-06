// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class in4 implements ia4 {
    public ka4 f;
    public p9c g;
    public rk7 i;
    public kn4 j;
    public int k;
    public int l;
    public hn4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final r48 b = new r48(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final z21 e = new z21();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ja4 ja4Var, z21 z21Var) {
        kn4 kn4Var;
        int i;
        c6a td0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((hd3) ja4Var).f = 0;
            hd3 hd3Var = (hd3) ja4Var;
            long f = hd3Var.f();
            rk7 a = iue.a(hd3Var, z3, z2);
            hd3Var.l((int) (hd3Var.f() - f), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((hd3) ja4Var).d(bArr, 0, bArr.length, false);
            ((hd3) ja4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            r48 r48Var = new r48(4);
            ((hd3) ja4Var).c(r48Var.a, 0, 4, false);
            if (r48Var.C() != 1716281667) {
                throw u48.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            kn4 kn4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((hd3) ja4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                ef1 ef1Var = new ef1(i2, bArr2);
                hd3 hd3Var2 = (hd3) ja4Var;
                hd3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = ef1Var.e();
                int f2 = ef1Var.f(r10);
                int f3 = ef1Var.f(24) + i2;
                if (f2 == 0) {
                    byte[] bArr3 = new byte[38];
                    hd3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    kn4Var2 = new kn4(i2, bArr3);
                } else {
                    if (kn4Var2 == null) {
                        hb8.i();
                        return z4 ? 1 : 0;
                    }
                    rk7 rk7Var = kn4Var2.l;
                    if (f2 == i3) {
                        r48 r48Var2 = new r48(f3);
                        hd3Var2.c(r48Var2.a, z4 ? 1 : 0, f3, z4);
                        kn4Var2 = new kn4(kn4Var2.a, kn4Var2.b, kn4Var2.c, kn4Var2.d, kn4Var2.e, kn4Var2.g, kn4Var2.h, kn4Var2.j, iue.b(r48Var2), kn4Var2.l);
                    } else {
                        if (f2 == i2) {
                            r48 r48Var3 = new r48(f3);
                            hd3Var2.c(r48Var3.a, 0, f3, false);
                            r48Var3.O(i2);
                            rk7 a2 = mwc.a(Arrays.asList((String[]) nbf.b(r48Var3, false, false).b));
                            if (rk7Var != null) {
                                a2 = rk7Var.b(a2);
                            }
                            kn4Var = new kn4(kn4Var2.a, kn4Var2.b, kn4Var2.c, kn4Var2.d, kn4Var2.e, kn4Var2.g, kn4Var2.h, kn4Var2.j, kn4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f2 != i4) {
                                hd3Var2.l(f3, false);
                            } else if (z2) {
                                hd3Var2.l(f3, false);
                            } else {
                                r48 r48Var4 = new r48(f3);
                                hd3Var2.c(r48Var4.a, 0, f3, false);
                                r48Var4.O(4);
                                rk7 rk7Var2 = new rk7(ys5.u(kk8.d(r48Var4)));
                                if (rk7Var != null) {
                                    rk7Var2 = rk7Var.b(rk7Var2);
                                }
                                kn4Var = new kn4(kn4Var2.a, kn4Var2.b, kn4Var2.c, kn4Var2.d, kn4Var2.e, kn4Var2.g, kn4Var2.h, kn4Var2.j, kn4Var2.k, rk7Var2);
                            }
                        }
                        kn4Var2 = kn4Var;
                    }
                    z4 = false;
                }
                String str = dkc.a;
                this.j = kn4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            or4 c = this.j.c(bArr, this.i);
            p9c p9cVar = this.g;
            String str2 = dkc.a;
            nr4 a3 = c.a();
            a3.r = al7.n("audio/flac");
            pvb.v(a3, p9cVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((hd3) ja4Var).f = 0;
            r48 r48Var5 = new r48(2);
            hd3 hd3Var3 = (hd3) ja4Var;
            hd3Var3.d(r48Var5.a, 0, 2, false);
            int H = r48Var5.H();
            if ((H >> 2) != 16382) {
                hd3Var3.f = 0;
                throw u48.a("First frame does not start with sync code.", null);
            }
            hd3Var3.f = 0;
            this.l = H;
            ka4 ka4Var = this.f;
            String str3 = dkc.a;
            long j5 = hd3Var3.d;
            long j6 = hd3Var3.c;
            this.j.getClass();
            kn4 kn4Var3 = this.j;
            e27 e27Var = kn4Var3.k;
            if (e27Var != null && ((long[]) e27Var.b).length > 0) {
                td0Var = new td0(kn4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || kn4Var3.j <= 0) {
                i = 0;
                td0Var = new td0(kn4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = kn4Var3.c;
                ow3 ow3Var = new ow3(kn4Var3, (byte) 22);
                cq cqVar = new cq(kn4Var3, i5);
                long b2 = kn4Var3.b();
                long j7 = kn4Var3.j;
                int i7 = kn4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = kn4Var3.a;
                    j = 64 + (((((i8 != kn4Var3.b || i8 <= 0) ? 4096L : i8) * kn4Var3.g) * kn4Var3.h) / 8);
                }
                hn4 hn4Var = new hn4(ow3Var, cqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = hn4Var;
                td0Var = hn4Var.a;
            }
            ka4Var.l0(td0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            fpb.b();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        hn4 hn4Var2 = this.m;
        if (hn4Var2 != null && hn4Var2.c != null) {
            return hn4Var2.a((hd3) ja4Var, z21Var);
        }
        if (this.o == -1) {
            kn4 kn4Var4 = this.j;
            ((hd3) ja4Var).f = 0;
            hd3 hd3Var4 = (hd3) ja4Var;
            hd3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            hd3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            hd3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            r48 r48Var6 = new r48(r10);
            byte[] bArr5 = r48Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int h = hd3Var4.h(i9, r10 - i9, bArr5);
                if (h == -1) {
                    break;
                }
                i9 += h;
            }
            r48Var6.M(i9);
            hd3Var4.f = 0;
            try {
                I = r48Var6.I();
                if (objArr == false) {
                    I *= kn4Var4.b;
                }
                j3 = kn4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw u48.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            r48 r48Var7 = this.b;
            int i10 = r48Var7.c;
            if (i10 < 32768) {
                int read = ((hd3) ja4Var).read(r48Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    r48Var7.M(i10 + read);
                } else if (r48Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    kn4 kn4Var5 = this.j;
                    String str4 = dkc.a;
                    this.g.a(j8 / kn4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = r48Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                r48Var7.O(Math.min(i13 - i12, r48Var7.a()));
            }
            this.j.getClass();
            int i14 = r48Var7.b;
            while (true) {
                int i15 = r48Var7.c - 16;
                z21 z21Var2 = this.e;
                if (i14 <= i15) {
                    r48Var7.N(i14);
                    if (eue.a(r48Var7, this.j, this.l, z21Var2)) {
                        r48Var7.N(i14);
                        j2 = z21Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = r48Var7.c;
                            if (i14 > i16 - this.k) {
                                r48Var7.N(i16);
                                break;
                            }
                            r48Var7.N(i14);
                            try {
                                z = eue.a(r48Var7, this.j, this.l, z21Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (r48Var7.b > r48Var7.c) {
                                z = false;
                            }
                            if (z) {
                                r48Var7.N(i14);
                                j2 = z21Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        r48Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = r48Var7.b - i11;
            r48Var7.N(i11);
            this.g.e(i17, r48Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                kn4 kn4Var6 = this.j;
                String str5 = dkc.a;
                this.g.a(j9 / kn4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = r48Var7.a.length - r48Var7.c;
            if (r48Var7.a() < 16 && length < 16) {
                int a4 = r48Var7.a();
                byte[] bArr6 = r48Var7.a;
                System.arraycopy(bArr6, r48Var7.b, bArr6, 0, a4);
                r48Var7.N(0);
                r48Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        hd3 hd3Var = (hd3) ja4Var;
        iue.a(hd3Var, false, false);
        r48 r48Var = new r48(4);
        hd3Var.d(r48Var.a, 0, 4, false);
        return r48Var.C() == 1716281667;
    }

    @Override // ia4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            hn4 hn4Var = this.m;
            if (hn4Var != null) {
                hn4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.f = ka4Var;
        this.g = ka4Var.a0(0, 1);
        ka4Var.B();
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
