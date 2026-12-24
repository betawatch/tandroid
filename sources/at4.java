// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class at4 implements tf4 {
    public vf4 f;
    public vmc g;
    public qt7 i;
    public dt4 j;
    public int k;
    public int l;
    public zs4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final ye8 b = new ye8(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final w41 e = new w41();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
        dt4 dt4Var;
        int i;
        iha kf0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((xg3) uf4Var).f = 0;
            xg3 xg3Var = (xg3) uf4Var;
            long m = xg3Var.m();
            qt7 a = cbf.a(xg3Var, z3, z2);
            xg3Var.i((int) (xg3Var.m() - m), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((xg3) uf4Var).h(bArr, 0, bArr.length, false);
            ((xg3) uf4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            ye8 ye8Var = new ye8(4);
            ((xg3) uf4Var).f(ye8Var.a, 0, 4, false);
            if (ye8Var.C() != 1716281667) {
                throw bf8.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            dt4 dt4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((xg3) uf4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                dh1 dh1Var = new dh1(i2, bArr2);
                xg3 xg3Var2 = (xg3) uf4Var;
                xg3Var2.h(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = dh1Var.e();
                int f = dh1Var.f(r10);
                int f2 = dh1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    xg3Var2.f(bArr3, z4 ? 1 : 0, 38, z4);
                    dt4Var2 = new dt4(i2, bArr3);
                } else {
                    if (dt4Var2 == null) {
                        qf8.d();
                        return z4 ? 1 : 0;
                    }
                    qt7 qt7Var = dt4Var2.l;
                    if (f == i3) {
                        ye8 ye8Var2 = new ye8(f2);
                        xg3Var2.f(ye8Var2.a, z4 ? 1 : 0, f2, z4);
                        dt4Var2 = new dt4(dt4Var2.a, dt4Var2.b, dt4Var2.c, dt4Var2.d, dt4Var2.e, dt4Var2.g, dt4Var2.h, dt4Var2.j, cbf.b(ye8Var2), dt4Var2.l);
                    } else {
                        if (f == i2) {
                            ye8 ye8Var3 = new ye8(f2);
                            xg3Var2.f(ye8Var3.a, 0, f2, false);
                            ye8Var3.O(i2);
                            qt7 a2 = ybd.a(Arrays.asList((String[]) prf.b(ye8Var3, false, false).b));
                            if (qt7Var != null) {
                                a2 = qt7Var.b(a2);
                            }
                            dt4Var = new dt4(dt4Var2.a, dt4Var2.b, dt4Var2.c, dt4Var2.d, dt4Var2.e, dt4Var2.g, dt4Var2.h, dt4Var2.j, dt4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                xg3Var2.i(f2, false);
                            } else if (z2) {
                                xg3Var2.i(f2, false);
                            } else {
                                ye8 ye8Var4 = new ye8(f2);
                                xg3Var2.f(ye8Var4.a, 0, f2, false);
                                ye8Var4.O(4);
                                qt7 qt7Var2 = new qt7(b16.u(pu8.d(ye8Var4)));
                                if (qt7Var != null) {
                                    qt7Var2 = qt7Var.b(qt7Var2);
                                }
                                dt4Var = new dt4(dt4Var2.a, dt4Var2.b, dt4Var2.c, dt4Var2.d, dt4Var2.e, dt4Var2.g, dt4Var2.h, dt4Var2.j, dt4Var2.k, qt7Var2);
                            }
                        }
                        dt4Var2 = dt4Var;
                    }
                    z4 = false;
                }
                String str = ayc.a;
                this.j = dt4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            ix4 c = this.j.c(bArr, this.i);
            vmc vmcVar = this.g;
            String str2 = ayc.a;
            hx4 a3 = c.a();
            a3.r = zt7.n("audio/flac");
            xyb.t(a3, vmcVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((xg3) uf4Var).f = 0;
            ye8 ye8Var5 = new ye8(2);
            xg3 xg3Var3 = (xg3) uf4Var;
            xg3Var3.h(ye8Var5.a, 0, 2, false);
            int H = ye8Var5.H();
            if ((H >> 2) != 16382) {
                xg3Var3.f = 0;
                throw bf8.a("First frame does not start with sync code.", null);
            }
            xg3Var3.f = 0;
            this.l = H;
            vf4 vf4Var = this.f;
            String str3 = ayc.a;
            long j5 = xg3Var3.d;
            long j6 = xg3Var3.c;
            this.j.getClass();
            dt4 dt4Var3 = this.j;
            ct4 ct4Var = dt4Var3.k;
            if (ct4Var != null && ((long[]) ct4Var.b).length > 0) {
                kf0Var = new kf0(dt4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || dt4Var3.j <= 0) {
                i = 0;
                kf0Var = new kf0(dt4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = dt4Var3.c;
                ay3 ay3Var = new ay3(dt4Var3, (byte) 25);
                lr lrVar = new lr(dt4Var3, i5);
                long b2 = dt4Var3.b();
                long j7 = dt4Var3.j;
                int i7 = dt4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = dt4Var3.a;
                    j = 64 + (((((i8 != dt4Var3.b || i8 <= 0) ? 4096L : i8) * dt4Var3.g) * dt4Var3.h) / 8);
                }
                zs4 zs4Var = new zs4(ay3Var, lrVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = zs4Var;
                kf0Var = zs4Var.a;
            }
            vf4Var.A1(kf0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            w5c.e();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        zs4 zs4Var2 = this.m;
        if (zs4Var2 != null && zs4Var2.c != null) {
            return zs4Var2.a((xg3) uf4Var, w41Var);
        }
        if (this.o == -1) {
            dt4 dt4Var4 = this.j;
            ((xg3) uf4Var).f = 0;
            xg3 xg3Var4 = (xg3) uf4Var;
            xg3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            xg3Var4.h(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            xg3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            ye8 ye8Var6 = new ye8(r10);
            byte[] bArr5 = ye8Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int c2 = xg3Var4.c(i9, r10 - i9, bArr5);
                if (c2 == -1) {
                    break;
                }
                i9 += c2;
            }
            ye8Var6.M(i9);
            xg3Var4.f = 0;
            try {
                I = ye8Var6.I();
                if (objArr == false) {
                    I *= dt4Var4.b;
                }
                j3 = dt4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw bf8.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            ye8 ye8Var7 = this.b;
            int i10 = ye8Var7.c;
            if (i10 < 32768) {
                int read = ((xg3) uf4Var).read(ye8Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    ye8Var7.M(i10 + read);
                } else if (ye8Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    dt4 dt4Var5 = this.j;
                    String str4 = ayc.a;
                    this.g.a(j8 / dt4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = ye8Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                ye8Var7.O(Math.min(i13 - i12, ye8Var7.a()));
            }
            this.j.getClass();
            int i14 = ye8Var7.b;
            while (true) {
                int i15 = ye8Var7.c - 16;
                w41 w41Var2 = this.e;
                if (i14 <= i15) {
                    ye8Var7.N(i14);
                    if (xaf.a(ye8Var7, this.j, this.l, w41Var2)) {
                        ye8Var7.N(i14);
                        j2 = w41Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = ye8Var7.c;
                            if (i14 > i16 - this.k) {
                                ye8Var7.N(i16);
                                break;
                            }
                            ye8Var7.N(i14);
                            try {
                                z = xaf.a(ye8Var7, this.j, this.l, w41Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (ye8Var7.b > ye8Var7.c) {
                                z = false;
                            }
                            if (z) {
                                ye8Var7.N(i14);
                                j2 = w41Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        ye8Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = ye8Var7.b - i11;
            ye8Var7.N(i11);
            this.g.e(i17, ye8Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                dt4 dt4Var6 = this.j;
                String str5 = ayc.a;
                this.g.a(j9 / dt4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = ye8Var7.a.length - ye8Var7.c;
            if (ye8Var7.a() < 16 && length < 16) {
                int a4 = ye8Var7.a();
                byte[] bArr6 = ye8Var7.a;
                System.arraycopy(bArr6, ye8Var7.b, bArr6, 0, a4);
                ye8Var7.N(0);
                ye8Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        xg3 xg3Var = (xg3) uf4Var;
        cbf.a(xg3Var, false, false);
        ye8 ye8Var = new ye8(4);
        xg3Var.h(ye8Var.a, 0, 4, false);
        return ye8Var.C() == 1716281667;
    }

    @Override // tf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            zs4 zs4Var = this.m;
            if (zs4Var != null) {
                zs4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.f = vf4Var;
        this.g = vf4Var.n1(0, 1);
        vf4Var.a0();
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
