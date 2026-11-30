// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bg5 implements mv3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public v5c b;
    public final g3a c;
    public final String d;
    public final i18 e;
    public final km7 f;
    public final boolean[] g = new boolean[4];
    public final ag5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public bg5(g3a g3aVar, String str) {
        this.c = g3aVar;
        this.d = str;
        ag5 ag5Var = new ag5();
        ag5Var.a = new byte[128];
        this.h = ag5Var;
        if (g3aVar != null) {
            this.f = new km7(lq7.H2);
            this.e = new i18();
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
    @Override // mv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i18 i18Var) {
        ag5 ag5Var;
        km7 km7Var;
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
        int i5 = i18Var.b;
        int i6 = i18Var.c;
        byte[] bArr = i18Var.a;
        this.i += i18Var.a();
        this.b.e(i18Var.a(), i18Var);
        while (true) {
            int b = hkd.b(bArr, i5, i6, this.g);
            ag5Var = this.h;
            km7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = i18Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    ag5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (ag5Var.d) {
                    int i11 = ag5Var.b - i10;
                    ag5Var.b = i11;
                    if (ag5Var.c == 0 && i8 == 181) {
                        ag5Var.c = i11;
                        i = i6;
                    } else {
                        ag5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(ag5Var.a, ag5Var.b);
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
                            mp4Var.r = oi7.n(this.d);
                            mp4Var.s = oi7.n("video/mpeg2");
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
                                byte b3 = copyOf[ag5Var.c + 9];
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
                        mp4Var2.r = oi7.n(this.d);
                        mp4Var2.s = oi7.n("video/mpeg2");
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
                        ag5Var.d = true;
                    }
                }
                ag5Var.a(0, 3, ag5.e);
            }
            if (km7Var != null) {
                if (i9 > 0) {
                    km7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (km7Var.b(i2)) {
                    int m = hkd.m(km7Var.e, km7Var.d);
                    String str2 = egc.a;
                    byte[] bArr2 = km7Var.d;
                    i18 i18Var2 = this.e;
                    i18Var2.L(m, bArr2);
                    this.c.a(this.o, i18Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (i18Var.a[b + 2] == 1) {
                        km7Var.d(i8);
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
            ag5Var.a(i5, i6, bArr);
        }
        if (km7Var != null) {
            km7Var.a(i5, i6, bArr);
        }
    }

    @Override // mv3
    public final void d() {
        hkd.a(this.g);
        ag5 ag5Var = this.h;
        ag5Var.d = false;
        ag5Var.b = 0;
        ag5Var.c = 0;
        km7 km7Var = this.f;
        if (km7Var != null) {
            km7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // mv3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // mv3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // mv3
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.a = iacVar.e;
        iacVar.b();
        this.b = r84Var.e0(iacVar.d, 2);
        g3a g3aVar = this.c;
        if (g3aVar != null) {
            g3aVar.b(r84Var, iacVar);
        }
    }

    @Override // mv3
    public final void e() {
    }
}
