// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kq5 implements e24 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public vmc b;
    public final yha c;
    public final String d;
    public final ye8 e;
    public final cy7 f;
    public final boolean[] g = new boolean[4];
    public final jq5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public kq5(yha yhaVar, String str) {
        this.c = yhaVar;
        this.d = str;
        jq5 jq5Var = new jq5();
        jq5Var.a = new byte[128];
        this.h = jq5Var;
        if (yhaVar != null) {
            this.f = new cy7(j38.H2);
            this.e = new ye8();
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
    @Override // e24
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ye8 ye8Var) {
        jq5 jq5Var;
        cy7 cy7Var;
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
        int i5 = ye8Var.b;
        int i6 = ye8Var.c;
        byte[] bArr = ye8Var.a;
        this.i += ye8Var.a();
        this.b.e(ye8Var.a(), ye8Var);
        while (true) {
            int b = v3e.b(bArr, i5, i6, this.g);
            jq5Var = this.h;
            cy7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = ye8Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    jq5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (jq5Var.d) {
                    int i11 = jq5Var.b - i10;
                    jq5Var.b = i11;
                    if (jq5Var.c == 0 && i8 == 181) {
                        jq5Var.c = i11;
                        i = i6;
                    } else {
                        jq5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(jq5Var.a, jq5Var.b);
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
                            hx4 hx4Var = new hx4();
                            hx4Var.a = str;
                            hx4Var.r = zt7.n(this.d);
                            hx4Var.s = zt7.n("video/mpeg2");
                            hx4Var.z = i13;
                            hx4Var.A = i14;
                            hx4Var.H = f2;
                            hx4Var.v = Collections.singletonList(copyOf);
                            ix4 ix4Var = new ix4(hx4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[jq5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(ix4Var, Long.valueOf(j4));
                            this.b.g((ix4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * j38.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        hx4 hx4Var2 = new hx4();
                        hx4Var2.a = str;
                        hx4Var2.r = zt7.n(this.d);
                        hx4Var2.s = zt7.n("video/mpeg2");
                        hx4Var2.z = i13;
                        hx4Var2.A = i14;
                        hx4Var2.H = f2;
                        hx4Var2.v = Collections.singletonList(copyOf);
                        ix4 ix4Var2 = new ix4(hx4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(ix4Var2, Long.valueOf(j4));
                        this.b.g((ix4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        jq5Var.d = true;
                    }
                }
                jq5Var.a(0, 3, jq5.e);
            }
            if (cy7Var != null) {
                if (i9 > 0) {
                    cy7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (cy7Var.b(i2)) {
                    int m = v3e.m(cy7Var.e, cy7Var.d);
                    String str2 = ayc.a;
                    byte[] bArr2 = cy7Var.d;
                    ye8 ye8Var2 = this.e;
                    ye8Var2.L(m, bArr2);
                    this.c.a(this.o, ye8Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (ye8Var.a[b + 2] == 1) {
                        cy7Var.d(i8);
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
            jq5Var.a(i5, i6, bArr);
        }
        if (cy7Var != null) {
            cy7Var.a(i5, i6, bArr);
        }
    }

    @Override // e24
    public final void c() {
        v3e.a(this.g);
        jq5 jq5Var = this.h;
        jq5Var.d = false;
        jq5Var.b = 0;
        jq5Var.c = 0;
        cy7 cy7Var = this.f;
        if (cy7Var != null) {
            cy7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // e24
    public final void e() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // e24
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // e24
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.a = rrcVar.e;
        rrcVar.b();
        this.b = vf4Var.n1(rrcVar.d, 2);
        yha yhaVar = this.c;
        if (yhaVar != null) {
            yhaVar.b(vf4Var, rrcVar);
        }
    }

    @Override // e24
    public final void d() {
    }
}
