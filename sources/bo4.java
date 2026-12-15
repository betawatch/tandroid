// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bo4 implements bb4 {
    public db4 f;
    public dcc g;
    public km7 i;
    public do4 j;
    public int k;
    public int l;
    public ao4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final s68 b = new s68(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final e31 e = new e31();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // bb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(cb4 cb4Var, e31 e31Var) {
        do4 do4Var;
        int i;
        x7a zd0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((yd3) cb4Var).f = 0;
            yd3 yd3Var = (yd3) cb4Var;
            long g = yd3Var.g();
            km7 a = axe.a(yd3Var, z3, z2);
            yd3Var.l((int) (yd3Var.g() - g), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((yd3) cb4Var).f(bArr, 0, bArr.length, false);
            ((yd3) cb4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            s68 s68Var = new s68(4);
            ((yd3) cb4Var).d(s68Var.a, 0, 4, false);
            if (s68Var.C() != 1716281667) {
                throw v68.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            do4 do4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((yd3) cb4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                nf1 nf1Var = new nf1(i2, bArr2);
                yd3 yd3Var2 = (yd3) cb4Var;
                yd3Var2.f(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = nf1Var.e();
                int f = nf1Var.f(r10);
                int f2 = nf1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    yd3Var2.d(bArr3, z4 ? 1 : 0, 38, z4);
                    do4Var2 = new do4(i2, bArr3);
                } else {
                    if (do4Var2 == null) {
                        id8.h();
                        return z4 ? 1 : 0;
                    }
                    km7 km7Var = do4Var2.l;
                    if (f == i3) {
                        s68 s68Var2 = new s68(f2);
                        yd3Var2.d(s68Var2.a, z4 ? 1 : 0, f2, z4);
                        do4Var2 = new do4(do4Var2.a, do4Var2.b, do4Var2.c, do4Var2.d, do4Var2.e, do4Var2.g, do4Var2.h, do4Var2.j, axe.b(s68Var2), do4Var2.l);
                    } else {
                        if (f == i2) {
                            s68 s68Var3 = new s68(f2);
                            yd3Var2.d(s68Var3.a, 0, f2, false);
                            s68Var3.O(i2);
                            km7 a2 = zyc.a(Arrays.asList((String[]) def.b(s68Var3, false, false).b));
                            if (km7Var != null) {
                                a2 = km7Var.b(a2);
                            }
                            do4Var = new do4(do4Var2.a, do4Var2.b, do4Var2.c, do4Var2.d, do4Var2.e, do4Var2.g, do4Var2.h, do4Var2.j, do4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                yd3Var2.l(f2, false);
                            } else if (z2) {
                                yd3Var2.l(f2, false);
                            } else {
                                s68 s68Var4 = new s68(f2);
                                yd3Var2.d(s68Var4.a, 0, f2, false);
                                s68Var4.O(4);
                                km7 km7Var2 = new km7(yu5.u(km8.d(s68Var4)));
                                if (km7Var != null) {
                                    km7Var2 = km7Var.b(km7Var2);
                                }
                                do4Var = new do4(do4Var2.a, do4Var2.b, do4Var2.c, do4Var2.d, do4Var2.e, do4Var2.g, do4Var2.h, do4Var2.j, do4Var2.k, km7Var2);
                            }
                        }
                        do4Var2 = do4Var;
                    }
                    z4 = false;
                }
                String str = nmc.a;
                this.j = do4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            hs4 c = this.j.c(bArr, this.i);
            dcc dccVar = this.g;
            String str2 = nmc.a;
            gs4 a3 = c.a();
            a3.r = tm7.n("audio/flac");
            j4c.v(a3, dccVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((yd3) cb4Var).f = 0;
            s68 s68Var5 = new s68(2);
            yd3 yd3Var3 = (yd3) cb4Var;
            yd3Var3.f(s68Var5.a, 0, 2, false);
            int H = s68Var5.H();
            if ((H >> 2) != 16382) {
                yd3Var3.f = 0;
                throw v68.a("First frame does not start with sync code.", null);
            }
            yd3Var3.f = 0;
            this.l = H;
            db4 db4Var = this.f;
            String str3 = nmc.a;
            long j5 = yd3Var3.d;
            long j6 = yd3Var3.c;
            this.j.getClass();
            do4 do4Var3 = this.j;
            u37 u37Var = do4Var3.k;
            if (u37Var != null && ((long[]) u37Var.b).length > 0) {
                zd0Var = new zd0(do4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || do4Var3.j <= 0) {
                i = 0;
                zd0Var = new zd0(do4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = do4Var3.c;
                gx3 gx3Var = new gx3(do4Var3, (byte) 22);
                kq kqVar = new kq(do4Var3, i5);
                long b2 = do4Var3.b();
                long j7 = do4Var3.j;
                int i7 = do4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = do4Var3.a;
                    j = 64 + (((((i8 != do4Var3.b || i8 <= 0) ? 4096L : i8) * do4Var3.g) * do4Var3.h) / 8);
                }
                ao4 ao4Var = new ao4(gx3Var, kqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = ao4Var;
                zd0Var = ao4Var.a;
            }
            db4Var.w0(zd0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            prb.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        ao4 ao4Var2 = this.m;
        if (ao4Var2 != null && ao4Var2.c != null) {
            return ao4Var2.a((yd3) cb4Var, e31Var);
        }
        if (this.o == -1) {
            do4 do4Var4 = this.j;
            ((yd3) cb4Var).f = 0;
            yd3 yd3Var4 = (yd3) cb4Var;
            yd3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            yd3Var4.f(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            yd3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            s68 s68Var6 = new s68(r10);
            byte[] bArr5 = s68Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int e2 = yd3Var4.e(i9, r10 - i9, bArr5);
                if (e2 == -1) {
                    break;
                }
                i9 += e2;
            }
            s68Var6.M(i9);
            yd3Var4.f = 0;
            try {
                I = s68Var6.I();
                if (objArr == false) {
                    I *= do4Var4.b;
                }
                j3 = do4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw v68.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            s68 s68Var7 = this.b;
            int i10 = s68Var7.c;
            if (i10 < 32768) {
                int read = ((yd3) cb4Var).read(s68Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    s68Var7.M(i10 + read);
                } else if (s68Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    do4 do4Var5 = this.j;
                    String str4 = nmc.a;
                    this.g.a(j8 / do4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = s68Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                s68Var7.O(Math.min(i13 - i12, s68Var7.a()));
            }
            this.j.getClass();
            int i14 = s68Var7.b;
            while (true) {
                int i15 = s68Var7.c - 16;
                e31 e31Var2 = this.e;
                if (i14 <= i15) {
                    s68Var7.N(i14);
                    if (wwe.a(s68Var7, this.j, this.l, e31Var2)) {
                        s68Var7.N(i14);
                        j2 = e31Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = s68Var7.c;
                            if (i14 > i16 - this.k) {
                                s68Var7.N(i16);
                                break;
                            }
                            s68Var7.N(i14);
                            try {
                                z = wwe.a(s68Var7, this.j, this.l, e31Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (s68Var7.b > s68Var7.c) {
                                z = false;
                            }
                            if (z) {
                                s68Var7.N(i14);
                                j2 = e31Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        s68Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = s68Var7.b - i11;
            s68Var7.N(i11);
            this.g.e(i17, s68Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                do4 do4Var6 = this.j;
                String str5 = nmc.a;
                this.g.a(j9 / do4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = s68Var7.a.length - s68Var7.c;
            if (s68Var7.a() < 16 && length < 16) {
                int a4 = s68Var7.a();
                byte[] bArr6 = s68Var7.a;
                System.arraycopy(bArr6, s68Var7.b, bArr6, 0, a4);
                s68Var7.N(0);
                s68Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        yd3 yd3Var = (yd3) cb4Var;
        axe.a(yd3Var, false, false);
        s68 s68Var = new s68(4);
        yd3Var.f(s68Var.a, 0, 4, false);
        return s68Var.C() == 1716281667;
    }

    @Override // bb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            ao4 ao4Var = this.m;
            if (ao4Var != null) {
                ao4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        this.f = db4Var;
        this.g = db4Var.m0(0, 1);
        db4Var.C();
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }

    @Override // bb4
    public final void release() {
    }
}
