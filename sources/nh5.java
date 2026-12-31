// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nh5 implements hx3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public m8f b;
    public final q3a c;
    public final String d;
    public final h48 e;
    public final un7 f;
    public final boolean[] g = new boolean[4];
    public final mh5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public nh5(q3a q3aVar, String str) {
        this.c = q3aVar;
        this.d = str;
        mh5 mh5Var = new mh5();
        mh5Var.a = new byte[128];
        this.h = mh5Var;
        if (q3aVar != null) {
            this.f = new un7(ws7.H2);
            this.e = new h48();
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
    @Override // hx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(h48 h48Var) {
        mh5 mh5Var;
        un7 un7Var;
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
        int i5 = h48Var.b;
        int i6 = h48Var.c;
        byte[] bArr = h48Var.a;
        this.i += h48Var.a();
        this.b.e(h48Var.a(), h48Var);
        while (true) {
            int b = jpg.b(bArr, i5, i6, this.g);
            mh5Var = this.h;
            un7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = h48Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    mh5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (mh5Var.d) {
                    int i11 = mh5Var.b - i10;
                    mh5Var.b = i11;
                    if (mh5Var.c == 0 && i8 == 181) {
                        mh5Var.c = i11;
                        i = i6;
                    } else {
                        mh5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(mh5Var.a, mh5Var.b);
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
                            pq4 pq4Var = new pq4();
                            pq4Var.a = str;
                            pq4Var.r = rj7.n(this.d);
                            pq4Var.s = rj7.n("video/mpeg2");
                            pq4Var.z = i13;
                            pq4Var.A = i14;
                            pq4Var.H = f2;
                            pq4Var.v = Collections.singletonList(copyOf);
                            qq4 qq4Var = new qq4(pq4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[mh5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(qq4Var, Long.valueOf(j4));
                            this.b.g((qq4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * ws7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        pq4 pq4Var2 = new pq4();
                        pq4Var2.a = str;
                        pq4Var2.r = rj7.n(this.d);
                        pq4Var2.s = rj7.n("video/mpeg2");
                        pq4Var2.z = i13;
                        pq4Var2.A = i14;
                        pq4Var2.H = f2;
                        pq4Var2.v = Collections.singletonList(copyOf);
                        qq4 qq4Var2 = new qq4(pq4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(qq4Var2, Long.valueOf(j4));
                        this.b.g((qq4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        mh5Var.d = true;
                    }
                }
                mh5Var.a(0, 3, mh5.e);
            }
            if (un7Var != null) {
                if (i9 > 0) {
                    un7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (un7Var.b(i2)) {
                    int m = jpg.m(un7Var.e, un7Var.d);
                    String str2 = pjf.a;
                    byte[] bArr2 = un7Var.d;
                    h48 h48Var2 = this.e;
                    h48Var2.L(m, bArr2);
                    this.c.a(this.o, h48Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (h48Var.a[b + 2] == 1) {
                        un7Var.d(i8);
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
            mh5Var.a(i5, i6, bArr);
        }
        if (un7Var != null) {
            un7Var.a(i5, i6, bArr);
        }
    }

    @Override // hx3
    public final void d() {
        jpg.a(this.g);
        mh5 mh5Var = this.h;
        mh5Var.d = false;
        mh5Var.b = 0;
        mh5Var.c = 0;
        un7 un7Var = this.f;
        if (un7Var != null) {
            un7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // hx3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // hx3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // hx3
    public final void h(y94 y94Var, mdf mdfVar) {
        mdfVar.a();
        mdfVar.b();
        this.a = mdfVar.e;
        mdfVar.b();
        this.b = y94Var.D1(mdfVar.d, 2);
        q3a q3aVar = this.c;
        if (q3aVar != null) {
            q3aVar.b(y94Var, mdfVar);
        }
    }

    @Override // hx3
    public final void e() {
    }
}
