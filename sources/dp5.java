// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dp5 implements x04 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public rkc b;
    public final jga c;
    public final String d;
    public final jd8 e;
    public final rw7 f;
    public final boolean[] g = new boolean[4];
    public final cp5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public dp5(jga jgaVar, String str) {
        this.c = jgaVar;
        this.d = str;
        cp5 cp5Var = new cp5();
        cp5Var.a = new byte[128];
        this.h = cp5Var;
        if (jgaVar != null) {
            this.f = new rw7(v18.H2);
            this.e = new jd8();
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
    @Override // x04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(jd8 jd8Var) {
        cp5 cp5Var;
        rw7 rw7Var;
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
        int i5 = jd8Var.b;
        int i6 = jd8Var.c;
        byte[] bArr = jd8Var.a;
        this.i += jd8Var.a();
        this.b.e(jd8Var.a(), jd8Var);
        while (true) {
            int b = h1e.b(bArr, i5, i6, this.g);
            cp5Var = this.h;
            rw7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = jd8Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    cp5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (cp5Var.d) {
                    int i11 = cp5Var.b - i10;
                    cp5Var.b = i11;
                    if (cp5Var.c == 0 && i8 == 181) {
                        cp5Var.c = i11;
                        i = i6;
                    } else {
                        cp5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(cp5Var.a, cp5Var.b);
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
                            dw4 dw4Var = new dw4();
                            dw4Var.a = str;
                            dw4Var.r = ns7.n(this.d);
                            dw4Var.s = ns7.n("video/mpeg2");
                            dw4Var.z = i13;
                            dw4Var.A = i14;
                            dw4Var.H = f2;
                            dw4Var.v = Collections.singletonList(copyOf);
                            ew4 ew4Var = new ew4(dw4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[cp5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(ew4Var, Long.valueOf(j4));
                            this.b.g((ew4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * v18.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        dw4 dw4Var2 = new dw4();
                        dw4Var2.a = str;
                        dw4Var2.r = ns7.n(this.d);
                        dw4Var2.s = ns7.n("video/mpeg2");
                        dw4Var2.z = i13;
                        dw4Var2.A = i14;
                        dw4Var2.H = f2;
                        dw4Var2.v = Collections.singletonList(copyOf);
                        ew4 ew4Var2 = new ew4(dw4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(ew4Var2, Long.valueOf(j4));
                        this.b.g((ew4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        cp5Var.d = true;
                    }
                }
                cp5Var.a(0, 3, cp5.e);
            }
            if (rw7Var != null) {
                if (i9 > 0) {
                    rw7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (rw7Var.b(i2)) {
                    int m = h1e.m(rw7Var.e, rw7Var.d);
                    String str2 = ovc.a;
                    byte[] bArr2 = rw7Var.d;
                    jd8 jd8Var2 = this.e;
                    jd8Var2.L(m, bArr2);
                    this.c.a(this.o, jd8Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (jd8Var.a[b + 2] == 1) {
                        rw7Var.d(i8);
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
            cp5Var.a(i5, i6, bArr);
        }
        if (rw7Var != null) {
            rw7Var.a(i5, i6, bArr);
        }
    }

    @Override // x04
    public final void d() {
        h1e.a(this.g);
        cp5 cp5Var = this.h;
        cp5Var.d = false;
        cp5Var.b = 0;
        cp5Var.c = 0;
        rw7 rw7Var = this.f;
        if (rw7Var != null) {
            rw7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // x04
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // x04
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // x04
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.a = mpcVar.e;
        mpcVar.b();
        this.b = re4Var.I1(mpcVar.d, 2);
        jga jgaVar = this.c;
        if (jgaVar != null) {
            jgaVar.b(re4Var, mpcVar);
        }
    }

    @Override // x04
    public final void e() {
    }
}
