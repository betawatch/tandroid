// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class co4 implements cb4 {
    public eb4 f;
    public fcc g;
    public lm7 i;
    public eo4 j;
    public int k;
    public int l;
    public bo4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final t68 b = new t68(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final e31 e = new e31();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
        eo4 eo4Var;
        int i;
        y7a zd0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((yd3) db4Var).f = 0;
            yd3 yd3Var = (yd3) db4Var;
            long g = yd3Var.g();
            lm7 a = cxe.a(yd3Var, z3, z2);
            yd3Var.l((int) (yd3Var.g() - g), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((yd3) db4Var).f(bArr, 0, bArr.length, false);
            ((yd3) db4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            t68 t68Var = new t68(4);
            ((yd3) db4Var).d(t68Var.a, 0, 4, false);
            if (t68Var.C() != 1716281667) {
                throw w68.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            eo4 eo4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((yd3) db4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                nf1 nf1Var = new nf1(i2, bArr2);
                yd3 yd3Var2 = (yd3) db4Var;
                yd3Var2.f(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = nf1Var.e();
                int f = nf1Var.f(r10);
                int f2 = nf1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    yd3Var2.d(bArr3, z4 ? 1 : 0, 38, z4);
                    eo4Var2 = new eo4(i2, bArr3);
                } else {
                    if (eo4Var2 == null) {
                        jd8.h();
                        return z4 ? 1 : 0;
                    }
                    lm7 lm7Var = eo4Var2.l;
                    if (f == i3) {
                        t68 t68Var2 = new t68(f2);
                        yd3Var2.d(t68Var2.a, z4 ? 1 : 0, f2, z4);
                        eo4Var2 = new eo4(eo4Var2.a, eo4Var2.b, eo4Var2.c, eo4Var2.d, eo4Var2.e, eo4Var2.g, eo4Var2.h, eo4Var2.j, cxe.b(t68Var2), eo4Var2.l);
                    } else {
                        if (f == i2) {
                            t68 t68Var3 = new t68(f2);
                            yd3Var2.d(t68Var3.a, 0, f2, false);
                            t68Var3.O(i2);
                            lm7 a2 = bzc.a(Arrays.asList((String[]) fef.b(t68Var3, false, false).b));
                            if (lm7Var != null) {
                                a2 = lm7Var.b(a2);
                            }
                            eo4Var = new eo4(eo4Var2.a, eo4Var2.b, eo4Var2.c, eo4Var2.d, eo4Var2.e, eo4Var2.g, eo4Var2.h, eo4Var2.j, eo4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                yd3Var2.l(f2, false);
                            } else if (z2) {
                                yd3Var2.l(f2, false);
                            } else {
                                t68 t68Var4 = new t68(f2);
                                yd3Var2.d(t68Var4.a, 0, f2, false);
                                t68Var4.O(4);
                                lm7 lm7Var2 = new lm7(zu5.u(lm8.d(t68Var4)));
                                if (lm7Var != null) {
                                    lm7Var2 = lm7Var.b(lm7Var2);
                                }
                                eo4Var = new eo4(eo4Var2.a, eo4Var2.b, eo4Var2.c, eo4Var2.d, eo4Var2.e, eo4Var2.g, eo4Var2.h, eo4Var2.j, eo4Var2.k, lm7Var2);
                            }
                        }
                        eo4Var2 = eo4Var;
                    }
                    z4 = false;
                }
                String str = pmc.a;
                this.j = eo4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            is4 c = this.j.c(bArr, this.i);
            fcc fccVar = this.g;
            String str2 = pmc.a;
            hs4 a3 = c.a();
            a3.r = um7.n("audio/flac");
            l4c.v(a3, fccVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((yd3) db4Var).f = 0;
            t68 t68Var5 = new t68(2);
            yd3 yd3Var3 = (yd3) db4Var;
            yd3Var3.f(t68Var5.a, 0, 2, false);
            int H = t68Var5.H();
            if ((H >> 2) != 16382) {
                yd3Var3.f = 0;
                throw w68.a("First frame does not start with sync code.", null);
            }
            yd3Var3.f = 0;
            this.l = H;
            eb4 eb4Var = this.f;
            String str3 = pmc.a;
            long j5 = yd3Var3.d;
            long j6 = yd3Var3.c;
            this.j.getClass();
            eo4 eo4Var3 = this.j;
            v37 v37Var = eo4Var3.k;
            if (v37Var != null && ((long[]) v37Var.b).length > 0) {
                zd0Var = new zd0(eo4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || eo4Var3.j <= 0) {
                i = 0;
                zd0Var = new zd0(eo4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = eo4Var3.c;
                hx3 hx3Var = new hx3(eo4Var3, (byte) 22);
                kq kqVar = new kq(eo4Var3, i5);
                long b2 = eo4Var3.b();
                long j7 = eo4Var3.j;
                int i7 = eo4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = eo4Var3.a;
                    j = 64 + (((((i8 != eo4Var3.b || i8 <= 0) ? 4096L : i8) * eo4Var3.g) * eo4Var3.h) / 8);
                }
                bo4 bo4Var = new bo4(hx3Var, kqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = bo4Var;
                zd0Var = bo4Var.a;
            }
            eb4Var.w0(zd0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            trb.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        bo4 bo4Var2 = this.m;
        if (bo4Var2 != null && bo4Var2.c != null) {
            return bo4Var2.a((yd3) db4Var, e31Var);
        }
        if (this.o == -1) {
            eo4 eo4Var4 = this.j;
            ((yd3) db4Var).f = 0;
            yd3 yd3Var4 = (yd3) db4Var;
            yd3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            yd3Var4.f(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            yd3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            t68 t68Var6 = new t68(r10);
            byte[] bArr5 = t68Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int e2 = yd3Var4.e(i9, r10 - i9, bArr5);
                if (e2 == -1) {
                    break;
                }
                i9 += e2;
            }
            t68Var6.M(i9);
            yd3Var4.f = 0;
            try {
                I = t68Var6.I();
                if (objArr == false) {
                    I *= eo4Var4.b;
                }
                j3 = eo4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw w68.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            t68 t68Var7 = this.b;
            int i10 = t68Var7.c;
            if (i10 < 32768) {
                int read = ((yd3) db4Var).read(t68Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    t68Var7.M(i10 + read);
                } else if (t68Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    eo4 eo4Var5 = this.j;
                    String str4 = pmc.a;
                    this.g.a(j8 / eo4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = t68Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                t68Var7.O(Math.min(i13 - i12, t68Var7.a()));
            }
            this.j.getClass();
            int i14 = t68Var7.b;
            while (true) {
                int i15 = t68Var7.c - 16;
                e31 e31Var2 = this.e;
                if (i14 <= i15) {
                    t68Var7.N(i14);
                    if (ywe.a(t68Var7, this.j, this.l, e31Var2)) {
                        t68Var7.N(i14);
                        j2 = e31Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = t68Var7.c;
                            if (i14 > i16 - this.k) {
                                t68Var7.N(i16);
                                break;
                            }
                            t68Var7.N(i14);
                            try {
                                z = ywe.a(t68Var7, this.j, this.l, e31Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (t68Var7.b > t68Var7.c) {
                                z = false;
                            }
                            if (z) {
                                t68Var7.N(i14);
                                j2 = e31Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        t68Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = t68Var7.b - i11;
            t68Var7.N(i11);
            this.g.e(i17, t68Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                eo4 eo4Var6 = this.j;
                String str5 = pmc.a;
                this.g.a(j9 / eo4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = t68Var7.a.length - t68Var7.c;
            if (t68Var7.a() < 16 && length < 16) {
                int a4 = t68Var7.a();
                byte[] bArr6 = t68Var7.a;
                System.arraycopy(bArr6, t68Var7.b, bArr6, 0, a4);
                t68Var7.N(0);
                t68Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        yd3 yd3Var = (yd3) db4Var;
        cxe.a(yd3Var, false, false);
        t68 t68Var = new t68(4);
        yd3Var.f(t68Var.a, 0, 4, false);
        return t68Var.C() == 1716281667;
    }

    @Override // cb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            bo4 bo4Var = this.m;
            if (bo4Var != null) {
                bo4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // cb4
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.f = eb4Var;
        this.g = eb4Var.m0(0, 1);
        eb4Var.C();
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }
}
