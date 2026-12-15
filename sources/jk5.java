// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jk5 implements cy3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public fcc b;
    public final n8a c;
    public final String d;
    public final t68 e;
    public final lq7 f;
    public final boolean[] g = new boolean[4];
    public final ik5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public jk5(n8a n8aVar, String str) {
        this.c = n8aVar;
        this.d = str;
        ik5 ik5Var = new ik5();
        ik5Var.a = new byte[128];
        this.h = ik5Var;
        if (n8aVar != null) {
            this.f = new lq7(sv7.H2);
            this.e = new t68();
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
    @Override // cy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(t68 t68Var) {
        ik5 ik5Var;
        lq7 lq7Var;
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
        int i5 = t68Var.b;
        int i6 = t68Var.c;
        byte[] bArr = t68Var.a;
        this.i += t68Var.a();
        this.b.e(t68Var.a(), t68Var);
        while (true) {
            int b = vqd.b(bArr, i5, i6, this.g);
            ik5Var = this.h;
            lq7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = t68Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    ik5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (ik5Var.d) {
                    int i11 = ik5Var.b - i10;
                    ik5Var.b = i11;
                    if (ik5Var.c == 0 && i8 == 181) {
                        ik5Var.c = i11;
                        i = i6;
                    } else {
                        ik5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(ik5Var.a, ik5Var.b);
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
                            hs4 hs4Var = new hs4();
                            hs4Var.a = str;
                            hs4Var.r = um7.n(this.d);
                            hs4Var.s = um7.n("video/mpeg2");
                            hs4Var.z = i13;
                            hs4Var.A = i14;
                            hs4Var.H = f2;
                            hs4Var.v = Collections.singletonList(copyOf);
                            is4 is4Var = new is4(hs4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[ik5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(is4Var, Long.valueOf(j4));
                            this.b.g((is4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * sv7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        hs4 hs4Var2 = new hs4();
                        hs4Var2.a = str;
                        hs4Var2.r = um7.n(this.d);
                        hs4Var2.s = um7.n("video/mpeg2");
                        hs4Var2.z = i13;
                        hs4Var2.A = i14;
                        hs4Var2.H = f2;
                        hs4Var2.v = Collections.singletonList(copyOf);
                        is4 is4Var2 = new is4(hs4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(is4Var2, Long.valueOf(j4));
                        this.b.g((is4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        ik5Var.d = true;
                    }
                }
                ik5Var.a(0, 3, ik5.e);
            }
            if (lq7Var != null) {
                if (i9 > 0) {
                    lq7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (lq7Var.b(i2)) {
                    int m = vqd.m(lq7Var.e, lq7Var.d);
                    String str2 = pmc.a;
                    byte[] bArr2 = lq7Var.d;
                    t68 t68Var2 = this.e;
                    t68Var2.L(m, bArr2);
                    this.c.a(this.o, t68Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (t68Var.a[b + 2] == 1) {
                        lq7Var.d(i8);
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
            ik5Var.a(i5, i6, bArr);
        }
        if (lq7Var != null) {
            lq7Var.a(i5, i6, bArr);
        }
    }

    @Override // cy3
    public final void d() {
        vqd.a(this.g);
        ik5 ik5Var = this.h;
        ik5Var.d = false;
        ik5Var.b = 0;
        ik5Var.c = 0;
        lq7 lq7Var = this.f;
        if (lq7Var != null) {
            lq7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // cy3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // cy3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // cy3
    public final void h(eb4 eb4Var, vgc vgcVar) {
        vgcVar.a();
        vgcVar.b();
        this.a = vgcVar.e;
        vgcVar.b();
        this.b = eb4Var.m0(vgcVar.d, 2);
        n8a n8aVar = this.c;
        if (n8aVar != null) {
            n8aVar.b(eb4Var, vgcVar);
        }
    }

    @Override // cy3
    public final void e() {
    }
}
