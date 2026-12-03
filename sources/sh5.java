// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sh5 implements dx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public u7c b;
    public final y4a c;
    public final String d;
    public final c38 e;
    public final zn7 f;
    public final boolean[] g = new boolean[4];
    public final rh5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public sh5(y4a y4aVar, String str) {
        this.c = y4aVar;
        this.d = str;
        rh5 rh5Var = new rh5();
        rh5Var.a = new byte[128];
        this.h = rh5Var;
        if (y4aVar != null) {
            this.f = new zn7(ds7.H2);
            this.e = new c38();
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
    @Override // dx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(c38 c38Var) {
        rh5 rh5Var;
        zn7 zn7Var;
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
        int i5 = c38Var.b;
        int i6 = c38Var.c;
        byte[] bArr = c38Var.a;
        this.i += c38Var.a();
        this.b.e(c38Var.a(), c38Var);
        while (true) {
            int b = kmd.b(bArr, i5, i6, this.g);
            rh5Var = this.h;
            zn7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = c38Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    rh5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (rh5Var.d) {
                    int i11 = rh5Var.b - i10;
                    rh5Var.b = i11;
                    if (rh5Var.c == 0 && i8 == 181) {
                        rh5Var.c = i11;
                        i = i6;
                    } else {
                        rh5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(rh5Var.a, rh5Var.b);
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
                            br4 br4Var = new br4();
                            br4Var.a = str;
                            br4Var.r = ik7.n(this.d);
                            br4Var.s = ik7.n("video/mpeg2");
                            br4Var.z = i13;
                            br4Var.A = i14;
                            br4Var.H = f2;
                            br4Var.v = Collections.singletonList(copyOf);
                            cr4 cr4Var = new cr4(br4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[rh5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(cr4Var, Long.valueOf(j4));
                            this.b.g((cr4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * 121;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        br4 br4Var2 = new br4();
                        br4Var2.a = str;
                        br4Var2.r = ik7.n(this.d);
                        br4Var2.s = ik7.n("video/mpeg2");
                        br4Var2.z = i13;
                        br4Var2.A = i14;
                        br4Var2.H = f2;
                        br4Var2.v = Collections.singletonList(copyOf);
                        cr4 cr4Var2 = new cr4(br4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(cr4Var2, Long.valueOf(j4));
                        this.b.g((cr4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        rh5Var.d = true;
                    }
                }
                rh5Var.a(0, 3, rh5.e);
            }
            if (zn7Var != null) {
                if (i9 > 0) {
                    zn7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (zn7Var.b(i2)) {
                    int m = kmd.m(zn7Var.e, zn7Var.d);
                    String str2 = gic.a;
                    byte[] bArr2 = zn7Var.d;
                    c38 c38Var2 = this.e;
                    c38Var2.L(m, bArr2);
                    this.c.a(this.o, c38Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (c38Var.a[b + 2] == 1) {
                        zn7Var.d(i8);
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
            rh5Var.a(i5, i6, bArr);
        }
        if (zn7Var != null) {
            zn7Var.a(i5, i6, bArr);
        }
    }

    @Override // dx3
    public final void d() {
        kmd.a(this.g);
        rh5 rh5Var = this.h;
        rh5Var.d = false;
        rh5Var.b = 0;
        rh5Var.c = 0;
        zn7 zn7Var = this.f;
        if (zn7Var != null) {
            zn7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // dx3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // dx3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // dx3
    public final void h(ga4 ga4Var, icc iccVar) {
        iccVar.a();
        iccVar.b();
        this.a = iccVar.e;
        iccVar.b();
        this.b = ga4Var.e0(iccVar.d, 2);
        y4a y4aVar = this.c;
        if (y4aVar != null) {
            y4aVar.b(ga4Var, iccVar);
        }
    }

    @Override // dx3
    public final void e() {
    }
}
