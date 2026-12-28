// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nk5 implements yy3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public axe b;
    public final w7a c;
    public final String d;
    public final z68 e;
    public final uq7 f;
    public final boolean[] g = new boolean[4];
    public final mk5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public nk5(w7a w7aVar, String str) {
        this.c = w7aVar;
        this.d = str;
        mk5 mk5Var = new mk5();
        mk5Var.a = new byte[128];
        this.h = mk5Var;
        if (w7aVar != null) {
            this.f = new uq7(yv7.H2);
            this.e = new z68();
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
    @Override // yy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(z68 z68Var) {
        mk5 mk5Var;
        uq7 uq7Var;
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
        int i5 = z68Var.b;
        int i6 = z68Var.c;
        byte[] bArr = z68Var.a;
        this.i += z68Var.a();
        this.b.e(z68Var.a(), z68Var);
        while (true) {
            int b = aeg.b(bArr, i5, i6, this.g);
            mk5Var = this.h;
            uq7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = z68Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    mk5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (mk5Var.d) {
                    int i11 = mk5Var.b - i10;
                    mk5Var.b = i11;
                    if (mk5Var.c == 0 && i8 == 181) {
                        mk5Var.c = i11;
                        i = i6;
                    } else {
                        mk5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(mk5Var.a, mk5Var.b);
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
                            ct4 ct4Var = new ct4();
                            ct4Var.a = str;
                            ct4Var.r = sm7.n(this.d);
                            ct4Var.s = sm7.n("video/mpeg2");
                            ct4Var.z = i13;
                            ct4Var.A = i14;
                            ct4Var.H = f2;
                            ct4Var.v = Collections.singletonList(copyOf);
                            dt4 dt4Var = new dt4(ct4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[mk5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(dt4Var, Long.valueOf(j4));
                            this.b.g((dt4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * yv7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        ct4 ct4Var2 = new ct4();
                        ct4Var2.a = str;
                        ct4Var2.r = sm7.n(this.d);
                        ct4Var2.s = sm7.n("video/mpeg2");
                        ct4Var2.z = i13;
                        ct4Var2.A = i14;
                        ct4Var2.H = f2;
                        ct4Var2.v = Collections.singletonList(copyOf);
                        dt4 dt4Var2 = new dt4(ct4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(dt4Var2, Long.valueOf(j4));
                        this.b.g((dt4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        mk5Var.d = true;
                    }
                }
                mk5Var.a(0, 3, mk5.e);
            }
            if (uq7Var != null) {
                if (i9 > 0) {
                    uq7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (uq7Var.b(i2)) {
                    int m = aeg.m(uq7Var.e, uq7Var.d);
                    String str2 = t7f.a;
                    byte[] bArr2 = uq7Var.d;
                    z68 z68Var2 = this.e;
                    z68Var2.L(m, bArr2);
                    this.c.a(this.o, z68Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (z68Var.a[b + 2] == 1) {
                        uq7Var.d(i8);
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
            mk5Var.a(i5, i6, bArr);
        }
        if (uq7Var != null) {
            uq7Var.a(i5, i6, bArr);
        }
    }

    @Override // yy3
    public final void g() {
        aeg.a(this.g);
        mk5 mk5Var = this.h;
        mk5Var.d = false;
        mk5Var.b = 0;
        mk5Var.c = 0;
        uq7 uq7Var = this.f;
        if (uq7Var != null) {
            uq7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // yy3
    public final void i() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // yy3
    public final void j(int i, long j) {
        this.m = j;
    }

    @Override // yy3
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.a = o1fVar.e;
        o1fVar.b();
        this.b = yb4Var.X0(o1fVar.d, 2);
        w7a w7aVar = this.c;
        if (w7aVar != null) {
            w7aVar.b(yb4Var, o1fVar);
        }
    }

    @Override // yy3
    public final void h() {
    }
}
