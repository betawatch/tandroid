// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mj5 implements nx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public jac b;
    public final l7a c;
    public final String d;
    public final z58 e;
    public final yp7 f;
    public final boolean[] g = new boolean[4];
    public final lj5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public mj5(l7a l7aVar, String str) {
        this.c = l7aVar;
        this.d = str;
        lj5 lj5Var = new lj5();
        lj5Var.a = new byte[128];
        this.h = lj5Var;
        if (l7aVar != null) {
            this.f = new yp7(dv7.H2);
            this.e = new z58();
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
    @Override // nx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(z58 z58Var) {
        lj5 lj5Var;
        yp7 yp7Var;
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
        int i5 = z58Var.b;
        int i6 = z58Var.c;
        byte[] bArr = z58Var.a;
        this.i += z58Var.a();
        this.b.e(z58Var.a(), z58Var);
        while (true) {
            int b = yod.b(bArr, i5, i6, this.g);
            lj5Var = this.h;
            yp7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = z58Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    lj5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (lj5Var.d) {
                    int i11 = lj5Var.b - i10;
                    lj5Var.b = i11;
                    if (lj5Var.c == 0 && i8 == 181) {
                        lj5Var.c = i11;
                        i = i6;
                    } else {
                        lj5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(lj5Var.a, lj5Var.b);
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
                            tr4 tr4Var = new tr4();
                            tr4Var.a = str;
                            tr4Var.r = gm7.n(this.d);
                            tr4Var.s = gm7.n("video/mpeg2");
                            tr4Var.z = i13;
                            tr4Var.A = i14;
                            tr4Var.H = f2;
                            tr4Var.v = Collections.singletonList(copyOf);
                            ur4 ur4Var = new ur4(tr4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[lj5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(ur4Var, Long.valueOf(j4));
                            this.b.g((ur4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * dv7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        tr4 tr4Var2 = new tr4();
                        tr4Var2.a = str;
                        tr4Var2.r = gm7.n(this.d);
                        tr4Var2.s = gm7.n("video/mpeg2");
                        tr4Var2.z = i13;
                        tr4Var2.A = i14;
                        tr4Var2.H = f2;
                        tr4Var2.v = Collections.singletonList(copyOf);
                        ur4 ur4Var2 = new ur4(tr4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(ur4Var2, Long.valueOf(j4));
                        this.b.g((ur4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        lj5Var.d = true;
                    }
                }
                lj5Var.a(0, 3, lj5.e);
            }
            if (yp7Var != null) {
                if (i9 > 0) {
                    yp7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (yp7Var.b(i2)) {
                    int m = yod.m(yp7Var.e, yp7Var.d);
                    String str2 = wkc.a;
                    byte[] bArr2 = yp7Var.d;
                    z58 z58Var2 = this.e;
                    z58Var2.L(m, bArr2);
                    this.c.a(this.o, z58Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (z58Var.a[b + 2] == 1) {
                        yp7Var.d(i8);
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
            lj5Var.a(i5, i6, bArr);
        }
        if (yp7Var != null) {
            yp7Var.a(i5, i6, bArr);
        }
    }

    @Override // nx3
    public final void d() {
        yod.a(this.g);
        lj5 lj5Var = this.h;
        lj5Var.d = false;
        lj5Var.b = 0;
        lj5Var.c = 0;
        yp7 yp7Var = this.f;
        if (yp7Var != null) {
            yp7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // nx3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // nx3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // nx3
    public final void h(oa4 oa4Var, yec yecVar) {
        yecVar.a();
        yecVar.b();
        this.a = yecVar.e;
        yecVar.b();
        this.b = oa4Var.m0(yecVar.d, 2);
        l7a l7aVar = this.c;
        if (l7aVar != null) {
            l7aVar.b(oa4Var, yecVar);
        }
    }

    @Override // nx3
    public final void e() {
    }
}
