// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gn4 implements ea4 {
    public ga4 f;
    public j9c g;
    public lk7 i;
    public in4 j;
    public int k;
    public int l;
    public fn4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final l48 b = new l48(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final u21 e = new u21();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, u21 u21Var) {
        in4 in4Var;
        int i;
        s5a od0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((bd3) fa4Var).f = 0;
            bd3 bd3Var = (bd3) fa4Var;
            long e = bd3Var.e();
            lk7 a = due.a(bd3Var, z3, z2);
            bd3Var.l((int) (bd3Var.e() - e), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((bd3) fa4Var).d(bArr, 0, bArr.length, false);
            ((bd3) fa4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            l48 l48Var = new l48(4);
            ((bd3) fa4Var).c(l48Var.a, 0, 4, false);
            if (l48Var.C() != 1716281667) {
                throw o48.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            in4 in4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((bd3) fa4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                af1 af1Var = new af1(i2, bArr2);
                bd3 bd3Var2 = (bd3) fa4Var;
                bd3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e2 = af1Var.e();
                int f = af1Var.f(r10);
                int f2 = af1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    bd3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    in4Var2 = new in4(i2, bArr3);
                } else {
                    if (in4Var2 == null) {
                        ab8.i();
                        return z4 ? 1 : 0;
                    }
                    lk7 lk7Var = in4Var2.l;
                    if (f == i3) {
                        l48 l48Var2 = new l48(f2);
                        bd3Var2.c(l48Var2.a, z4 ? 1 : 0, f2, z4);
                        in4Var2 = new in4(in4Var2.a, in4Var2.b, in4Var2.c, in4Var2.d, in4Var2.e, in4Var2.g, in4Var2.h, in4Var2.j, due.b(l48Var2), in4Var2.l);
                    } else {
                        if (f == i2) {
                            l48 l48Var3 = new l48(f2);
                            bd3Var2.c(l48Var3.a, 0, f2, false);
                            l48Var3.O(i2);
                            lk7 a2 = fwc.a(Arrays.asList((String[]) hbf.b(l48Var3, false, false).b));
                            if (lk7Var != null) {
                                a2 = lk7Var.b(a2);
                            }
                            in4Var = new in4(in4Var2.a, in4Var2.b, in4Var2.c, in4Var2.d, in4Var2.e, in4Var2.g, in4Var2.h, in4Var2.j, in4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                bd3Var2.l(f2, false);
                            } else if (z2) {
                                bd3Var2.l(f2, false);
                            } else {
                                l48 l48Var4 = new l48(f2);
                                bd3Var2.c(l48Var4.a, 0, f2, false);
                                l48Var4.O(4);
                                lk7 lk7Var2 = new lk7(rs5.u(ck8.d(l48Var4)));
                                if (lk7Var != null) {
                                    lk7Var2 = lk7Var.b(lk7Var2);
                                }
                                in4Var = new in4(in4Var2.a, in4Var2.b, in4Var2.c, in4Var2.d, in4Var2.e, in4Var2.g, in4Var2.h, in4Var2.j, in4Var2.k, lk7Var2);
                            }
                        }
                        in4Var2 = in4Var;
                    }
                    z4 = false;
                }
                String str = wjc.a;
                this.j = in4Var2;
                z5 = e2;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            mr4 c = this.j.c(bArr, this.i);
            j9c j9cVar = this.g;
            String str2 = wjc.a;
            lr4 a3 = c.a();
            a3.r = uk7.n("audio/flac");
            wub.w(a3, j9cVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((bd3) fa4Var).f = 0;
            l48 l48Var5 = new l48(2);
            bd3 bd3Var3 = (bd3) fa4Var;
            bd3Var3.d(l48Var5.a, 0, 2, false);
            int H = l48Var5.H();
            if ((H >> 2) != 16382) {
                bd3Var3.f = 0;
                throw o48.a("First frame does not start with sync code.", null);
            }
            bd3Var3.f = 0;
            this.l = H;
            ga4 ga4Var = this.f;
            String str3 = wjc.a;
            long j5 = bd3Var3.d;
            long j6 = bd3Var3.c;
            this.j.getClass();
            in4 in4Var3 = this.j;
            y17 y17Var = in4Var3.k;
            if (y17Var != null && ((long[]) y17Var.b).length > 0) {
                od0Var = new od0(in4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || in4Var3.j <= 0) {
                i = 0;
                od0Var = new od0(in4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = in4Var3.c;
                kw3 kw3Var = new kw3(in4Var3, (byte) 22);
                xp xpVar = new xp(in4Var3, i5);
                long b2 = in4Var3.b();
                long j7 = in4Var3.j;
                int i7 = in4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = in4Var3.a;
                    j = 64 + (((((i8 != in4Var3.b || i8 <= 0) ? 4096L : i8) * in4Var3.g) * in4Var3.h) / 8);
                }
                fn4 fn4Var = new fn4(kw3Var, xpVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = fn4Var;
                od0Var = fn4Var.a;
            }
            ga4Var.m0(od0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            xob.b();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        fn4 fn4Var2 = this.m;
        if (fn4Var2 != null && fn4Var2.c != null) {
            return fn4Var2.a((bd3) fa4Var, u21Var);
        }
        if (this.o == -1) {
            in4 in4Var4 = this.j;
            ((bd3) fa4Var).f = 0;
            bd3 bd3Var4 = (bd3) fa4Var;
            bd3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            bd3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            bd3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            l48 l48Var6 = new l48(r10);
            byte[] bArr5 = l48Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int h = bd3Var4.h(i9, r10 - i9, bArr5);
                if (h == -1) {
                    break;
                }
                i9 += h;
            }
            l48Var6.M(i9);
            bd3Var4.f = 0;
            try {
                I = l48Var6.I();
                if (objArr == false) {
                    I *= in4Var4.b;
                }
                j3 = in4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw o48.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            l48 l48Var7 = this.b;
            int i10 = l48Var7.c;
            if (i10 < 32768) {
                int read = ((bd3) fa4Var).read(l48Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    l48Var7.M(i10 + read);
                } else if (l48Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    in4 in4Var5 = this.j;
                    String str4 = wjc.a;
                    this.g.a(j8 / in4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = l48Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                l48Var7.O(Math.min(i13 - i12, l48Var7.a()));
            }
            this.j.getClass();
            int i14 = l48Var7.b;
            while (true) {
                int i15 = l48Var7.c - 16;
                u21 u21Var2 = this.e;
                if (i14 <= i15) {
                    l48Var7.N(i14);
                    if (zte.a(l48Var7, this.j, this.l, u21Var2)) {
                        l48Var7.N(i14);
                        j2 = u21Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = l48Var7.c;
                            if (i14 > i16 - this.k) {
                                l48Var7.N(i16);
                                break;
                            }
                            l48Var7.N(i14);
                            try {
                                z = zte.a(l48Var7, this.j, this.l, u21Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (l48Var7.b > l48Var7.c) {
                                z = false;
                            }
                            if (z) {
                                l48Var7.N(i14);
                                j2 = u21Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        l48Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = l48Var7.b - i11;
            l48Var7.N(i11);
            this.g.e(i17, l48Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                in4 in4Var6 = this.j;
                String str5 = wjc.a;
                this.g.a(j9 / in4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = l48Var7.a.length - l48Var7.c;
            if (l48Var7.a() < 16 && length < 16) {
                int a4 = l48Var7.a();
                byte[] bArr6 = l48Var7.a;
                System.arraycopy(bArr6, l48Var7.b, bArr6, 0, a4);
                l48Var7.N(0);
                l48Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var = (bd3) fa4Var;
        due.a(bd3Var, false, false);
        l48 l48Var = new l48(4);
        bd3Var.d(l48Var.a, 0, 4, false);
        return l48Var.C() == 1716281667;
    }

    @Override // ea4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            fn4 fn4Var = this.m;
            if (fn4Var != null) {
                fn4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
        this.g = ga4Var.e0(0, 1);
        ga4Var.B();
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
