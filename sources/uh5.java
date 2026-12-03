// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class uh5 implements ex3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public v7c b;
    public final z4a c;
    public final String d;
    public final d38 e;
    public final ao7 f;
    public final boolean[] g = new boolean[4];
    public final th5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public uh5(z4a z4aVar, String str) {
        this.c = z4aVar;
        this.d = str;
        th5 th5Var = new th5();
        th5Var.a = new byte[128];
        this.h = th5Var;
        if (z4aVar != null) {
            this.f = new ao7(es7.H2);
            this.e = new d38();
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
    @Override // ex3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(d38 d38Var) {
        th5 th5Var;
        ao7 ao7Var;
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
        int i5 = d38Var.b;
        int i6 = d38Var.c;
        byte[] bArr = d38Var.a;
        this.i += d38Var.a();
        this.b.e(d38Var.a(), d38Var);
        while (true) {
            int b = kmd.b(bArr, i5, i6, this.g);
            th5Var = this.h;
            ao7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = d38Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    th5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (th5Var.d) {
                    int i11 = th5Var.b - i10;
                    th5Var.b = i11;
                    if (th5Var.c == 0 && i8 == 181) {
                        th5Var.c = i11;
                        i = i6;
                    } else {
                        th5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(th5Var.a, th5Var.b);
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
                            dr4 dr4Var = new dr4();
                            dr4Var.a = str;
                            dr4Var.r = jk7.n(this.d);
                            dr4Var.s = jk7.n("video/mpeg2");
                            dr4Var.z = i13;
                            dr4Var.A = i14;
                            dr4Var.H = f2;
                            dr4Var.v = Collections.singletonList(copyOf);
                            er4 er4Var = new er4(dr4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[th5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(er4Var, Long.valueOf(j4));
                            this.b.g((er4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * 121;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        dr4 dr4Var2 = new dr4();
                        dr4Var2.a = str;
                        dr4Var2.r = jk7.n(this.d);
                        dr4Var2.s = jk7.n("video/mpeg2");
                        dr4Var2.z = i13;
                        dr4Var2.A = i14;
                        dr4Var2.H = f2;
                        dr4Var2.v = Collections.singletonList(copyOf);
                        er4 er4Var2 = new er4(dr4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(er4Var2, Long.valueOf(j4));
                        this.b.g((er4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        th5Var.d = true;
                    }
                }
                th5Var.a(0, 3, th5.e);
            }
            if (ao7Var != null) {
                if (i9 > 0) {
                    ao7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (ao7Var.b(i2)) {
                    int m = kmd.m(ao7Var.e, ao7Var.d);
                    String str2 = hic.a;
                    byte[] bArr2 = ao7Var.d;
                    d38 d38Var2 = this.e;
                    d38Var2.L(m, bArr2);
                    this.c.a(this.o, d38Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (d38Var.a[b + 2] == 1) {
                        ao7Var.d(i8);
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
            th5Var.a(i5, i6, bArr);
        }
        if (ao7Var != null) {
            ao7Var.a(i5, i6, bArr);
        }
    }

    @Override // ex3
    public final void d() {
        kmd.a(this.g);
        th5 th5Var = this.h;
        th5Var.d = false;
        th5Var.b = 0;
        th5Var.c = 0;
        ao7 ao7Var = this.f;
        if (ao7Var != null) {
            ao7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // ex3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // ex3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // ex3
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.a = jccVar.e;
        jccVar.b();
        this.b = ha4Var.e0(jccVar.d, 2);
        z4a z4aVar = this.c;
        if (z4aVar != null) {
            z4aVar.b(ha4Var, jccVar);
        }
    }

    @Override // ex3
    public final void e() {
    }
}
