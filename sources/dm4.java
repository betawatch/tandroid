// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dm4 implements l94 {
    public n94 f;
    public a7c g;
    public gj7 i;
    public fm4 j;
    public int k;
    public int l;
    public cm4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final m28 b = new m28(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final h21 e = new h21();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // l94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(m94 m94Var, h21 h21Var) {
        fm4 fm4Var;
        int i;
        t3a ad0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((ic3) m94Var).f = 0;
            ic3 ic3Var = (ic3) m94Var;
            long e = ic3Var.e();
            gj7 a = ore.a(ic3Var, z3, z2);
            ic3Var.l((int) (ic3Var.e() - e), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((ic3) m94Var).d(bArr, 0, bArr.length, false);
            ((ic3) m94Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            m28 m28Var = new m28(4);
            ((ic3) m94Var).c(m28Var.a, 0, 4, false);
            if (m28Var.C() != 1716281667) {
                throw p28.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            fm4 fm4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((ic3) m94Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                ne1 ne1Var = new ne1(i2, bArr2);
                ic3 ic3Var2 = (ic3) m94Var;
                ic3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e2 = ne1Var.e();
                int f = ne1Var.f(r10);
                int f2 = ne1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    ic3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    fm4Var2 = new fm4(i2, bArr3);
                } else {
                    if (fm4Var2 == null) {
                        ze8.d();
                        return z4 ? 1 : 0;
                    }
                    gj7 gj7Var = fm4Var2.l;
                    if (f == i3) {
                        m28 m28Var2 = new m28(f2);
                        ic3Var2.c(m28Var2.a, z4 ? 1 : 0, f2, z4);
                        fm4Var2 = new fm4(fm4Var2.a, fm4Var2.b, fm4Var2.c, fm4Var2.d, fm4Var2.e, fm4Var2.g, fm4Var2.h, fm4Var2.j, ore.b(m28Var2), fm4Var2.l);
                    } else {
                        if (f == i2) {
                            m28 m28Var3 = new m28(f2);
                            ic3Var2.c(m28Var3.a, 0, f2, false);
                            m28Var3.O(i2);
                            gj7 a2 = ttc.a(Arrays.asList((String[]) o8f.b(m28Var3, false, false).b));
                            if (gj7Var != null) {
                                a2 = gj7Var.b(a2);
                            }
                            fm4Var = new fm4(fm4Var2.a, fm4Var2.b, fm4Var2.c, fm4Var2.d, fm4Var2.e, fm4Var2.g, fm4Var2.h, fm4Var2.j, fm4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                ic3Var2.l(f2, false);
                            } else if (z2) {
                                ic3Var2.l(f2, false);
                            } else {
                                m28 m28Var4 = new m28(f2);
                                ic3Var2.c(m28Var4.a, 0, f2, false);
                                m28Var4.O(4);
                                gj7 gj7Var2 = new gj7(pr5.u(di8.d(m28Var4)));
                                if (gj7Var != null) {
                                    gj7Var2 = gj7Var.b(gj7Var2);
                                }
                                fm4Var = new fm4(fm4Var2.a, fm4Var2.b, fm4Var2.c, fm4Var2.d, fm4Var2.e, fm4Var2.g, fm4Var2.h, fm4Var2.j, fm4Var2.k, gj7Var2);
                            }
                        }
                        fm4Var2 = fm4Var;
                    }
                    z4 = false;
                }
                String str = jhc.a;
                this.j = fm4Var2;
                z5 = e2;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            kq4 c = this.j.c(bArr, this.i);
            a7c a7cVar = this.g;
            String str2 = jhc.a;
            jq4 a3 = c.a();
            a3.r = pj7.n("audio/flac");
            nsb.w(a3, a7cVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((ic3) m94Var).f = 0;
            m28 m28Var5 = new m28(2);
            ic3 ic3Var3 = (ic3) m94Var;
            ic3Var3.d(m28Var5.a, 0, 2, false);
            int H = m28Var5.H();
            if ((H >> 2) != 16382) {
                ic3Var3.f = 0;
                throw p28.a("First frame does not start with sync code.", null);
            }
            ic3Var3.f = 0;
            this.l = H;
            n94 n94Var = this.f;
            String str3 = jhc.a;
            long j5 = ic3Var3.d;
            long j6 = ic3Var3.c;
            this.j.getClass();
            fm4 fm4Var3 = this.j;
            u07 u07Var = fm4Var3.k;
            if (u07Var != null && ((long[]) u07Var.b).length > 0) {
                ad0Var = new ad0(fm4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || fm4Var3.j <= 0) {
                i = 0;
                ad0Var = new ad0(fm4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = fm4Var3.c;
                pv3 pv3Var = new pv3(fm4Var3, (byte) 22);
                jp jpVar = new jp(fm4Var3, i5);
                long b2 = fm4Var3.b();
                long j7 = fm4Var3.j;
                int i7 = fm4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = fm4Var3.a;
                    j = 64 + (((((i8 != fm4Var3.b || i8 <= 0) ? 4096L : i8) * fm4Var3.g) * fm4Var3.h) / 8);
                }
                cm4 cm4Var = new cm4(pv3Var, jpVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = cm4Var;
                ad0Var = cm4Var.a;
            }
            n94Var.f0(ad0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            qmb.c();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        cm4 cm4Var2 = this.m;
        if (cm4Var2 != null && cm4Var2.c != null) {
            return cm4Var2.a((ic3) m94Var, h21Var);
        }
        if (this.o == -1) {
            fm4 fm4Var4 = this.j;
            ((ic3) m94Var).f = 0;
            ic3 ic3Var4 = (ic3) m94Var;
            ic3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            ic3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            ic3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            m28 m28Var6 = new m28(r10);
            byte[] bArr5 = m28Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int h = ic3Var4.h(i9, r10 - i9, bArr5);
                if (h == -1) {
                    break;
                }
                i9 += h;
            }
            m28Var6.M(i9);
            ic3Var4.f = 0;
            try {
                I = m28Var6.I();
                if (objArr == false) {
                    I *= fm4Var4.b;
                }
                j3 = fm4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw p28.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            m28 m28Var7 = this.b;
            int i10 = m28Var7.c;
            if (i10 < 32768) {
                int read = ((ic3) m94Var).read(m28Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    m28Var7.M(i10 + read);
                } else if (m28Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    fm4 fm4Var5 = this.j;
                    String str4 = jhc.a;
                    this.g.a(j8 / fm4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = m28Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                m28Var7.O(Math.min(i13 - i12, m28Var7.a()));
            }
            this.j.getClass();
            int i14 = m28Var7.b;
            while (true) {
                int i15 = m28Var7.c - 16;
                h21 h21Var2 = this.e;
                if (i14 <= i15) {
                    m28Var7.N(i14);
                    if (kre.a(m28Var7, this.j, this.l, h21Var2)) {
                        m28Var7.N(i14);
                        j2 = h21Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = m28Var7.c;
                            if (i14 > i16 - this.k) {
                                m28Var7.N(i16);
                                break;
                            }
                            m28Var7.N(i14);
                            try {
                                z = kre.a(m28Var7, this.j, this.l, h21Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (m28Var7.b > m28Var7.c) {
                                z = false;
                            }
                            if (z) {
                                m28Var7.N(i14);
                                j2 = h21Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        m28Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = m28Var7.b - i11;
            m28Var7.N(i11);
            this.g.e(i17, m28Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                fm4 fm4Var6 = this.j;
                String str5 = jhc.a;
                this.g.a(j9 / fm4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = m28Var7.a.length - m28Var7.c;
            if (m28Var7.a() < 16 && length < 16) {
                int a4 = m28Var7.a();
                byte[] bArr6 = m28Var7.a;
                System.arraycopy(bArr6, m28Var7.b, bArr6, 0, a4);
                m28Var7.N(0);
                m28Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        ic3 ic3Var = (ic3) m94Var;
        ore.a(ic3Var, false, false);
        m28 m28Var = new m28(4);
        ic3Var.d(m28Var.a, 0, 4, false);
        return m28Var.C() == 1716281667;
    }

    @Override // l94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            cm4 cm4Var = this.m;
            if (cm4Var != null) {
                cm4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        this.f = n94Var;
        this.g = n94Var.c0(0, 1);
        n94Var.B();
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }
}
