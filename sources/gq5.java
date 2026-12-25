// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gq5 implements d24 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public llc b;
    public final yga c;
    public final String d;
    public final yd8 e;
    public final ox7 f;
    public final boolean[] g = new boolean[4];
    public final fq5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public gq5(yga ygaVar, String str) {
        this.c = ygaVar;
        this.d = str;
        fq5 fq5Var = new fq5();
        fq5Var.a = new byte[128];
        this.h = fq5Var;
        if (ygaVar != null) {
            this.f = new ox7(v28.H2);
            this.e = new yd8();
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
    @Override // d24
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(yd8 yd8Var) {
        fq5 fq5Var;
        ox7 ox7Var;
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
        int i5 = yd8Var.b;
        int i6 = yd8Var.c;
        byte[] bArr = yd8Var.a;
        this.i += yd8Var.a();
        this.b.e(yd8Var.a(), yd8Var);
        while (true) {
            int b = b3e.b(bArr, i5, i6, this.g);
            fq5Var = this.h;
            ox7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = yd8Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    fq5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (fq5Var.d) {
                    int i11 = fq5Var.b - i10;
                    fq5Var.b = i11;
                    if (fq5Var.c == 0 && i8 == 181) {
                        fq5Var.c = i11;
                        i = i6;
                    } else {
                        fq5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(fq5Var.a, fq5Var.b);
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
                            fx4 fx4Var = new fx4();
                            fx4Var.a = str;
                            fx4Var.r = lt7.n(this.d);
                            fx4Var.s = lt7.n("video/mpeg2");
                            fx4Var.z = i13;
                            fx4Var.A = i14;
                            fx4Var.H = f2;
                            fx4Var.v = Collections.singletonList(copyOf);
                            gx4 gx4Var = new gx4(fx4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[fq5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(gx4Var, Long.valueOf(j4));
                            this.b.g((gx4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * v28.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        fx4 fx4Var2 = new fx4();
                        fx4Var2.a = str;
                        fx4Var2.r = lt7.n(this.d);
                        fx4Var2.s = lt7.n("video/mpeg2");
                        fx4Var2.z = i13;
                        fx4Var2.A = i14;
                        fx4Var2.H = f2;
                        fx4Var2.v = Collections.singletonList(copyOf);
                        gx4 gx4Var2 = new gx4(fx4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(gx4Var2, Long.valueOf(j4));
                        this.b.g((gx4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        fq5Var.d = true;
                    }
                }
                fq5Var.a(0, 3, fq5.e);
            }
            if (ox7Var != null) {
                if (i9 > 0) {
                    ox7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (ox7Var.b(i2)) {
                    int m = b3e.m(ox7Var.e, ox7Var.d);
                    String str2 = swc.a;
                    byte[] bArr2 = ox7Var.d;
                    yd8 yd8Var2 = this.e;
                    yd8Var2.L(m, bArr2);
                    this.c.a(this.o, yd8Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (yd8Var.a[b + 2] == 1) {
                        ox7Var.d(i8);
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
            fq5Var.a(i5, i6, bArr);
        }
        if (ox7Var != null) {
            ox7Var.a(i5, i6, bArr);
        }
    }

    @Override // d24
    public final void c() {
        b3e.a(this.g);
        fq5 fq5Var = this.h;
        fq5Var.d = false;
        fq5Var.b = 0;
        fq5Var.c = 0;
        ox7 ox7Var = this.f;
        if (ox7Var != null) {
            ox7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // d24
    public final void e() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // d24
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // d24
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.a = iqcVar.e;
        iqcVar.b();
        this.b = tf4Var.m1(iqcVar.d, 2);
        yga ygaVar = this.c;
        if (ygaVar != null) {
            ygaVar.b(tf4Var, iqcVar);
        }
    }

    @Override // d24
    public final void d() {
    }
}
