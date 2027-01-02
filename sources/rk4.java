// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rk4 implements e84 {
    public g84 f;
    public p8f g;
    public tg7 i;
    public tk4 j;
    public int k;
    public int l;
    public qk4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final r18 b = new r18(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final y21 e = new y21();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
        tk4 tk4Var;
        int i;
        qy9 je0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((ab3) f84Var).f = 0;
            ab3 ab3Var = (ab3) f84Var;
            long k = ab3Var.k();
            tg7 a = gxh.a(ab3Var, z3, z2);
            ab3Var.h((int) (ab3Var.k() - k), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((ab3) f84Var).j(bArr, 0, bArr.length, false);
            ((ab3) f84Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            r18 r18Var = new r18(4);
            ((ab3) f84Var).f(r18Var.a, 0, 4, false);
            if (r18Var.C() != 1716281667) {
                throw u18.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            tk4 tk4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((ab3) f84Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                ue1 ue1Var = new ue1(i2, bArr2);
                ab3 ab3Var2 = (ab3) f84Var;
                ab3Var2.j(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = ue1Var.e();
                int f = ue1Var.f(r10);
                int f2 = ue1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    ab3Var2.f(bArr3, z4 ? 1 : 0, 38, z4);
                    tk4Var2 = new tk4(i2, bArr3);
                } else {
                    if (tk4Var2 == null) {
                        r28.d();
                        return z4 ? 1 : 0;
                    }
                    tg7 tg7Var = tk4Var2.l;
                    if (f == i3) {
                        r18 r18Var2 = new r18(f2);
                        ab3Var2.f(r18Var2.a, z4 ? 1 : 0, f2, z4);
                        tk4Var2 = new tk4(tk4Var2.a, tk4Var2.b, tk4Var2.c, tk4Var2.d, tk4Var2.e, tk4Var2.g, tk4Var2.h, tk4Var2.j, gxh.b(r18Var2), tk4Var2.l);
                    } else {
                        if (f == i2) {
                            r18 r18Var3 = new r18(f2);
                            ab3Var2.f(r18Var3.a, 0, f2, false);
                            r18Var3.O(i2);
                            tg7 a2 = nxf.a(Arrays.asList(ifi.b(r18Var3, false, false).a));
                            if (tg7Var != null) {
                                a2 = tg7Var.b(a2);
                            }
                            tk4Var = new tk4(tk4Var2.a, tk4Var2.b, tk4Var2.c, tk4Var2.d, tk4Var2.e, tk4Var2.g, tk4Var2.h, tk4Var2.j, tk4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                ab3Var2.h(f2, false);
                            } else if (z2) {
                                ab3Var2.h(f2, false);
                            } else {
                                r18 r18Var4 = new r18(f2);
                                ab3Var2.f(r18Var4.a, 0, f2, false);
                                r18Var4.O(4);
                                tg7 tg7Var2 = new tg7(xp5.u(fg8.d(r18Var4)));
                                if (tg7Var != null) {
                                    tg7Var2 = tg7Var.b(tg7Var2);
                                }
                                tk4Var = new tk4(tk4Var2.a, tk4Var2.b, tk4Var2.c, tk4Var2.d, tk4Var2.e, tk4Var2.g, tk4Var2.h, tk4Var2.j, tk4Var2.k, tg7Var2);
                            }
                        }
                        tk4Var2 = tk4Var;
                    }
                    z4 = false;
                }
                String str = ojf.a;
                this.j = tk4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            wo4 c = this.j.c(bArr, this.i);
            p8f p8fVar = this.g;
            String str2 = ojf.a;
            vo4 a3 = c.a();
            a3.r = ch7.n("audio/flac");
            dja.s(a3, p8fVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((ab3) f84Var).f = 0;
            r18 r18Var5 = new r18(2);
            ab3 ab3Var3 = (ab3) f84Var;
            ab3Var3.j(r18Var5.a, 0, 2, false);
            int H = r18Var5.H();
            if ((H >> 2) != 16382) {
                ab3Var3.f = 0;
                throw u18.a("First frame does not start with sync code.", null);
            }
            ab3Var3.f = 0;
            this.l = H;
            g84 g84Var = this.f;
            String str3 = ojf.a;
            long j5 = ab3Var3.d;
            long j6 = ab3Var3.c;
            this.j.getClass();
            tk4 tk4Var3 = this.j;
            cu3 cu3Var = tk4Var3.k;
            if (cu3Var != null && ((long[]) cu3Var.b).length > 0) {
                je0Var = new je0(tk4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || tk4Var3.j <= 0) {
                i = 0;
                je0Var = new je0(tk4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = tk4Var3.c;
                ur3 ur3Var = new ur3(tk4Var3, (byte) 25);
                yq yqVar = new yq(tk4Var3, i5);
                long b2 = tk4Var3.b();
                long j7 = tk4Var3.j;
                int i7 = tk4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = tk4Var3.a;
                    j = 64 + (((((i8 != tk4Var3.b || i8 <= 0) ? 4096L : i8) * tk4Var3.g) * tk4Var3.h) / 8);
                }
                qk4 qk4Var = new qk4(ur3Var, yqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = qk4Var;
                je0Var = qk4Var.a;
            }
            g84Var.I1(je0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            fce.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        qk4 qk4Var2 = this.m;
        if (qk4Var2 != null && qk4Var2.c != null) {
            return qk4Var2.a((ab3) f84Var, y21Var);
        }
        if (this.o == -1) {
            tk4 tk4Var4 = this.j;
            ((ab3) f84Var).f = 0;
            ab3 ab3Var4 = (ab3) f84Var;
            ab3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            ab3Var4.j(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            ab3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            r18 r18Var6 = new r18(r10);
            byte[] bArr5 = r18Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int d = ab3Var4.d(i9, r10 - i9, bArr5);
                if (d == -1) {
                    break;
                }
                i9 += d;
            }
            r18Var6.M(i9);
            ab3Var4.f = 0;
            try {
                I = r18Var6.I();
                if (objArr == false) {
                    I *= tk4Var4.b;
                }
                j3 = tk4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw u18.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            r18 r18Var7 = this.b;
            int i10 = r18Var7.c;
            if (i10 < 32768) {
                int read = ((ab3) f84Var).read(r18Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    r18Var7.M(i10 + read);
                } else if (r18Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    tk4 tk4Var5 = this.j;
                    String str4 = ojf.a;
                    this.g.a(j8 / tk4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = r18Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                r18Var7.O(Math.min(i13 - i12, r18Var7.a()));
            }
            this.j.getClass();
            int i14 = r18Var7.b;
            while (true) {
                int i15 = r18Var7.c - 16;
                y21 y21Var2 = this.e;
                if (i14 <= i15) {
                    r18Var7.N(i14);
                    if (cxh.a(r18Var7, this.j, this.l, y21Var2)) {
                        r18Var7.N(i14);
                        j2 = y21Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = r18Var7.c;
                            if (i14 > i16 - this.k) {
                                r18Var7.N(i16);
                                break;
                            }
                            r18Var7.N(i14);
                            try {
                                z = cxh.a(r18Var7, this.j, this.l, y21Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (r18Var7.b > r18Var7.c) {
                                z = false;
                            }
                            if (z) {
                                r18Var7.N(i14);
                                j2 = y21Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        r18Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = r18Var7.b - i11;
            r18Var7.N(i11);
            this.g.e(i17, r18Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                tk4 tk4Var6 = this.j;
                String str5 = ojf.a;
                this.g.a(j9 / tk4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = r18Var7.a.length - r18Var7.c;
            if (r18Var7.a() < 16 && length < 16) {
                int a4 = r18Var7.a();
                byte[] bArr6 = r18Var7.a;
                System.arraycopy(bArr6, r18Var7.b, bArr6, 0, a4);
                r18Var7.N(0);
                r18Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        ab3 ab3Var = (ab3) f84Var;
        gxh.a(ab3Var, false, false);
        r18 r18Var = new r18(4);
        ab3Var.j(r18Var.a, 0, 4, false);
        return r18Var.C() == 1716281667;
    }

    @Override // e84
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            qk4 qk4Var = this.m;
            if (qk4Var != null) {
                qk4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.f = g84Var;
        this.g = g84Var.D1(0, 1);
        g84Var.J0();
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
