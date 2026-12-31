// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class km4 implements w94 {
    public y94 f;
    public m8f g;
    public ij7 i;
    public mm4 j;
    public int k;
    public int l;
    public jm4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final h48 b = new h48(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final d31 e = new d31();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
        mm4 mm4Var;
        int i;
        a3a ke0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((ec3) x94Var).f = 0;
            ec3 ec3Var = (ec3) x94Var;
            long i2 = ec3Var.i();
            ij7 a = fxh.a(ec3Var, z3, z2);
            ec3Var.j((int) (ec3Var.i() - i2), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((ec3) x94Var).f(bArr, 0, bArr.length, false);
            ((ec3) x94Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i3 = 4;
        int i4 = 3;
        if (b == 2) {
            h48 h48Var = new h48(4);
            ((ec3) x94Var).e(h48Var.a, 0, 4, false);
            if (h48Var.C() != 1716281667) {
                throw k48.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i5 = 6;
        if (b == 3) {
            boolean z4 = false;
            mm4 mm4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((ec3) x94Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i3];
                af1 af1Var = new af1(i3, bArr2);
                ec3 ec3Var2 = (ec3) x94Var;
                ec3Var2.f(bArr2, z4 ? 1 : 0, i3, z4);
                boolean e = af1Var.e();
                int f = af1Var.f(r10);
                int f2 = af1Var.f(24) + i3;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    ec3Var2.e(bArr3, z4 ? 1 : 0, 38, z4);
                    mm4Var2 = new mm4(i3, bArr3);
                } else {
                    if (mm4Var2 == null) {
                        h58.d();
                        return z4 ? 1 : 0;
                    }
                    ij7 ij7Var = mm4Var2.l;
                    if (f == i4) {
                        h48 h48Var2 = new h48(f2);
                        ec3Var2.e(h48Var2.a, z4 ? 1 : 0, f2, z4);
                        mm4Var2 = new mm4(mm4Var2.a, mm4Var2.b, mm4Var2.c, mm4Var2.d, mm4Var2.e, mm4Var2.g, mm4Var2.h, mm4Var2.j, fxh.b(h48Var2), mm4Var2.l);
                    } else {
                        if (f == i3) {
                            h48 h48Var3 = new h48(f2);
                            ec3Var2.e(h48Var3.a, 0, f2, false);
                            h48Var3.O(i3);
                            ij7 a2 = pxf.a(Arrays.asList(tei.b(h48Var3, false, false).a));
                            if (ij7Var != null) {
                                a2 = ij7Var.b(a2);
                            }
                            mm4Var = new mm4(mm4Var2.a, mm4Var2.b, mm4Var2.c, mm4Var2.d, mm4Var2.e, mm4Var2.g, mm4Var2.h, mm4Var2.j, mm4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i5) {
                                ec3Var2.j(f2, false);
                            } else if (z2) {
                                ec3Var2.j(f2, false);
                            } else {
                                h48 h48Var4 = new h48(f2);
                                ec3Var2.e(h48Var4.a, 0, f2, false);
                                h48Var4.O(4);
                                ij7 ij7Var2 = new ij7(vr5.u(zi8.d(h48Var4)));
                                if (ij7Var != null) {
                                    ij7Var2 = ij7Var.b(ij7Var2);
                                }
                                mm4Var = new mm4(mm4Var2.a, mm4Var2.b, mm4Var2.c, mm4Var2.d, mm4Var2.e, mm4Var2.g, mm4Var2.h, mm4Var2.j, mm4Var2.k, ij7Var2);
                            }
                        }
                        mm4Var2 = mm4Var;
                    }
                    z4 = false;
                }
                String str = pjf.a;
                this.j = mm4Var2;
                z5 = e;
                i3 = 4;
                i4 = 3;
                r10 = 7;
                i5 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            qq4 c = this.j.c(bArr, this.i);
            m8f m8fVar = this.g;
            String str2 = pjf.a;
            pq4 a3 = c.a();
            a3.r = rj7.n("audio/flac");
            loa.t(a3, m8fVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((ec3) x94Var).f = 0;
            h48 h48Var5 = new h48(2);
            ec3 ec3Var3 = (ec3) x94Var;
            ec3Var3.f(h48Var5.a, 0, 2, false);
            int H = h48Var5.H();
            if ((H >> 2) != 16382) {
                ec3Var3.f = 0;
                throw k48.a("First frame does not start with sync code.", null);
            }
            ec3Var3.f = 0;
            this.l = H;
            y94 y94Var = this.f;
            String str3 = pjf.a;
            long j5 = ec3Var3.d;
            long j6 = ec3Var3.c;
            this.j.getClass();
            mm4 mm4Var3 = this.j;
            nw3 nw3Var = mm4Var3.k;
            if (nw3Var != null && ((long[]) nw3Var.b).length > 0) {
                ke0Var = new ke0(mm4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || mm4Var3.j <= 0) {
                i = 0;
                ke0Var = new ke0(mm4Var3.b());
            } else {
                int i6 = this.l;
                int i7 = mm4Var3.c;
                et3 et3Var = new et3(mm4Var3, (byte) 25);
                yq yqVar = new yq(mm4Var3, i6);
                long b2 = mm4Var3.b();
                long j7 = mm4Var3.j;
                int i8 = mm4Var3.d;
                i = 0;
                if (i8 > 0) {
                    j = ((i8 + i7) / 2) + 1;
                } else {
                    int i9 = mm4Var3.a;
                    j = 64 + (((((i9 != mm4Var3.b || i9 <= 0) ? 4096L : i9) * mm4Var3.g) * mm4Var3.h) / 8);
                }
                jm4 jm4Var = new jm4(et3Var, yqVar, b2, j7, j5, j6, j, Math.max(6, i7));
                this.m = jm4Var;
                ke0Var = jm4Var.a;
            }
            y94Var.S1(ke0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            une.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        jm4 jm4Var2 = this.m;
        if (jm4Var2 != null && jm4Var2.c != null) {
            return jm4Var2.a((ec3) x94Var, d31Var);
        }
        if (this.o == -1) {
            mm4 mm4Var4 = this.j;
            ((ec3) x94Var).f = 0;
            ec3 ec3Var4 = (ec3) x94Var;
            ec3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            ec3Var4.f(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            ec3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            h48 h48Var6 = new h48(r10);
            byte[] bArr5 = h48Var6.a;
            int i10 = 0;
            while (i10 < r10) {
                int d = ec3Var4.d(i10, r10 - i10, bArr5);
                if (d == -1) {
                    break;
                }
                i10 += d;
            }
            h48Var6.M(i10);
            ec3Var4.f = 0;
            try {
                I = h48Var6.I();
                if (objArr == false) {
                    I *= mm4Var4.b;
                }
                j3 = mm4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw k48.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            h48 h48Var7 = this.b;
            int i11 = h48Var7.c;
            if (i11 < 32768) {
                int read = ((ec3) x94Var).read(h48Var7.a, i11, 32768 - i11);
                r3 = read == -1;
                if (!r3) {
                    h48Var7.M(i11 + read);
                } else if (h48Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    mm4 mm4Var5 = this.j;
                    String str4 = pjf.a;
                    this.g.a(j8 / mm4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i12 = h48Var7.b;
            int i13 = this.n;
            int i14 = this.k;
            if (i13 < i14) {
                h48Var7.O(Math.min(i14 - i13, h48Var7.a()));
            }
            this.j.getClass();
            int i15 = h48Var7.b;
            while (true) {
                int i16 = h48Var7.c - 16;
                d31 d31Var2 = this.e;
                if (i15 <= i16) {
                    h48Var7.N(i15);
                    if (bxh.a(h48Var7, this.j, this.l, d31Var2)) {
                        h48Var7.N(i15);
                        j2 = d31Var2.a;
                        break;
                    }
                    i15++;
                } else {
                    if (r3) {
                        while (true) {
                            int i17 = h48Var7.c;
                            if (i15 > i17 - this.k) {
                                h48Var7.N(i17);
                                break;
                            }
                            h48Var7.N(i15);
                            try {
                                z = bxh.a(h48Var7, this.j, this.l, d31Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (h48Var7.b > h48Var7.c) {
                                z = false;
                            }
                            if (z) {
                                h48Var7.N(i15);
                                j2 = d31Var2.a;
                                break;
                            }
                            i15++;
                        }
                    } else {
                        h48Var7.N(i15);
                    }
                    j2 = -1;
                }
            }
            int i18 = h48Var7.b - i12;
            h48Var7.N(i12);
            this.g.e(i18, h48Var7);
            int i19 = this.n + i18;
            this.n = i19;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                mm4 mm4Var6 = this.j;
                String str5 = pjf.a;
                this.g.a(j9 / mm4Var6.e, 1, i19, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = h48Var7.a.length - h48Var7.c;
            if (h48Var7.a() < 16 && length < 16) {
                int a4 = h48Var7.a();
                byte[] bArr6 = h48Var7.a;
                System.arraycopy(bArr6, h48Var7.b, bArr6, 0, a4);
                h48Var7.N(0);
                h48Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        ec3 ec3Var = (ec3) x94Var;
        fxh.a(ec3Var, false, false);
        h48 h48Var = new h48(4);
        ec3Var.f(h48Var.a, 0, 4, false);
        return h48Var.C() == 1716281667;
    }

    @Override // w94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            jm4 jm4Var = this.m;
            if (jm4Var != null) {
                jm4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.f = y94Var;
        this.g = y94Var.D1(0, 1);
        y94Var.O0();
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
