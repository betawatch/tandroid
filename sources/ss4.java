// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ss4 implements mf4 {
    public of4 f;
    public z5e g;
    public mt7 i;
    public vs4 j;
    public int k;
    public int l;
    public rs4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final te8 b = new te8(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final q41 e = new q41();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
        vs4 vs4Var;
        int i;
        aha if0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((pg3) nf4Var).f = 0;
            pg3 pg3Var = (pg3) nf4Var;
            long h = pg3Var.h();
            mt7 a = jug.a(pg3Var, z3, z2);
            pg3Var.j((int) (pg3Var.h() - h), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((pg3) nf4Var).e(bArr, 0, bArr.length, false);
            ((pg3) nf4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            te8 te8Var = new te8(4);
            ((pg3) nf4Var).d(te8Var.a, 0, 4, false);
            if (te8Var.C() != 1716281667) {
                throw we8.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            vs4 vs4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((pg3) nf4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                xg1 xg1Var = new xg1(i2, bArr2);
                pg3 pg3Var2 = (pg3) nf4Var;
                pg3Var2.e(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = xg1Var.e();
                int f = xg1Var.f(r10);
                int f2 = xg1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    pg3Var2.d(bArr3, z4 ? 1 : 0, 38, z4);
                    vs4Var2 = new vs4(i2, bArr3);
                } else {
                    if (vs4Var2 == null) {
                        lf8.d();
                        return z4 ? 1 : 0;
                    }
                    mt7 mt7Var = vs4Var2.l;
                    if (f == i3) {
                        te8 te8Var2 = new te8(f2);
                        pg3Var2.d(te8Var2.a, z4 ? 1 : 0, f2, z4);
                        vs4Var2 = new vs4(vs4Var2.a, vs4Var2.b, vs4Var2.c, vs4Var2.d, vs4Var2.e, vs4Var2.g, vs4Var2.h, vs4Var2.j, jug.b(te8Var2), vs4Var2.l);
                    } else {
                        if (f == i2) {
                            te8 te8Var3 = new te8(f2);
                            pg3Var2.d(te8Var3.a, 0, f2, false);
                            te8Var3.O(i2);
                            mt7 a2 = fve.a(Arrays.asList((String[]) dbh.b(te8Var3, false, false).b));
                            if (mt7Var != null) {
                                a2 = mt7Var.b(a2);
                            }
                            vs4Var = new vs4(vs4Var2.a, vs4Var2.b, vs4Var2.c, vs4Var2.d, vs4Var2.e, vs4Var2.g, vs4Var2.h, vs4Var2.j, vs4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                pg3Var2.j(f2, false);
                            } else if (z2) {
                                pg3Var2.j(f2, false);
                            } else {
                                te8 te8Var4 = new te8(f2);
                                pg3Var2.d(te8Var4.a, 0, f2, false);
                                te8Var4.O(4);
                                mt7 mt7Var2 = new mt7(t06.u(lu8.d(te8Var4)));
                                if (mt7Var != null) {
                                    mt7Var2 = mt7Var.b(mt7Var2);
                                }
                                vs4Var = new vs4(vs4Var2.a, vs4Var2.b, vs4Var2.c, vs4Var2.d, vs4Var2.e, vs4Var2.g, vs4Var2.h, vs4Var2.j, vs4Var2.k, mt7Var2);
                            }
                        }
                        vs4Var2 = vs4Var;
                    }
                    z4 = false;
                }
                String str = ghe.a;
                this.j = vs4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            cx4 c = this.j.c(bArr, this.i);
            z5e z5eVar = this.g;
            String str2 = ghe.a;
            bx4 a3 = c.a();
            a3.r = vt7.n("audio/flac");
            ayb.t(a3, z5eVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((pg3) nf4Var).f = 0;
            te8 te8Var5 = new te8(2);
            pg3 pg3Var3 = (pg3) nf4Var;
            pg3Var3.e(te8Var5.a, 0, 2, false);
            int H = te8Var5.H();
            if ((H >> 2) != 16382) {
                pg3Var3.f = 0;
                throw we8.a("First frame does not start with sync code.", null);
            }
            pg3Var3.f = 0;
            this.l = H;
            of4 of4Var = this.f;
            String str3 = ghe.a;
            long j5 = pg3Var3.d;
            long j6 = pg3Var3.c;
            this.j.getClass();
            vs4 vs4Var3 = this.j;
            us4 us4Var = vs4Var3.k;
            if (us4Var != null && ((long[]) us4Var.b).length > 0) {
                if0Var = new if0(vs4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || vs4Var3.j <= 0) {
                i = 0;
                if0Var = new if0(vs4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = vs4Var3.c;
                ux3 ux3Var = new ux3(vs4Var3, (byte) 25);
                jr jrVar = new jr(vs4Var3, i5);
                long b2 = vs4Var3.b();
                long j7 = vs4Var3.j;
                int i7 = vs4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = vs4Var3.a;
                    j = 64 + (((((i8 != vs4Var3.b || i8 <= 0) ? 4096L : i8) * vs4Var3.g) * vs4Var3.h) / 8);
                }
                rs4 rs4Var = new rs4(ux3Var, jrVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = rs4Var;
                if0Var = rs4Var.a;
            }
            of4Var.F0(if0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            dld.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        rs4 rs4Var2 = this.m;
        if (rs4Var2 != null && rs4Var2.c != null) {
            return rs4Var2.a((pg3) nf4Var, q41Var);
        }
        if (this.o == -1) {
            vs4 vs4Var4 = this.j;
            ((pg3) nf4Var).f = 0;
            pg3 pg3Var4 = (pg3) nf4Var;
            pg3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            pg3Var4.e(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            pg3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            te8 te8Var6 = new te8(r10);
            byte[] bArr5 = te8Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int f3 = pg3Var4.f(i9, r10 - i9, bArr5);
                if (f3 == -1) {
                    break;
                }
                i9 += f3;
            }
            te8Var6.M(i9);
            pg3Var4.f = 0;
            try {
                I = te8Var6.I();
                if (objArr == false) {
                    I *= vs4Var4.b;
                }
                j3 = vs4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw we8.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            te8 te8Var7 = this.b;
            int i10 = te8Var7.c;
            if (i10 < 32768) {
                int read = ((pg3) nf4Var).read(te8Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    te8Var7.M(i10 + read);
                } else if (te8Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    vs4 vs4Var5 = this.j;
                    String str4 = ghe.a;
                    this.g.a(j8 / vs4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = te8Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                te8Var7.O(Math.min(i13 - i12, te8Var7.a()));
            }
            this.j.getClass();
            int i14 = te8Var7.b;
            while (true) {
                int i15 = te8Var7.c - 16;
                q41 q41Var2 = this.e;
                if (i14 <= i15) {
                    te8Var7.N(i14);
                    if (iug.a(te8Var7, this.j, this.l, q41Var2)) {
                        te8Var7.N(i14);
                        j2 = q41Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = te8Var7.c;
                            if (i14 > i16 - this.k) {
                                te8Var7.N(i16);
                                break;
                            }
                            te8Var7.N(i14);
                            try {
                                z = iug.a(te8Var7, this.j, this.l, q41Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (te8Var7.b > te8Var7.c) {
                                z = false;
                            }
                            if (z) {
                                te8Var7.N(i14);
                                j2 = q41Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        te8Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = te8Var7.b - i11;
            te8Var7.N(i11);
            this.g.e(i17, te8Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                vs4 vs4Var6 = this.j;
                String str5 = ghe.a;
                this.g.a(j9 / vs4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = te8Var7.a.length - te8Var7.c;
            if (te8Var7.a() < 16 && length < 16) {
                int a4 = te8Var7.a();
                byte[] bArr6 = te8Var7.a;
                System.arraycopy(bArr6, te8Var7.b, bArr6, 0, a4);
                te8Var7.N(0);
                te8Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        pg3 pg3Var = (pg3) nf4Var;
        jug.a(pg3Var, false, false);
        te8 te8Var = new te8(4);
        pg3Var.e(te8Var.a, 0, 4, false);
        return te8Var.C() == 1716281667;
    }

    @Override // mf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            rs4 rs4Var = this.m;
            if (rs4Var != null) {
                rs4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        this.f = of4Var;
        this.g = of4Var.E0(0, 1);
        of4Var.S();
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }
}
