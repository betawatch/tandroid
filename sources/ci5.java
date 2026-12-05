// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ci5 implements fx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public j9c b;
    public final h6a c;
    public final String d;
    public final l48 e;
    public final lo7 f;
    public final boolean[] g = new boolean[4];
    public final bi5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public ci5(h6a h6aVar, String str) {
        this.c = h6aVar;
        this.d = str;
        bi5 bi5Var = new bi5();
        bi5Var.a = new byte[128];
        this.h = bi5Var;
        if (h6aVar != null) {
            this.f = new lo7(rt7.H2);
            this.e = new l48();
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
    @Override // fx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(l48 l48Var) {
        bi5 bi5Var;
        lo7 lo7Var;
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
        int i5 = l48Var.b;
        int i6 = l48Var.c;
        byte[] bArr = l48Var.a;
        this.i += l48Var.a();
        this.b.e(l48Var.a(), l48Var);
        while (true) {
            int b = aod.b(bArr, i5, i6, this.g);
            bi5Var = this.h;
            lo7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = l48Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    bi5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (bi5Var.d) {
                    int i11 = bi5Var.b - i10;
                    bi5Var.b = i11;
                    if (bi5Var.c == 0 && i8 == 181) {
                        bi5Var.c = i11;
                        i = i6;
                    } else {
                        bi5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(bi5Var.a, bi5Var.b);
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
                            lr4 lr4Var = new lr4();
                            lr4Var.a = str;
                            lr4Var.r = uk7.n(this.d);
                            lr4Var.s = uk7.n("video/mpeg2");
                            lr4Var.z = i13;
                            lr4Var.A = i14;
                            lr4Var.H = f2;
                            lr4Var.v = Collections.singletonList(copyOf);
                            mr4 mr4Var = new mr4(lr4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[bi5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(mr4Var, Long.valueOf(j4));
                            this.b.g((mr4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * rt7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        lr4 lr4Var2 = new lr4();
                        lr4Var2.a = str;
                        lr4Var2.r = uk7.n(this.d);
                        lr4Var2.s = uk7.n("video/mpeg2");
                        lr4Var2.z = i13;
                        lr4Var2.A = i14;
                        lr4Var2.H = f2;
                        lr4Var2.v = Collections.singletonList(copyOf);
                        mr4 mr4Var2 = new mr4(lr4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(mr4Var2, Long.valueOf(j4));
                        this.b.g((mr4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        bi5Var.d = true;
                    }
                }
                bi5Var.a(0, 3, bi5.e);
            }
            if (lo7Var != null) {
                if (i9 > 0) {
                    lo7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (lo7Var.b(i2)) {
                    int m = aod.m(lo7Var.e, lo7Var.d);
                    String str2 = wjc.a;
                    byte[] bArr2 = lo7Var.d;
                    l48 l48Var2 = this.e;
                    l48Var2.L(m, bArr2);
                    this.c.a(this.o, l48Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (l48Var.a[b + 2] == 1) {
                        lo7Var.d(i8);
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
            bi5Var.a(i5, i6, bArr);
        }
        if (lo7Var != null) {
            lo7Var.a(i5, i6, bArr);
        }
    }

    @Override // fx3
    public final void d() {
        aod.a(this.g);
        bi5 bi5Var = this.h;
        bi5Var.d = false;
        bi5Var.b = 0;
        bi5Var.c = 0;
        lo7 lo7Var = this.f;
        if (lo7Var != null) {
            lo7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // fx3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // fx3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // fx3
    public final void h(ga4 ga4Var, ydc ydcVar) {
        ydcVar.a();
        ydcVar.b();
        this.a = ydcVar.e;
        ydcVar.b();
        this.b = ga4Var.e0(ydcVar.d, 2);
        h6a h6aVar = this.c;
        if (h6aVar != null) {
            h6aVar.b(ga4Var, ydcVar);
        }
    }

    @Override // fx3
    public final void e() {
    }
}
