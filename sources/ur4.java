// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ur4 implements pe4 {
    public re4 f;
    public rkc g;
    public es7 i;
    public wr4 j;
    public int k;
    public int l;
    public tr4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final jd8 b = new jd8(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final w31 e = new w31();
    public byte h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
        wr4 wr4Var;
        int i;
        sfa ke0Var;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ((tf3) qe4Var).f = 0;
            tf3 tf3Var = (tf3) qe4Var;
            long m = tf3Var.m();
            es7 a = p8f.a(tf3Var, z3, z2);
            tf3Var.h((int) (tf3Var.m() - m), false);
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ((tf3) qe4Var).l(bArr, 0, bArr.length, false);
            ((tf3) qe4Var).f = 0;
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            jd8 jd8Var = new jd8(4);
            ((tf3) qe4Var).f(jd8Var.a, 0, 4, false);
            if (jd8Var.C() != 1716281667) {
                throw md8.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            boolean z4 = false;
            wr4 wr4Var2 = this.j;
            boolean z5 = false;
            while (!z5) {
                ((tf3) qe4Var).f = z4 ? 1 : 0;
                byte[] bArr2 = new byte[i2];
                eg1 eg1Var = new eg1(i2, bArr2);
                tf3 tf3Var2 = (tf3) qe4Var;
                tf3Var2.l(bArr2, z4 ? 1 : 0, i2, z4);
                boolean e = eg1Var.e();
                int f = eg1Var.f(r10);
                int f2 = eg1Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    tf3Var2.f(bArr3, z4 ? 1 : 0, 38, z4);
                    wr4Var2 = new wr4(i2, bArr3);
                } else {
                    if (wr4Var2 == null) {
                        ce8.d();
                        return z4 ? 1 : 0;
                    }
                    es7 es7Var = wr4Var2.l;
                    if (f == i3) {
                        jd8 jd8Var2 = new jd8(f2);
                        tf3Var2.f(jd8Var2.a, z4 ? 1 : 0, f2, z4);
                        wr4Var2 = new wr4(wr4Var2.a, wr4Var2.b, wr4Var2.c, wr4Var2.d, wr4Var2.e, wr4Var2.g, wr4Var2.h, wr4Var2.j, p8f.b(jd8Var2), wr4Var2.l);
                    } else {
                        if (f == i2) {
                            jd8 jd8Var3 = new jd8(f2);
                            tf3Var2.f(jd8Var3.a, 0, f2, false);
                            jd8Var3.O(i2);
                            es7 a2 = m9d.a(Arrays.asList((String[]) cpf.b(jd8Var3, false, false).b));
                            if (es7Var != null) {
                                a2 = es7Var.b(a2);
                            }
                            wr4Var = new wr4(wr4Var2.a, wr4Var2.b, wr4Var2.c, wr4Var2.d, wr4Var2.e, wr4Var2.g, wr4Var2.h, wr4Var2.j, wr4Var2.k, a2);
                        } else {
                            z4 = false;
                            z4 = false;
                            if (f != i4) {
                                tf3Var2.h(f2, false);
                            } else if (z2) {
                                tf3Var2.h(f2, false);
                            } else {
                                jd8 jd8Var4 = new jd8(f2);
                                tf3Var2.f(jd8Var4.a, 0, f2, false);
                                jd8Var4.O(4);
                                es7 es7Var2 = new es7(uz5.u(ct8.d(jd8Var4)));
                                if (es7Var != null) {
                                    es7Var2 = es7Var.b(es7Var2);
                                }
                                wr4Var = new wr4(wr4Var2.a, wr4Var2.b, wr4Var2.c, wr4Var2.d, wr4Var2.e, wr4Var2.g, wr4Var2.h, wr4Var2.j, wr4Var2.k, es7Var2);
                            }
                        }
                        wr4Var2 = wr4Var;
                    }
                    z4 = false;
                }
                String str = ovc.a;
                this.j = wr4Var2;
                z5 = e;
                i2 = 4;
                i3 = 3;
                r10 = 7;
                i4 = 6;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            ew4 c = this.j.c(bArr, this.i);
            rkc rkcVar = this.g;
            String str2 = ovc.a;
            dw4 a3 = c.a();
            a3.r = ns7.n("audio/flac");
            cyb.t(a3, rkcVar);
            this.g.d(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ((tf3) qe4Var).f = 0;
            jd8 jd8Var5 = new jd8(2);
            tf3 tf3Var3 = (tf3) qe4Var;
            tf3Var3.l(jd8Var5.a, 0, 2, false);
            int H = jd8Var5.H();
            if ((H >> 2) != 16382) {
                tf3Var3.f = 0;
                throw md8.a("First frame does not start with sync code.", null);
            }
            tf3Var3.f = 0;
            this.l = H;
            re4 re4Var = this.f;
            String str3 = ovc.a;
            long j5 = tf3Var3.d;
            long j6 = tf3Var3.c;
            this.j.getClass();
            wr4 wr4Var3 = this.j;
            o97 o97Var = wr4Var3.k;
            if (o97Var != null && ((long[]) o97Var.a).length > 0) {
                ke0Var = new ke0(wr4Var3, j5, (byte) 1);
                i = 0;
            } else if (j6 == -1 || wr4Var3.j <= 0) {
                i = 0;
                ke0Var = new ke0(wr4Var3.b());
            } else {
                int i5 = this.l;
                int i6 = wr4Var3.c;
                b04 b04Var = new b04(wr4Var3, (byte) 22);
                lq lqVar = new lq(wr4Var3, i5);
                long b2 = wr4Var3.b();
                long j7 = wr4Var3.j;
                int i7 = wr4Var3.d;
                i = 0;
                if (i7 > 0) {
                    j = ((i7 + i6) / 2) + 1;
                } else {
                    int i8 = wr4Var3.a;
                    j = 64 + (((((i8 != wr4Var3.b || i8 <= 0) ? 4096L : i8) * wr4Var3.g) * wr4Var3.h) / 8);
                }
                tr4 tr4Var = new tr4(b04Var, lqVar, b2, j7, j5, j6, j, Math.max(6, i6));
                this.m = tr4Var;
                ke0Var = tr4Var.a;
            }
            re4Var.S1(ke0Var);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            wzb.a();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        tr4 tr4Var2 = this.m;
        if (tr4Var2 != null && tr4Var2.c != null) {
            return tr4Var2.a((tf3) qe4Var, w31Var);
        }
        if (this.o == -1) {
            wr4 wr4Var4 = this.j;
            ((tf3) qe4Var).f = 0;
            tf3 tf3Var4 = (tf3) qe4Var;
            tf3Var4.a(1, false);
            byte[] bArr4 = new byte[1];
            tf3Var4.l(bArr4, 0, 1, false);
            Object[] objArr = (bArr4[0] & 1) == 1;
            tf3Var4.a(2, false);
            r10 = objArr == true ? 7 : 6;
            jd8 jd8Var6 = new jd8(r10);
            byte[] bArr5 = jd8Var6.a;
            int i9 = 0;
            while (i9 < r10) {
                int c2 = tf3Var4.c(i9, r10 - i9, bArr5);
                if (c2 == -1) {
                    break;
                }
                i9 += c2;
            }
            jd8Var6.M(i9);
            tf3Var4.f = 0;
            try {
                I = jd8Var6.I();
                if (objArr == false) {
                    I *= wr4Var4.b;
                }
                j3 = wr4Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r3) {
                    throw md8.a(null, null);
                }
                this.o = j4;
            }
            r3 = false;
            if (r3) {
            }
        } else {
            jd8 jd8Var7 = this.b;
            int i10 = jd8Var7.c;
            if (i10 < 32768) {
                int read = ((tf3) qe4Var).read(jd8Var7.a, i10, 32768 - i10);
                r3 = read == -1;
                if (!r3) {
                    jd8Var7.M(i10 + read);
                } else if (jd8Var7.a() == 0) {
                    long j8 = this.o * 1000000;
                    wr4 wr4Var5 = this.j;
                    String str4 = ovc.a;
                    this.g.a(j8 / wr4Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r3 = false;
            }
            int i11 = jd8Var7.b;
            int i12 = this.n;
            int i13 = this.k;
            if (i12 < i13) {
                jd8Var7.O(Math.min(i13 - i12, jd8Var7.a()));
            }
            this.j.getClass();
            int i14 = jd8Var7.b;
            while (true) {
                int i15 = jd8Var7.c - 16;
                w31 w31Var2 = this.e;
                if (i14 <= i15) {
                    jd8Var7.N(i14);
                    if (k8f.a(jd8Var7, this.j, this.l, w31Var2)) {
                        jd8Var7.N(i14);
                        j2 = w31Var2.a;
                        break;
                    }
                    i14++;
                } else {
                    if (r3) {
                        while (true) {
                            int i16 = jd8Var7.c;
                            if (i14 > i16 - this.k) {
                                jd8Var7.N(i16);
                                break;
                            }
                            jd8Var7.N(i14);
                            try {
                                z = k8f.a(jd8Var7, this.j, this.l, w31Var2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (jd8Var7.b > jd8Var7.c) {
                                z = false;
                            }
                            if (z) {
                                jd8Var7.N(i14);
                                j2 = w31Var2.a;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        jd8Var7.N(i14);
                    }
                    j2 = -1;
                }
            }
            int i17 = jd8Var7.b - i11;
            jd8Var7.N(i11);
            this.g.e(i17, jd8Var7);
            int i18 = this.n + i17;
            this.n = i18;
            if (j2 != -1) {
                long j9 = this.o * 1000000;
                wr4 wr4Var6 = this.j;
                String str5 = ovc.a;
                this.g.a(j9 / wr4Var6.e, 1, i18, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length = jd8Var7.a.length - jd8Var7.c;
            if (jd8Var7.a() < 16 && length < 16) {
                int a4 = jd8Var7.a();
                byte[] bArr6 = jd8Var7.a;
                System.arraycopy(bArr6, jd8Var7.b, bArr6, 0, a4);
                jd8Var7.N(0);
                jd8Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        tf3 tf3Var = (tf3) qe4Var;
        p8f.a(tf3Var, false, false);
        jd8 jd8Var = new jd8(4);
        tf3Var.l(jd8Var.a, 0, 4, false);
        return jd8Var.C() == 1716281667;
    }

    @Override // pe4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            tr4 tr4Var = this.m;
            if (tr4Var != null) {
                tr4Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.f = re4Var;
        this.g = re4Var.I1(0, 1);
        re4Var.E0();
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
