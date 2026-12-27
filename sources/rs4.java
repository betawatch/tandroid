// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rs4 implements lf4 {
    public nf4 f;
    public m4e g;
    public ys7 i;
    public us4 j;
    public int k;
    public int l;
    public qs4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final td8 b = new td8(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final p41 e = new p41();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(mf4 mf4Var, p41 p41Var) {
        us4 us4Var;
        int i;
        bga if0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((og3) mf4Var).f = 0;
            og3 og3Var = (og3) mf4Var;
            long h = og3Var.h();
            ys7 a = ysg.a(og3Var, z3, z2);
            og3Var.j((int) (og3Var.h() - h), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((og3) mf4Var).e(bArr, 0, bArr.length, false);
            ((og3) mf4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            td8 td8Var = new td8(4);
            ((og3) mf4Var).d(td8Var.a, 0, 4, false);
            if (td8Var.C() != 1716281667) {
                throw wd8.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            us4 us4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((og3) mf4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                wg1 wg1Var = new wg1(i2, bArr2);
                og3 og3Var2 = (og3) mf4Var;
                og3Var2.e(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = wg1Var.e();
                int f = wg1Var.f(r10);
                int f2 = wg1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    og3Var2.d(bArr3, z4 ? 1 : 0, 38, z4);
                    us4Var2 = new us4(i2, bArr3);
                } else {
                    if (us4Var2 == null) {
                        le8.d();
                        return z4 ? 1 : 0;
                    }
                    ys7 ys7Var = us4Var2.l;
                    if (f == i3) {
                        td8 td8Var2 = new td8(f2);
                        og3Var2.d(td8Var2.a, z4 ? 1 : 0, f2, z4);
                        us4Var2 = new us4(us4Var2.a, us4Var2.b, us4Var2.c, us4Var2.d, us4Var2.e, us4Var2.g, us4Var2.h, us4Var2.j, ysg.b(td8Var2), us4Var2.l);
                    } else {
                        if (f == i2) {
                            td8 td8Var3 = new td8(f2);
                            og3Var2.d(td8Var3.a, 0, f2, false);
                            td8Var3.O(i2);
                            ys7 a2 = rte.a(Arrays.asList((String[]) r9h.b(td8Var3, false, false).b));
                            if (ys7Var != null) {
                                a2 = ys7Var.b(a2);
                            }
                            us4Var = new us4(us4Var2.a, us4Var2.b, us4Var2.c, us4Var2.d, us4Var2.e, us4Var2.g, us4Var2.h, us4Var2.j, us4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                og3Var2.j(f2, false);
                            } else if (z2) {
                                og3Var2.j(f2, false);
                            } else {
                                td8 td8Var4 = new td8(f2);
                                og3Var2.d(td8Var4.a, 0, f2, false);
                                td8Var4.O(4);
                                ys7 ys7Var2 = new ys7(r06.u(lt8.d(td8Var4)));
                                if (ys7Var != null) {
                                    ys7Var2 = ys7Var.b(ys7Var2);
                                }
                                us4Var = new us4(us4Var2.a, us4Var2.b, us4Var2.c, us4Var2.d, us4Var2.e, us4Var2.g, us4Var2.h, us4Var2.j, us4Var2.k, ys7Var2);
                            }
                        }
                        us4Var2 = us4Var;
                    }
                    z4 = false;
                }
                String str = ufe.a;
                this.j = us4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            bx4 c = this.j.c(bArr, this.i);
            m4e m4eVar = this.g;
            String str2 = ufe.a;
            ax4 a3 = c.a();
            a3.r = ht7.n("audio/flac");
            uwb.t(a3, m4eVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((og3) mf4Var).f = 0;
            td8 td8Var5 = new td8(2);
            og3 og3Var3 = (og3) mf4Var;
            og3Var3.e(td8Var5.a, 0, 2, false);
            int H = td8Var5.H();
            if ((H >> 2) != 16382) {
                og3Var3.f = 0;
                throw wd8.a("First frame does not start with sync code.", null);
            }
            og3Var3.f = 0;
            this.l = H;
            nf4 nf4Var = this.f;
            String str3 = ufe.a;
            long j5 = og3Var3.d;
            long j6 = og3Var3.c;
            this.j.getClass();
            us4 us4Var3 = this.j;
            ts4 ts4Var = us4Var3.k;
            if (ts4Var != null && ((long[]) ts4Var.b).length > 0) {
                if0Var = new if0(us4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || us4Var3.j <= 0) {
                i = 0;
                if0Var = new if0(us4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = us4Var3.c;
                tx3 tx3Var = new tx3(us4Var3, (byte) 25);
                jr jrVar = new jr(us4Var3, i5);
                long b2 = us4Var3.b();
                long j7 = us4Var3.j;
                int i7 = us4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = us4Var3.a;
                    j = 64 + (((((i8 != us4Var3.b || i8 <= 0) ? 4096L : i8) * us4Var3.g) * us4Var3.h) / 8);
                }
                qs4 qs4Var = new qs4(tx3Var, jrVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = qs4Var;
                if0Var = qs4Var.a;
            }
            nf4Var.E0(if0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            ujd.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        qs4 qs4Var2 = this.m;
        if (qs4Var2 != null && qs4Var2.c != null) {
            return qs4Var2.a((og3) mf4Var, p41Var);
        }
        if (this.o == -1) {
            us4 us4Var4 = this.j;
            ((og3) mf4Var).f = 0;
            og3 og3Var4 = (og3) mf4Var;
            og3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            og3Var4.e(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            og3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            td8 td8Var6 = new td8(r10);
            byte[] bArr5 = td8Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int f3 = og3Var4.f(i9, r10 - i9, bArr5);
                if (f3 == -1) {
                    break;
                }
                i9 += f3;
            }
            td8Var6.M(i9);
            og3Var4.f = 0;
            try {
                I = td8Var6.I();
                if (objArr == false) {
                    I *= us4Var4.b;
                }
                j3 = us4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw wd8.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            td8 td8Var7 = this.b;
            int i10 = td8Var7.c;
            if (i10 < 32768) {
                int read = ((og3) mf4Var).read(td8Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    td8Var7.M(i10 + read);
                } else if (td8Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    us4 us4Var5 = this.j;
                    String str4 = ufe.a;
                    this.g.a(j8 / us4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = td8Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                td8Var7.O(Math.min(i13 - i12, td8Var7.a()));
            }
            this.j.getClass();
            int i14 = td8Var7.b;
            while (true) {
                int i15 = td8Var7.c - 16;
                p41 p41Var2 = this.e;
                if (i14 <= i15) {
                    td8Var7.N(i14);
                    if (usg.a(td8Var7, this.j, this.l, p41Var2)) {
                        td8Var7.N(i14);
                        j2 = p41Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = td8Var7.c;
                            if (i14 > i16 - this.k) {
                                td8Var7.N(i16);
                                break;
                            }
                            td8Var7.N(i14);
                            try {
                                z = usg.a(td8Var7, this.j, this.l, p41Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (td8Var7.b > td8Var7.c) {
                                z = false;
                            }
                            if (z) {
                                td8Var7.N(i14);
                                j2 = p41Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        td8Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = td8Var7.b - i11;
            td8Var7.N(i11);
            this.g.e(i17, td8Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                us4 us4Var6 = this.j;
                String str5 = ufe.a;
                this.g.a(j9 / us4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = td8Var7.a.length - td8Var7.c;
            if (td8Var7.a() < 16 && length < 16) {
                int a4 = td8Var7.a();
                byte[] bArr6 = td8Var7.a;
                System.arraycopy(bArr6, td8Var7.b, bArr6, 0, a4);
                td8Var7.N(0);
                td8Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        og3 og3Var = (og3) mf4Var;
        ysg.a(og3Var, false, false);
        td8 td8Var = new td8(4);
        og3Var.e(td8Var.a, 0, 4, false);
        return td8Var.C() == 1716281667;
    }

    @Override // lf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            qs4 qs4Var = this.m;
            if (qs4Var != null) {
                qs4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.f = nf4Var;
        this.g = nf4Var.D0(0, 1);
        nf4Var.S();
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
