// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class cm4 implements k94 {
    public m94 f;
    public c7c g;
    public gj7 i;
    public em4 j;
    public int k;
    public int l;
    public bm4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final n28 b = new n28(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final h21 e = new h21();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(l94 l94Var, h21 h21Var) {
        em4 em4Var;
        int i;
        u3a ad0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((ic3) l94Var).f = 0;
            ic3 ic3Var = (ic3) l94Var;
            long e = ic3Var.e();
            gj7 a = pre.a(ic3Var, z3, z2);
            ic3Var.l((int) (ic3Var.e() - e), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((ic3) l94Var).d(bArr, 0, bArr.length, false);
            ((ic3) l94Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            n28 n28Var = new n28(4);
            ((ic3) l94Var).c(n28Var.a, 0, 4, false);
            if (n28Var.C() != 1716281667) {
                throw q28.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            em4 em4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((ic3) l94Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                ne1 ne1Var = new ne1(i2, bArr2);
                ic3 ic3Var2 = (ic3) l94Var;
                ic3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e2 = ne1Var.e();
                int f = ne1Var.f(r10);
                int f2 = ne1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    ic3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    em4Var2 = new em4(i2, bArr3);
                } else {
                    if (em4Var2 == null) {
                        af8.d();
                        return z4 ? 1 : 0;
                    }
                    gj7 gj7Var = em4Var2.l;
                    if (f == i3) {
                        n28 n28Var2 = new n28(f2);
                        ic3Var2.c(n28Var2.a, z4 ? 1 : 0, f2, z4);
                        em4Var2 = new em4(em4Var2.a, em4Var2.b, em4Var2.c, em4Var2.d, em4Var2.e, em4Var2.g, em4Var2.h, em4Var2.j, pre.b(n28Var2), em4Var2.l);
                    } else {
                        if (f == i2) {
                            n28 n28Var3 = new n28(f2);
                            ic3Var2.c(n28Var3.a, 0, f2, false);
                            n28Var3.O(i2);
                            gj7 a2 = vtc.a(Arrays.asList((String[]) p8f.b(n28Var3, false, false).b));
                            if (gj7Var != null) {
                                a2 = gj7Var.b(a2);
                            }
                            em4Var = new em4(em4Var2.a, em4Var2.b, em4Var2.c, em4Var2.d, em4Var2.e, em4Var2.g, em4Var2.h, em4Var2.j, em4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                ic3Var2.l(f2, false);
                            } else if (z2) {
                                ic3Var2.l(f2, false);
                            } else {
                                n28 n28Var4 = new n28(f2);
                                ic3Var2.c(n28Var4.a, 0, f2, false);
                                n28Var4.O(4);
                                gj7 gj7Var2 = new gj7(or5.u(ei8.d(n28Var4)));
                                if (gj7Var != null) {
                                    gj7Var2 = gj7Var.b(gj7Var2);
                                }
                                em4Var = new em4(em4Var2.a, em4Var2.b, em4Var2.c, em4Var2.d, em4Var2.e, em4Var2.g, em4Var2.h, em4Var2.j, em4Var2.k, gj7Var2);
                            }
                        }
                        em4Var2 = em4Var;
                    }
                    z4 = false;
                }
                String str = mhc.a;
                this.j = em4Var2;
                z5 = e2;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            jq4 c = this.j.c(bArr, this.i);
            c7c c7cVar = this.g;
            String str2 = mhc.a;
            iq4 a3 = c.a();
            a3.r = pj7.n("audio/flac");
            psb.w(a3, c7cVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((ic3) l94Var).f = 0;
            n28 n28Var5 = new n28(2);
            ic3 ic3Var3 = (ic3) l94Var;
            ic3Var3.d(n28Var5.a, 0, 2, false);
            int H = n28Var5.H();
            if ((H >> 2) != 16382) {
                ic3Var3.f = 0;
                throw q28.a("First frame does not start with sync code.", null);
            }
            ic3Var3.f = 0;
            this.l = H;
            m94 m94Var = this.f;
            String str3 = mhc.a;
            long j5 = ic3Var3.d;
            long j6 = ic3Var3.c;
            this.j.getClass();
            em4 em4Var3 = this.j;
            t07 t07Var = em4Var3.k;
            if (t07Var != null && ((long[]) t07Var.b).length > 0) {
                ad0Var = new ad0(em4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || em4Var3.j <= 0) {
                i = 0;
                ad0Var = new ad0(em4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = em4Var3.c;
                ov3 ov3Var = new ov3(em4Var3, (byte) 22);
                jp jpVar = new jp(em4Var3, i5);
                long b2 = em4Var3.b();
                long j7 = em4Var3.j;
                int i7 = em4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = em4Var3.a;
                    j = 64 + (((((i8 != em4Var3.b || i8 <= 0) ? 4096L : i8) * em4Var3.g) * em4Var3.h) / 8);
                }
                bm4 bm4Var = new bm4(ov3Var, jpVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = bm4Var;
                ad0Var = bm4Var.a;
            }
            m94Var.f0(ad0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            rmb.c();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        bm4 bm4Var2 = this.m;
        if (bm4Var2 != null && bm4Var2.c != null) {
            return bm4Var2.a((ic3) l94Var, h21Var);
        }
        if (this.o == -1) {
            em4 em4Var4 = this.j;
            ((ic3) l94Var).f = 0;
            ic3 ic3Var4 = (ic3) l94Var;
            ic3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            ic3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            ic3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            n28 n28Var6 = new n28(r10);
            byte[] bArr5 = n28Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int h = ic3Var4.h(i9, r10 - i9, bArr5);
                if (h == -1) {
                    break;
                }
                i9 += h;
            }
            n28Var6.M(i9);
            ic3Var4.f = 0;
            try {
                I = n28Var6.I();
                if (objArr == false) {
                    I *= em4Var4.b;
                }
                j3 = em4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw q28.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            n28 n28Var7 = this.b;
            int i10 = n28Var7.c;
            if (i10 < 32768) {
                int read = ((ic3) l94Var).read(n28Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    n28Var7.M(i10 + read);
                } else if (n28Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    em4 em4Var5 = this.j;
                    String str4 = mhc.a;
                    this.g.a(j8 / em4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = n28Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                n28Var7.O(Math.min(i13 - i12, n28Var7.a()));
            }
            this.j.getClass();
            int i14 = n28Var7.b;
            while (true) {
                int i15 = n28Var7.c - 16;
                h21 h21Var2 = this.e;
                if (i14 <= i15) {
                    n28Var7.N(i14);
                    if (lre.a(n28Var7, this.j, this.l, h21Var2)) {
                        n28Var7.N(i14);
                        j2 = h21Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = n28Var7.c;
                            if (i14 > i16 - this.k) {
                                n28Var7.N(i16);
                                break;
                            }
                            n28Var7.N(i14);
                            try {
                                z = lre.a(n28Var7, this.j, this.l, h21Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (n28Var7.b > n28Var7.c) {
                                z = false;
                            }
                            if (z) {
                                n28Var7.N(i14);
                                j2 = h21Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        n28Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = n28Var7.b - i11;
            n28Var7.N(i11);
            this.g.e(i17, n28Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                em4 em4Var6 = this.j;
                String str5 = mhc.a;
                this.g.a(j9 / em4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = n28Var7.a.length - n28Var7.c;
            if (n28Var7.a() < 16 && length < 16) {
                int a4 = n28Var7.a();
                byte[] bArr6 = n28Var7.a;
                System.arraycopy(bArr6, n28Var7.b, bArr6, 0, a4);
                n28Var7.N(0);
                n28Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        ic3 ic3Var = (ic3) l94Var;
        pre.a(ic3Var, false, false);
        n28 n28Var = new n28(4);
        ic3Var.d(n28Var.a, 0, 4, false);
        return n28Var.C() == 1716281667;
    }

    @Override // k94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            bm4 bm4Var = this.m;
            if (bm4Var != null) {
                bm4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // k94
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        this.f = m94Var;
        this.g = m94Var.c0(0, 1);
        m94Var.B();
    }

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
