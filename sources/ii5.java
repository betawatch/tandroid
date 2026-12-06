// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ii5 implements jx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public p9c b;
    public final r6a c;
    public final String d;
    public final r48 e;
    public final ro7 f;
    public final boolean[] g = new boolean[4];
    public final hi5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public ii5(r6a r6aVar, String str) {
        this.c = r6aVar;
        this.d = str;
        hi5 hi5Var = new hi5();
        hi5Var.a = new byte[128];
        this.h = hi5Var;
        if (r6aVar != null) {
            this.f = new ro7(yt7.H2);
            this.e = new r48();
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
    @Override // jx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(r48 r48Var) {
        hi5 hi5Var;
        ro7 ro7Var;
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
        int i5 = r48Var.b;
        int i6 = r48Var.c;
        byte[] bArr = r48Var.a;
        this.i += r48Var.a();
        this.b.e(r48Var.a(), r48Var);
        while (true) {
            int b = fod.b(bArr, i5, i6, this.g);
            hi5Var = this.h;
            ro7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = r48Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    hi5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (hi5Var.d) {
                    int i11 = hi5Var.b - i10;
                    hi5Var.b = i11;
                    if (hi5Var.c == 0 && i8 == 181) {
                        hi5Var.c = i11;
                        i = i6;
                    } else {
                        hi5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(hi5Var.a, hi5Var.b);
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
                            nr4 nr4Var = new nr4();
                            nr4Var.a = str;
                            nr4Var.r = al7.n(this.d);
                            nr4Var.s = al7.n("video/mpeg2");
                            nr4Var.z = i13;
                            nr4Var.A = i14;
                            nr4Var.H = f2;
                            nr4Var.v = Collections.singletonList(copyOf);
                            or4 or4Var = new or4(nr4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[hi5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(or4Var, Long.valueOf(j4));
                            this.b.g((or4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * yt7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        nr4 nr4Var2 = new nr4();
                        nr4Var2.a = str;
                        nr4Var2.r = al7.n(this.d);
                        nr4Var2.s = al7.n("video/mpeg2");
                        nr4Var2.z = i13;
                        nr4Var2.A = i14;
                        nr4Var2.H = f2;
                        nr4Var2.v = Collections.singletonList(copyOf);
                        or4 or4Var2 = new or4(nr4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(or4Var2, Long.valueOf(j4));
                        this.b.g((or4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        hi5Var.d = true;
                    }
                }
                hi5Var.a(0, 3, hi5.e);
            }
            if (ro7Var != null) {
                if (i9 > 0) {
                    ro7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (ro7Var.b(i2)) {
                    int m = fod.m(ro7Var.e, ro7Var.d);
                    String str2 = dkc.a;
                    byte[] bArr2 = ro7Var.d;
                    r48 r48Var2 = this.e;
                    r48Var2.L(m, bArr2);
                    this.c.a(this.o, r48Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (r48Var.a[b + 2] == 1) {
                        ro7Var.d(i8);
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
            hi5Var.a(i5, i6, bArr);
        }
        if (ro7Var != null) {
            ro7Var.a(i5, i6, bArr);
        }
    }

    @Override // jx3
    public final void d() {
        fod.a(this.g);
        hi5 hi5Var = this.h;
        hi5Var.d = false;
        hi5Var.b = 0;
        hi5Var.c = 0;
        ro7 ro7Var = this.f;
        if (ro7Var != null) {
            ro7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // jx3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // jx3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // jx3
    public final void h(ka4 ka4Var, eec eecVar) {
        eecVar.a();
        eecVar.b();
        this.a = eecVar.e;
        eecVar.b();
        this.b = ka4Var.a0(eecVar.d, 2);
        r6a r6aVar = this.c;
        if (r6aVar != null) {
            r6aVar.b(ka4Var, eecVar);
        }
    }

    @Override // jx3
    public final void e() {
    }
}
