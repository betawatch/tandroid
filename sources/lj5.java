// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lj5 implements lx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public dac b;
    public final f7a c;
    public final String d;
    public final o58 e;
    public final lp7 f;
    public final boolean[] g = new boolean[4];
    public final kj5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public lj5(f7a f7aVar, String str) {
        this.c = f7aVar;
        this.d = str;
        kj5 kj5Var = new kj5();
        kj5Var.a = new byte[128];
        this.h = kj5Var;
        if (f7aVar != null) {
            this.f = new lp7(ru7.H2);
            this.e = new o58();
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
    @Override // lx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(o58 o58Var) {
        kj5 kj5Var;
        lp7 lp7Var;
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
        int i5 = o58Var.b;
        int i6 = o58Var.c;
        byte[] bArr = o58Var.a;
        this.i += o58Var.a();
        this.b.e(o58Var.a(), o58Var);
        while (true) {
            int b = rod.b(bArr, i5, i6, this.g);
            kj5Var = this.h;
            lp7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = o58Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    kj5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (kj5Var.d) {
                    int i11 = kj5Var.b - i10;
                    kj5Var.b = i11;
                    if (kj5Var.c == 0 && i8 == 181) {
                        kj5Var.c = i11;
                        i = i6;
                    } else {
                        kj5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(kj5Var.a, kj5Var.b);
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
                            rr4 rr4Var = new rr4();
                            rr4Var.a = str;
                            rr4Var.r = tl7.n(this.d);
                            rr4Var.s = tl7.n("video/mpeg2");
                            rr4Var.z = i13;
                            rr4Var.A = i14;
                            rr4Var.H = f2;
                            rr4Var.v = Collections.singletonList(copyOf);
                            sr4 sr4Var = new sr4(rr4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[kj5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(sr4Var, Long.valueOf(j4));
                            this.b.g((sr4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * ru7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        rr4 rr4Var2 = new rr4();
                        rr4Var2.a = str;
                        rr4Var2.r = tl7.n(this.d);
                        rr4Var2.s = tl7.n("video/mpeg2");
                        rr4Var2.z = i13;
                        rr4Var2.A = i14;
                        rr4Var2.H = f2;
                        rr4Var2.v = Collections.singletonList(copyOf);
                        sr4 sr4Var2 = new sr4(rr4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(sr4Var2, Long.valueOf(j4));
                        this.b.g((sr4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        kj5Var.d = true;
                    }
                }
                kj5Var.a(0, 3, kj5.e);
            }
            if (lp7Var != null) {
                if (i9 > 0) {
                    lp7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (lp7Var.b(i2)) {
                    int m = rod.m(lp7Var.e, lp7Var.d);
                    String str2 = nkc.a;
                    byte[] bArr2 = lp7Var.d;
                    o58 o58Var2 = this.e;
                    o58Var2.L(m, bArr2);
                    this.c.a(this.o, o58Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (o58Var.a[b + 2] == 1) {
                        lp7Var.d(i8);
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
            kj5Var.a(i5, i6, bArr);
        }
        if (lp7Var != null) {
            lp7Var.a(i5, i6, bArr);
        }
    }

    @Override // lx3
    public final void d() {
        rod.a(this.g);
        kj5 kj5Var = this.h;
        kj5Var.d = false;
        kj5Var.b = 0;
        kj5Var.c = 0;
        lp7 lp7Var = this.f;
        if (lp7Var != null) {
            lp7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // lx3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // lx3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // lx3
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.a = tecVar.e;
        tecVar.b();
        this.b = na4Var.o0(tecVar.d, 2);
        f7a f7aVar = this.c;
        if (f7aVar != null) {
            f7aVar.b(na4Var, tecVar);
        }
    }

    @Override // lx3
    public final void e() {
    }
}
