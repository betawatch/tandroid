// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sf5 implements fw3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public y4c b;
    public final h2a c;
    public final String d;
    public final n08 e;
    public final dm7 f;
    public final boolean[] g = new boolean[4];
    public final rf5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public sf5(h2a h2aVar, String str) {
        this.c = h2aVar;
        this.d = str;
        rf5 rf5Var = new rf5();
        rf5Var.a = new byte[128];
        this.h = rf5Var;
        if (h2aVar != null) {
            this.f = new dm7(op7.H2);
            this.e = new n08();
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
    @Override // fw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(n08 n08Var) {
        rf5 rf5Var;
        dm7 dm7Var;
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
        int i5 = n08Var.b;
        int i6 = n08Var.c;
        byte[] bArr = n08Var.a;
        this.i += n08Var.a();
        this.b.e(n08Var.a(), n08Var);
        while (true) {
            int b = bjd.b(bArr, i5, i6, this.g);
            rf5Var = this.h;
            dm7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = n08Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    rf5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (rf5Var.d) {
                    int i11 = rf5Var.b - i10;
                    rf5Var.b = i11;
                    if (rf5Var.c == 0 && i8 == 181) {
                        rf5Var.c = i11;
                        i = i6;
                    } else {
                        rf5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(rf5Var.a, rf5Var.b);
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
                            mp4 mp4Var = new mp4();
                            mp4Var.a = str;
                            mp4Var.r = hi7.n(this.d);
                            mp4Var.s = hi7.n("video/mpeg2");
                            mp4Var.z = i13;
                            mp4Var.A = i14;
                            mp4Var.H = f2;
                            mp4Var.v = Collections.singletonList(copyOf);
                            np4 np4Var = new np4(mp4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[rf5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(np4Var, Long.valueOf(j4));
                            this.b.g((np4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * 121;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        mp4 mp4Var2 = new mp4();
                        mp4Var2.a = str;
                        mp4Var2.r = hi7.n(this.d);
                        mp4Var2.s = hi7.n("video/mpeg2");
                        mp4Var2.z = i13;
                        mp4Var2.A = i14;
                        mp4Var2.H = f2;
                        mp4Var2.v = Collections.singletonList(copyOf);
                        np4 np4Var2 = new np4(mp4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(np4Var2, Long.valueOf(j4));
                        this.b.g((np4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        rf5Var.d = true;
                    }
                }
                rf5Var.a(0, 3, rf5.e);
            }
            if (dm7Var != null) {
                if (i9 > 0) {
                    dm7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (dm7Var.b(i2)) {
                    int m = bjd.m(dm7Var.e, dm7Var.d);
                    String str2 = ifc.a;
                    byte[] bArr2 = dm7Var.d;
                    n08 n08Var2 = this.e;
                    n08Var2.L(m, bArr2);
                    this.c.a(this.o, n08Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (n08Var.a[b + 2] == 1) {
                        dm7Var.d(i8);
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
            rf5Var.a(i5, i6, bArr);
        }
        if (dm7Var != null) {
            dm7Var.a(i5, i6, bArr);
        }
    }

    @Override // fw3
    public final void d() {
        bjd.a(this.g);
        rf5 rf5Var = this.h;
        rf5Var.d = false;
        rf5Var.b = 0;
        rf5Var.c = 0;
        dm7 dm7Var = this.f;
        if (dm7Var != null) {
            dm7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // fw3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // fw3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // fw3
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.a = m9cVar.e;
        m9cVar.b();
        this.b = j94Var.e0(m9cVar.d, 2);
        h2a h2aVar = this.c;
        if (h2aVar != null) {
            h2aVar.b(j94Var, m9cVar);
        }
    }

    @Override // fw3
    public final void e() {
    }
}
