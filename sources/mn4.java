// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mn4 implements ma4 {
    public oa4 f;
    public jac g;
    public xl7 i;
    public on4 j;
    public int k;
    public int l;
    public ln4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final z58 b = new z58(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final e31 e = new e31();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(na4 na4Var, e31 e31Var) {
        on4 on4Var;
        int i;
        w6a yd0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((md3) na4Var).f = 0;
            md3 md3Var = (md3) na4Var;
            long f = md3Var.f();
            xl7 a = bve.a(md3Var, z3, z2);
            md3Var.l((int) (md3Var.f() - f), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((md3) na4Var).d(bArr, 0, bArr.length, false);
            ((md3) na4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            z58 z58Var = new z58(4);
            ((md3) na4Var).c(z58Var.a, 0, 4, false);
            if (z58Var.C() != 1716281667) {
                throw c68.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            on4 on4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((md3) na4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                kf1 kf1Var = new kf1(i2, bArr2);
                md3 md3Var2 = (md3) na4Var;
                md3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = kf1Var.e();
                int f2 = kf1Var.f(r10);
                int f3 = kf1Var.f(24) + i2;
                if (f2 == 0) {
                    byte[] bArr3 = new byte[38];
                    md3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    on4Var2 = new on4(i2, bArr3);
                } else {
                    if (on4Var2 == null) {
                        mc8.i();
                        return z4 ? 1 : 0;
                    }
                    xl7 xl7Var = on4Var2.l;
                    if (f2 == i3) {
                        z58 z58Var2 = new z58(f3);
                        md3Var2.c(z58Var2.a, z4 ? 1 : 0, f3, z4);
                        on4Var2 = new on4(on4Var2.a, on4Var2.b, on4Var2.c, on4Var2.d, on4Var2.e, on4Var2.g, on4Var2.h, on4Var2.j, bve.b(z58Var2), on4Var2.l);
                    } else {
                        if (f2 == i2) {
                            z58 z58Var3 = new z58(f3);
                            md3Var2.c(z58Var3.a, 0, f3, false);
                            z58Var3.O(i2);
                            xl7 a2 = gxc.a(Arrays.asList((String[]) hcf.b(z58Var3, false, false).b));
                            if (xl7Var != null) {
                                a2 = xl7Var.b(a2);
                            }
                            on4Var = new on4(on4Var2.a, on4Var2.b, on4Var2.c, on4Var2.d, on4Var2.e, on4Var2.g, on4Var2.h, on4Var2.j, on4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f2 != i4) {
                                md3Var2.l(f3, false);
                            } else if (z2) {
                                md3Var2.l(f3, false);
                            } else {
                                z58 z58Var4 = new z58(f3);
                                md3Var2.c(z58Var4.a, 0, f3, false);
                                z58Var4.O(4);
                                xl7 xl7Var2 = new xl7(cu5.u(ql8.d(z58Var4)));
                                if (xl7Var != null) {
                                    xl7Var2 = xl7Var.b(xl7Var2);
                                }
                                on4Var = new on4(on4Var2.a, on4Var2.b, on4Var2.c, on4Var2.d, on4Var2.e, on4Var2.g, on4Var2.h, on4Var2.j, on4Var2.k, xl7Var2);
                            }
                        }
                        on4Var2 = on4Var;
                    }
                    z4 = false;
                }
                String str = wkc.a;
                this.j = on4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            ur4 c = this.j.c(bArr, this.i);
            jac jacVar = this.g;
            String str2 = wkc.a;
            tr4 a3 = c.a();
            a3.r = gm7.n("audio/flac");
            kwb.v(a3, jacVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((md3) na4Var).f = 0;
            z58 z58Var5 = new z58(2);
            md3 md3Var3 = (md3) na4Var;
            md3Var3.d(z58Var5.a, 0, 2, false);
            int H = z58Var5.H();
            if ((H >> 2) != 16382) {
                md3Var3.f = 0;
                throw c68.a("First frame does not start with sync code.", null);
            }
            md3Var3.f = 0;
            this.l = H;
            oa4 oa4Var = this.f;
            String str3 = wkc.a;
            long j5 = md3Var3.d;
            long j6 = md3Var3.c;
            this.j.getClass();
            on4 on4Var3 = this.j;
            i37 i37Var = on4Var3.k;
            if (i37Var != null && ((long[]) i37Var.b).length > 0) {
                yd0Var = new yd0(on4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || on4Var3.j <= 0) {
                i = 0;
                yd0Var = new yd0(on4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = on4Var3.c;
                nw3 nw3Var = new nw3(on4Var3, (byte) 23);
                jq jqVar = new jq(on4Var3, i5);
                long b2 = on4Var3.b();
                long j7 = on4Var3.j;
                int i7 = on4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = on4Var3.a;
                    j = 64 + (((((i8 != on4Var3.b || i8 <= 0) ? 4096L : i8) * on4Var3.g) * on4Var3.h) / 8);
                }
                ln4 ln4Var = new ln4(nw3Var, jqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = ln4Var;
                yd0Var = ln4Var.a;
            }
            oa4Var.x0(yd0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            bqb.b();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        ln4 ln4Var2 = this.m;
        if (ln4Var2 != null && ln4Var2.c != null) {
            return ln4Var2.a((md3) na4Var, e31Var);
        }
        if (this.o == -1) {
            on4 on4Var4 = this.j;
            ((md3) na4Var).f = 0;
            md3 md3Var4 = (md3) na4Var;
            md3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            md3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            md3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            z58 z58Var6 = new z58(r10);
            byte[] bArr5 = z58Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int h = md3Var4.h(i9, r10 - i9, bArr5);
                if (h == -1) {
                    break;
                }
                i9 += h;
            }
            z58Var6.M(i9);
            md3Var4.f = 0;
            try {
                I = z58Var6.I();
                if (objArr == false) {
                    I *= on4Var4.b;
                }
                j3 = on4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw c68.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            z58 z58Var7 = this.b;
            int i10 = z58Var7.c;
            if (i10 < 32768) {
                int read = ((md3) na4Var).read(z58Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    z58Var7.M(i10 + read);
                } else if (z58Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    on4 on4Var5 = this.j;
                    String str4 = wkc.a;
                    this.g.a(j8 / on4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = z58Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                z58Var7.O(Math.min(i13 - i12, z58Var7.a()));
            }
            this.j.getClass();
            int i14 = z58Var7.b;
            while (true) {
                int i15 = z58Var7.c - 16;
                e31 e31Var2 = this.e;
                if (i14 <= i15) {
                    z58Var7.N(i14);
                    if (xue.a(z58Var7, this.j, this.l, e31Var2)) {
                        z58Var7.N(i14);
                        j2 = e31Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = z58Var7.c;
                            if (i14 > i16 - this.k) {
                                z58Var7.N(i16);
                                break;
                            }
                            z58Var7.N(i14);
                            try {
                                z = xue.a(z58Var7, this.j, this.l, e31Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (z58Var7.b > z58Var7.c) {
                                z = false;
                            }
                            if (z) {
                                z58Var7.N(i14);
                                j2 = e31Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        z58Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = z58Var7.b - i11;
            z58Var7.N(i11);
            this.g.e(i17, z58Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                on4 on4Var6 = this.j;
                String str5 = wkc.a;
                this.g.a(j9 / on4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = z58Var7.a.length - z58Var7.c;
            if (z58Var7.a() < 16 && length < 16) {
                int a4 = z58Var7.a();
                byte[] bArr6 = z58Var7.a;
                System.arraycopy(bArr6, z58Var7.b, bArr6, 0, a4);
                z58Var7.N(0);
                z58Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        md3 md3Var = (md3) na4Var;
        bve.a(md3Var, false, false);
        z58 z58Var = new z58(4);
        md3Var.d(z58Var.a, 0, 4, false);
        return z58Var.C() == 1716281667;
    }

    @Override // ma4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            ln4 ln4Var = this.m;
            if (ln4Var != null) {
                ln4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.f = oa4Var;
        this.g = oa4Var.m0(0, 1);
        oa4Var.A();
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
