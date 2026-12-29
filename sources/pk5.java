// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pk5 implements zy3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public e0f b;
    public final r9a c;
    public final String d;
    public final r88 e;
    public final zr7 f;
    public final boolean[] g = new boolean[4];
    public final ok5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public pk5(r9a r9aVar, String str) {
        this.c = r9aVar;
        this.d = str;
        ok5 ok5Var = new ok5();
        ok5Var.a = new byte[128];
        this.h = ok5Var;
        if (r9aVar != null) {
            this.f = new zr7(ex7.H2);
            this.e = new r88();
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
    @Override // zy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(r88 r88Var) {
        ok5 ok5Var;
        zr7 zr7Var;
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
        int i5 = r88Var.b;
        int i6 = r88Var.c;
        byte[] bArr = r88Var.a;
        this.i += r88Var.a();
        this.b.e(r88Var.a(), r88Var);
        while (true) {
            int b = thg.b(bArr, i5, i6, this.g);
            ok5Var = this.h;
            zr7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = r88Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    ok5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (ok5Var.d) {
                    int i11 = ok5Var.b - i10;
                    ok5Var.b = i11;
                    if (ok5Var.c == 0 && i8 == 181) {
                        ok5Var.c = i11;
                        i = i6;
                    } else {
                        ok5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(ok5Var.a, ok5Var.b);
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
                            dt4 dt4Var = new dt4();
                            dt4Var.a = str;
                            dt4Var.r = xn7.n(this.d);
                            dt4Var.s = xn7.n("video/mpeg2");
                            dt4Var.z = i13;
                            dt4Var.A = i14;
                            dt4Var.H = f2;
                            dt4Var.v = Collections.singletonList(copyOf);
                            et4 et4Var = new et4(dt4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[ok5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(et4Var, Long.valueOf(j4));
                            this.b.g((et4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * ex7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        dt4 dt4Var2 = new dt4();
                        dt4Var2.a = str;
                        dt4Var2.r = xn7.n(this.d);
                        dt4Var2.s = xn7.n("video/mpeg2");
                        dt4Var2.z = i13;
                        dt4Var2.A = i14;
                        dt4Var2.H = f2;
                        dt4Var2.v = Collections.singletonList(copyOf);
                        et4 et4Var2 = new et4(dt4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(et4Var2, Long.valueOf(j4));
                        this.b.g((et4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        ok5Var.d = true;
                    }
                }
                ok5Var.a(0, 3, ok5.e);
            }
            if (zr7Var != null) {
                if (i9 > 0) {
                    zr7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (zr7Var.b(i2)) {
                    int m = thg.m(zr7Var.e, zr7Var.d);
                    String str2 = lbf.a;
                    byte[] bArr2 = zr7Var.d;
                    r88 r88Var2 = this.e;
                    r88Var2.L(m, bArr2);
                    this.c.a(this.o, r88Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (r88Var.a[b + 2] == 1) {
                        zr7Var.d(i8);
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
            ok5Var.a(i5, i6, bArr);
        }
        if (zr7Var != null) {
            zr7Var.a(i5, i6, bArr);
        }
    }

    @Override // zy3
    public final void g() {
        thg.a(this.g);
        ok5 ok5Var = this.h;
        ok5Var.d = false;
        ok5Var.b = 0;
        ok5Var.c = 0;
        zr7 zr7Var = this.f;
        if (zr7Var != null) {
            zr7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // zy3
    public final void i() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // zy3
    public final void j(int i, long j) {
        this.m = j;
    }

    @Override // zy3
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.a = g5fVar.e;
        g5fVar.b();
        this.b = zb4Var.Z0(g5fVar.d, 2);
        r9a r9aVar = this.c;
        if (r9aVar != null) {
            r9aVar.b(zb4Var, g5fVar);
        }
    }

    @Override // zy3
    public final void h() {
    }
}
