// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rf5 implements wv3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public p8f b;
    public final gz9 c;
    public final String d;
    public final r18 e;
    public final fl7 f;
    public final boolean[] g = new boolean[4];
    public final qf5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public rf5(gz9 gz9Var, String str) {
        this.c = gz9Var;
        this.d = str;
        qf5 qf5Var = new qf5();
        qf5Var.a = new byte[128];
        this.h = qf5Var;
        if (gz9Var != null) {
            this.f = new fl7(jq7.H2);
            this.e = new r18();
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
    @Override // wv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(r18 r18Var) {
        qf5 qf5Var;
        fl7 fl7Var;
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
        int i5 = r18Var.b;
        int i6 = r18Var.c;
        byte[] bArr = r18Var.a;
        this.i += r18Var.a();
        this.b.e(r18Var.a(), r18Var);
        while (true) {
            int b = dpg.b(bArr, i5, i6, this.g);
            qf5Var = this.h;
            fl7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = r18Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    qf5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (qf5Var.d) {
                    int i11 = qf5Var.b - i10;
                    qf5Var.b = i11;
                    if (qf5Var.c == 0 && i8 == 181) {
                        qf5Var.c = i11;
                        i = i6;
                    } else {
                        qf5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(qf5Var.a, qf5Var.b);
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
                            vo4 vo4Var = new vo4();
                            vo4Var.a = str;
                            vo4Var.r = ch7.n(this.d);
                            vo4Var.s = ch7.n("video/mpeg2");
                            vo4Var.z = i13;
                            vo4Var.A = i14;
                            vo4Var.H = f2;
                            vo4Var.v = Collections.singletonList(copyOf);
                            wo4 wo4Var = new wo4(vo4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[qf5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(wo4Var, Long.valueOf(j4));
                            this.b.g((wo4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * jq7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        vo4 vo4Var2 = new vo4();
                        vo4Var2.a = str;
                        vo4Var2.r = ch7.n(this.d);
                        vo4Var2.s = ch7.n("video/mpeg2");
                        vo4Var2.z = i13;
                        vo4Var2.A = i14;
                        vo4Var2.H = f2;
                        vo4Var2.v = Collections.singletonList(copyOf);
                        wo4 wo4Var2 = new wo4(vo4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(wo4Var2, Long.valueOf(j4));
                        this.b.g((wo4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        qf5Var.d = true;
                    }
                }
                qf5Var.a(0, 3, qf5.e);
            }
            if (fl7Var != null) {
                if (i9 > 0) {
                    fl7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (fl7Var.b(i2)) {
                    int m = dpg.m(fl7Var.e, fl7Var.d);
                    String str2 = ojf.a;
                    byte[] bArr2 = fl7Var.d;
                    r18 r18Var2 = this.e;
                    r18Var2.L(m, bArr2);
                    this.c.a(this.o, r18Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (r18Var.a[b + 2] == 1) {
                        fl7Var.d(i8);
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
            qf5Var.a(i5, i6, bArr);
        }
        if (fl7Var != null) {
            fl7Var.a(i5, i6, bArr);
        }
    }

    @Override // wv3
    public final void b() {
        dpg.a(this.g);
        qf5 qf5Var = this.h;
        qf5Var.d = false;
        qf5Var.b = 0;
        qf5Var.c = 0;
        fl7 fl7Var = this.f;
        if (fl7Var != null) {
            fl7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // wv3
    public final void d() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // wv3
    public final void e(int i, long j) {
        this.m = j;
    }

    @Override // wv3
    public final void f(g84 g84Var, ldf ldfVar) {
        ldfVar.a();
        ldfVar.b();
        this.a = ldfVar.e;
        ldfVar.b();
        this.b = g84Var.D1(ldfVar.d, 2);
        gz9 gz9Var = this.c;
        if (gz9Var != null) {
            gz9Var.b(g84Var, ldfVar);
        }
    }

    @Override // wv3
    public final void c() {
    }
}
