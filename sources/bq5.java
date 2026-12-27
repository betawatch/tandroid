// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bq5 implements z14 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public z5e b;
    public final rha c;
    public final String d;
    public final te8 e;
    public final yx7 f;
    public final boolean[] g = new boolean[4];
    public final aq5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public bq5(rha rhaVar, String str) {
        this.c = rhaVar;
        this.d = str;
        aq5 aq5Var = new aq5();
        aq5Var.a = new byte[128];
        this.h = aq5Var;
        if (rhaVar != null) {
            this.f = new yx7(e38.H2);
            this.e = new te8();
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
    @Override // z14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(te8 te8Var) {
        aq5 aq5Var;
        yx7 yx7Var;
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
        int i5 = te8Var.b;
        int i6 = te8Var.c;
        byte[] bArr = te8Var.a;
        this.i += te8Var.a();
        this.b.e(te8Var.a(), te8Var);
        while (true) {
            int b = rnf.b(bArr, i5, i6, this.g);
            aq5Var = this.h;
            yx7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = te8Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    aq5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (aq5Var.d) {
                    int i11 = aq5Var.b - i10;
                    aq5Var.b = i11;
                    if (aq5Var.c == 0 && i8 == 181) {
                        aq5Var.c = i11;
                        i = i6;
                    } else {
                        aq5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(aq5Var.a, aq5Var.b);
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
                            bx4 bx4Var = new bx4();
                            bx4Var.a = str;
                            bx4Var.r = vt7.n(this.d);
                            bx4Var.s = vt7.n("video/mpeg2");
                            bx4Var.z = i13;
                            bx4Var.A = i14;
                            bx4Var.H = f2;
                            bx4Var.v = Collections.singletonList(copyOf);
                            cx4 cx4Var = new cx4(bx4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[aq5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(cx4Var, Long.valueOf(j4));
                            this.b.g((cx4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * e38.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        bx4 bx4Var2 = new bx4();
                        bx4Var2.a = str;
                        bx4Var2.r = vt7.n(this.d);
                        bx4Var2.s = vt7.n("video/mpeg2");
                        bx4Var2.z = i13;
                        bx4Var2.A = i14;
                        bx4Var2.H = f2;
                        bx4Var2.v = Collections.singletonList(copyOf);
                        cx4 cx4Var2 = new cx4(bx4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(cx4Var2, Long.valueOf(j4));
                        this.b.g((cx4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        aq5Var.d = true;
                    }
                }
                aq5Var.a(0, 3, aq5.e);
            }
            if (yx7Var != null) {
                if (i9 > 0) {
                    yx7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (yx7Var.b(i2)) {
                    int m = rnf.m(yx7Var.e, yx7Var.d);
                    String str2 = ghe.a;
                    byte[] bArr2 = yx7Var.d;
                    te8 te8Var2 = this.e;
                    te8Var2.L(m, bArr2);
                    this.c.a(this.o, te8Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (te8Var.a[b + 2] == 1) {
                        yx7Var.d(i8);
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
            aq5Var.a(i5, i6, bArr);
        }
        if (yx7Var != null) {
            yx7Var.a(i5, i6, bArr);
        }
    }

    @Override // z14
    public final void c() {
        rnf.a(this.g);
        aq5 aq5Var = this.h;
        aq5Var.d = false;
        aq5Var.b = 0;
        aq5Var.c = 0;
        yx7 yx7Var = this.f;
        if (yx7Var != null) {
            yx7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // z14
    public final void e() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // z14
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // z14
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.a = vaeVar.e;
        vaeVar.b();
        this.b = of4Var.E0(vaeVar.d, 2);
        rha rhaVar = this.c;
        if (rhaVar != null) {
            rhaVar.b(of4Var, vaeVar);
        }
    }

    @Override // z14
    public final void d() {
    }
}
