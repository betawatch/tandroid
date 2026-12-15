// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gk5 implements zx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public wbc b;
    public final j8a c;
    public final String d;
    public final p68 e;
    public final hq7 f;
    public final boolean[] g = new boolean[4];
    public final fk5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public gk5(j8a j8aVar, String str) {
        this.c = j8aVar;
        this.d = str;
        fk5 fk5Var = new fk5();
        fk5Var.a = new byte[128];
        this.h = fk5Var;
        if (j8aVar != null) {
            this.f = new hq7(ov7.H2);
            this.e = new p68();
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
    @Override // zx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(p68 p68Var) {
        fk5 fk5Var;
        hq7 hq7Var;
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
        int i5 = p68Var.b;
        int i6 = p68Var.c;
        byte[] bArr = p68Var.a;
        this.i += p68Var.a();
        this.b.e(p68Var.a(), p68Var);
        while (true) {
            int b = jqd.b(bArr, i5, i6, this.g);
            fk5Var = this.h;
            hq7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = p68Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    fk5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (fk5Var.d) {
                    int i11 = fk5Var.b - i10;
                    fk5Var.b = i11;
                    if (fk5Var.c == 0 && i8 == 181) {
                        fk5Var.c = i11;
                        i = i6;
                    } else {
                        fk5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(fk5Var.a, fk5Var.b);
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
                            es4 es4Var = new es4();
                            es4Var.a = str;
                            es4Var.r = qm7.n(this.d);
                            es4Var.s = qm7.n("video/mpeg2");
                            es4Var.z = i13;
                            es4Var.A = i14;
                            es4Var.H = f2;
                            es4Var.v = Collections.singletonList(copyOf);
                            fs4 fs4Var = new fs4(es4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[fk5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(fs4Var, Long.valueOf(j4));
                            this.b.g((fs4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * ov7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        es4 es4Var2 = new es4();
                        es4Var2.a = str;
                        es4Var2.r = qm7.n(this.d);
                        es4Var2.s = qm7.n("video/mpeg2");
                        es4Var2.z = i13;
                        es4Var2.A = i14;
                        es4Var2.H = f2;
                        es4Var2.v = Collections.singletonList(copyOf);
                        fs4 fs4Var2 = new fs4(es4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(fs4Var2, Long.valueOf(j4));
                        this.b.g((fs4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        fk5Var.d = true;
                    }
                }
                fk5Var.a(0, 3, fk5.e);
            }
            if (hq7Var != null) {
                if (i9 > 0) {
                    hq7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (hq7Var.b(i2)) {
                    int m = jqd.m(hq7Var.e, hq7Var.d);
                    String str2 = gmc.a;
                    byte[] bArr2 = hq7Var.d;
                    p68 p68Var2 = this.e;
                    p68Var2.L(m, bArr2);
                    this.c.a(this.o, p68Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (p68Var.a[b + 2] == 1) {
                        hq7Var.d(i8);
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
            fk5Var.a(i5, i6, bArr);
        }
        if (hq7Var != null) {
            hq7Var.a(i5, i6, bArr);
        }
    }

    @Override // zx3
    public final void d() {
        jqd.a(this.g);
        fk5 fk5Var = this.h;
        fk5Var.d = false;
        fk5Var.b = 0;
        fk5Var.c = 0;
        hq7 hq7Var = this.f;
        if (hq7Var != null) {
            hq7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // zx3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // zx3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // zx3
    public final void h(bb4 bb4Var, mgc mgcVar) {
        mgcVar.a();
        mgcVar.b();
        this.a = mgcVar.e;
        mgcVar.b();
        this.b = bb4Var.m0(mgcVar.d, 2);
        j8a j8aVar = this.c;
        if (j8aVar != null) {
            j8aVar.b(bb4Var, mgcVar);
        }
    }

    @Override // zx3
    public final void e() {
    }
}
