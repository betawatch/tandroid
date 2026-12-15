// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ik5 implements by3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public dcc b;
    public final m8a c;
    public final String d;
    public final s68 e;
    public final kq7 f;
    public final boolean[] g = new boolean[4];
    public final hk5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public ik5(m8a m8aVar, String str) {
        this.c = m8aVar;
        this.d = str;
        hk5 hk5Var = new hk5();
        hk5Var.a = new byte[128];
        this.h = hk5Var;
        if (m8aVar != null) {
            this.f = new kq7(rv7.H2);
            this.e = new s68();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01de  */
    @Override // by3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(s68 s68Var) {
        hk5 hk5Var;
        kq7 kq7Var;
        int i;
        boolean z;
        long j;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        int i2;
        float f;
        int i3;
        float f2;
        int i4;
        long j4;
        this.b.getClass();
        int i5 = s68Var.b;
        int i6 = s68Var.c;
        byte[] bArr = s68Var.a;
        this.i += s68Var.a();
        this.b.e(s68Var.a(), s68Var);
        while (true) {
            int b = tqd.b(bArr, i5, i6, this.g);
            hk5Var = this.h;
            kq7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = s68Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    hk5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (hk5Var.d) {
                    int i11 = hk5Var.b - i10;
                    hk5Var.b = i11;
                    if (hk5Var.c == 0 && i8 == 181) {
                        hk5Var.c = i11;
                        i = i6;
                    } else {
                        hk5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(hk5Var.a, hk5Var.b);
                        int i12 = copyOf[4] & 255;
                        byte b2 = copyOf[5];
                        i = i6;
                        int i13 = (i12 << 4) | ((b2 & 255) >> 4);
                        int i14 = ((b2 & 15) << 8) | (copyOf[6] & 255);
                        int i15 = (copyOf[7] & 240) >> 4;
                        if (i15 == 2) {
                            f = i14 << 2;
                            i3 = i13 * 3;
                        } else if (i15 == 3) {
                            f = i14 << 4;
                            i3 = i13 * 9;
                        } else if (i15 != 4) {
                            f2 = 1.0f;
                            gs4 gs4Var = new gs4();
                            gs4Var.a = str;
                            gs4Var.r = tm7.n(this.d);
                            gs4Var.s = tm7.n("video/mpeg2");
                            gs4Var.z = i13;
                            gs4Var.A = i14;
                            gs4Var.H = f2;
                            gs4Var.v = Collections.singletonList(copyOf);
                            hs4 hs4Var = new hs4(gs4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[hk5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(hs4Var, Long.valueOf(j4));
                            this.b.g((hs4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * rv7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        gs4 gs4Var2 = new gs4();
                        gs4Var2.a = str;
                        gs4Var2.r = tm7.n(this.d);
                        gs4Var2.s = tm7.n("video/mpeg2");
                        gs4Var2.z = i13;
                        gs4Var2.A = i14;
                        gs4Var2.H = f2;
                        gs4Var2.v = Collections.singletonList(copyOf);
                        hs4 hs4Var2 = new hs4(gs4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(hs4Var2, Long.valueOf(j4));
                        this.b.g((hs4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        hk5Var.d = true;
                    }
                }
                hk5Var.a(0, 3, hk5.e);
            }
            if (kq7Var != null) {
                if (i9 > 0) {
                    kq7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (kq7Var.b(i2)) {
                    int m = tqd.m(kq7Var.e, kq7Var.d);
                    String str2 = nmc.a;
                    byte[] bArr2 = kq7Var.d;
                    s68 s68Var2 = this.e;
                    s68Var2.L(m, bArr2);
                    this.c.a(this.o, s68Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (s68Var.a[b + 2] == 1) {
                        kq7Var.d(i8);
                    }
                    if (i8 != 0 || i8 == 179) {
                        int i17 = i - b;
                        if (this.q && this.k) {
                            j3 = this.o;
                            if (j3 != -9223372036854775807L) {
                                j = -9223372036854775807L;
                                this.b.a(j3, this.p ? 1 : 0, ((int) (this.i - this.n)) - i17, i17, null);
                                if (this.j || this.q) {
                                    this.n = this.i - i17;
                                    j2 = this.m;
                                    if (j2 == j) {
                                        long j5 = this.o;
                                        j2 = j5 != j ? j5 + this.l : j;
                                    }
                                    this.o = j2;
                                    z2 = false;
                                    this.p = false;
                                    this.m = j;
                                    z3 = true;
                                    this.j = true;
                                } else {
                                    z3 = true;
                                    z2 = false;
                                }
                                this.q = i8 == 0 ? z3 : z2;
                            }
                        }
                        j = -9223372036854775807L;
                        if (this.j) {
                        }
                        this.n = this.i - i17;
                        j2 = this.m;
                        if (j2 == j) {
                        }
                        this.o = j2;
                        z2 = false;
                        this.p = false;
                        this.m = j;
                        z3 = true;
                        this.j = true;
                        this.q = i8 == 0 ? z3 : z2;
                    } else if (i8 == 184) {
                        this.p = z;
                    }
                    i5 = i7;
                    i6 = i;
                }
            }
            z = true;
            if (i8 != 0) {
            }
            int i172 = i - b;
            if (this.q) {
                j3 = this.o;
                if (j3 != -9223372036854775807L) {
                }
            }
            j = -9223372036854775807L;
            if (this.j) {
            }
            this.n = this.i - i172;
            j2 = this.m;
            if (j2 == j) {
            }
            this.o = j2;
            z2 = false;
            this.p = false;
            this.m = j;
            z3 = true;
            this.j = true;
            this.q = i8 == 0 ? z3 : z2;
            i5 = i7;
            i6 = i;
        }
        if (!this.k) {
            hk5Var.a(i5, i6, bArr);
        }
        if (kq7Var != null) {
            kq7Var.a(i5, i6, bArr);
        }
    }

    @Override // by3
    public final void d() {
        tqd.a(this.g);
        hk5 hk5Var = this.h;
        hk5Var.d = false;
        hk5Var.b = 0;
        hk5Var.c = 0;
        kq7 kq7Var = this.f;
        if (kq7Var != null) {
            kq7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // by3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // by3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // by3
    public final void h(db4 db4Var, tgc tgcVar) {
        tgcVar.a();
        tgcVar.b();
        this.a = tgcVar.e;
        tgcVar.b();
        this.b = db4Var.m0(tgcVar.d, 2);
        m8a m8aVar = this.c;
        if (m8aVar != null) {
            m8aVar.b(db4Var, tgcVar);
        }
    }

    @Override // by3
    public final void e() {
    }
}
