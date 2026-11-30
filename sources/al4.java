// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class al4 implements n84 {
    public p84 f;
    public o4c g;
    public ch7 i;
    public cl4 j;
    public int k;
    public int l;
    public zk4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final b08 b = new b08(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final w11 e = new w11();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o84 o84Var, w11 w11Var) {
        cl4 cl4Var;
        int i;
        k1a qc0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((lb3) o84Var).f = 0;
            lb3 lb3Var = (lb3) o84Var;
            long e = lb3Var.e();
            ch7 a = ioe.a(lb3Var, z3, z2);
            lb3Var.m((int) (lb3Var.e() - e), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((lb3) o84Var).d(bArr, 0, bArr.length, false);
            ((lb3) o84Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            b08 b08Var = new b08(4);
            ((lb3) o84Var).c(b08Var.a, 0, 4, false);
            if (b08Var.C() != 1716281667) {
                throw e08.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            cl4 cl4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((lb3) o84Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                be1 be1Var = new be1(i2, bArr2);
                lb3 lb3Var2 = (lb3) o84Var;
                lb3Var2.d(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e2 = be1Var.e();
                int f = be1Var.f(r10);
                int f2 = be1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    lb3Var2.c(bArr3, z4 ? 1 : 0, 38, z4);
                    cl4Var2 = new cl4(i2, bArr3);
                } else {
                    if (cl4Var2 == null) {
                        q09.c();
                        return z4 ? 1 : 0;
                    }
                    ch7 ch7Var = cl4Var2.l;
                    if (f == i3) {
                        b08 b08Var2 = new b08(f2);
                        lb3Var2.c(b08Var2.a, z4 ? 1 : 0, f2, z4);
                        cl4Var2 = new cl4(cl4Var2.a, cl4Var2.b, cl4Var2.c, cl4Var2.d, cl4Var2.e, cl4Var2.g, cl4Var2.h, cl4Var2.j, ioe.b(b08Var2), cl4Var2.l);
                    } else {
                        if (f == i2) {
                            b08 b08Var3 = new b08(f2);
                            lb3Var2.c(b08Var3.a, 0, f2, false);
                            b08Var3.O(i2);
                            ch7 a2 = grc.a(Arrays.asList((String[]) r5f.b(b08Var3, false, false).b));
                            if (ch7Var != null) {
                                a2 = ch7Var.b(a2);
                            }
                            cl4Var = new cl4(cl4Var2.a, cl4Var2.b, cl4Var2.c, cl4Var2.d, cl4Var2.e, cl4Var2.g, cl4Var2.h, cl4Var2.j, cl4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                lb3Var2.m(f2, false);
                            } else if (z2) {
                                lb3Var2.m(f2, false);
                            } else {
                                b08 b08Var4 = new b08(f2);
                                lb3Var2.c(b08Var4.a, 0, f2, false);
                                b08Var4.O(4);
                                ch7 ch7Var2 = new ch7(op5.u(rf8.d(b08Var4)));
                                if (ch7Var != null) {
                                    ch7Var2 = ch7Var.b(ch7Var2);
                                }
                                cl4Var = new cl4(cl4Var2.a, cl4Var2.b, cl4Var2.c, cl4Var2.d, cl4Var2.e, cl4Var2.g, cl4Var2.h, cl4Var2.j, cl4Var2.k, ch7Var2);
                            }
                        }
                        cl4Var2 = cl4Var;
                    }
                    z4 = false;
                }
                String str = xec.a;
                this.j = cl4Var2;
                z5 = e2;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            ip4 c = this.j.c(bArr, this.i);
            o4c o4cVar = this.g;
            String str2 = xec.a;
            hp4 a3 = c.a();
            a3.r = lh7.n("audio/flac");
            mqb.v(a3, o4cVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((lb3) o84Var).f = 0;
            b08 b08Var5 = new b08(2);
            lb3 lb3Var3 = (lb3) o84Var;
            lb3Var3.d(b08Var5.a, 0, 2, false);
            int H = b08Var5.H();
            if ((H >> 2) != 16382) {
                lb3Var3.f = 0;
                throw e08.a("First frame does not start with sync code.", null);
            }
            lb3Var3.f = 0;
            this.l = H;
            p84 p84Var = this.f;
            String str3 = xec.a;
            long j5 = lb3Var3.d;
            long j6 = lb3Var3.c;
            this.j.getClass();
            cl4 cl4Var3 = this.j;
            th2 th2Var = cl4Var3.k;
            if (th2Var != null && ((long[]) th2Var.b).length > 0) {
                qc0Var = new qc0(cl4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || cl4Var3.j <= 0) {
                i = 0;
                qc0Var = new qc0(cl4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = cl4Var3.c;
                ou3 ou3Var = new ou3(cl4Var3, (byte) 22);
                kp kpVar = new kp(cl4Var3, i5);
                long b2 = cl4Var3.b();
                long j7 = cl4Var3.j;
                int i7 = cl4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = cl4Var3.a;
                    j = 64 + (((((i8 != cl4Var3.b || i8 <= 0) ? 4096L : i8) * cl4Var3.g) * cl4Var3.h) / 8);
                }
                zk4 zk4Var = new zk4(ou3Var, kpVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = zk4Var;
                qc0Var = zk4Var.a;
            }
            p84Var.m0(qc0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            wtb.g();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        zk4 zk4Var2 = this.m;
        if (zk4Var2 != null && zk4Var2.c != null) {
            return zk4Var2.a((lb3) o84Var, w11Var);
        }
        if (this.o == -1) {
            cl4 cl4Var4 = this.j;
            ((lb3) o84Var).f = 0;
            lb3 lb3Var4 = (lb3) o84Var;
            lb3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            lb3Var4.d(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            lb3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            b08 b08Var6 = new b08(r10);
            byte[] bArr5 = b08Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int i10 = lb3Var4.i(i9, r10 - i9, bArr5);
                if (i10 == -1) {
                    break;
                }
                i9 += i10;
            }
            b08Var6.M(i9);
            lb3Var4.f = 0;
            try {
                I = b08Var6.I();
                if (objArr == false) {
                    I *= cl4Var4.b;
                }
                j3 = cl4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw e08.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            b08 b08Var7 = this.b;
            int i11 = b08Var7.c;
            if (i11 < 32768) {
                int read = ((lb3) o84Var).read(b08Var7.a, i11, 32768 - i11);
                r3 = read == -1;
                if (!r3) {
                    b08Var7.M(i11 + read);
                } else if (b08Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    cl4 cl4Var5 = this.j;
                    String str4 = xec.a;
                    this.g.a(j8 / cl4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i12 = b08Var7.b;
            int i13 = this.n;
            int i14 = this.k;
            if (i13 < i14) {
                b08Var7.O(Math.min(i14 - i13, b08Var7.a()));
            }
            this.j.getClass();
            int i15 = b08Var7.b;
            while (true) {
                int i16 = b08Var7.c - 16;
                w11 w11Var2 = this.e;
                if (i15 <= i16) {
                    b08Var7.N(i15);
                    if (eoe.a(b08Var7, this.j, this.l, w11Var2)) {
                        b08Var7.N(i15);
                        j2 = w11Var2.a;
                        break;
                    }
                    i15++;
                } else {
                    if (r3) {
                        while (true) {
                            int i17 = b08Var7.c;
                            if (i15 > i17 - this.k) {
                                b08Var7.N(i17);
                                break;
                            }
                            b08Var7.N(i15);
                            try {
                                z = eoe.a(b08Var7, this.j, this.l, w11Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (b08Var7.b > b08Var7.c) {
                                z = false;
                            }
                            if (z) {
                                b08Var7.N(i15);
                                j2 = w11Var2.a;
                                break;
                            }
                            i15++;
                        }
                    } else {
                        b08Var7.N(i15);
                    }
                    j2 = -1;
                }
            }
            int i18 = b08Var7.b - i12;
            b08Var7.N(i12);
            this.g.e(i18, b08Var7);
            int i19 = this.n + i18;
            this.n = i19;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                cl4 cl4Var6 = this.j;
                String str5 = xec.a;
                this.g.a(j9 / cl4Var6.e, 1, i19, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = b08Var7.a.length - b08Var7.c;
            if (b08Var7.a() < 16 && length < 16) {
                int a4 = b08Var7.a();
                byte[] bArr6 = b08Var7.a;
                System.arraycopy(bArr6, b08Var7.b, bArr6, 0, a4);
                b08Var7.N(0);
                b08Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        lb3 lb3Var = (lb3) o84Var;
        ioe.a(lb3Var, false, false);
        b08 b08Var = new b08(4);
        lb3Var.d(b08Var.a, 0, 4, false);
        return b08Var.C() == 1716281667;
    }

    @Override // n84
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            zk4 zk4Var = this.m;
            if (zk4Var != null) {
                zk4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.f = p84Var;
        this.g = p84Var.e0(0, 1);
        p84Var.D();
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
