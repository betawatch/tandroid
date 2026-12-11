// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nb implements la4 {
    public final int a;
    public final o58 d;
    public final jf1 e;
    public na4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final ob b = new ob(0, null, "audio/mp4a-latm", true);
    public final o58 c = new o58(2048);
    public int i = -1;
    public long h = -1;

    public nb(int i) {
        this.a = i;
        o58 o58Var = new o58(10);
        this.d = o58Var;
        byte[] bArr = o58Var.a;
        this.e = new jf1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ma4 ma4Var, e31 e31Var) {
        long j;
        int i;
        int i2;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        ob obVar;
        boolean z3;
        this.f.getClass();
        long j4 = ((kd3) ma4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            jf1 jf1Var = this.e;
            o58 o58Var = this.d;
            if (!this.j) {
                this.i = -1;
                kd3 kd3Var = (kd3) ma4Var;
                kd3Var.f = 0;
                j = 0;
                if (kd3Var.d == 0) {
                    g(kd3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            kd3 kd3Var2 = (kd3) ma4Var;
                            if (!kd3Var2.d(o58Var.a, i5, 2, true)) {
                                break;
                            }
                            o58Var.N(i5);
                            if (((o58Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!kd3Var2.d(o58Var.a, i5, 4, true)) {
                                    break;
                                }
                                jf1Var.l(14);
                                int f = jf1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!kd3Var2.a(f - 6, true)) {
                                            break;
                                        }
                                        j = j3;
                                        i5 = 0;
                                    } catch (EOFException unused) {
                                    }
                                } else {
                                    j2 = j;
                                    try {
                                        this.j = true;
                                        throw r58.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        kd3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        o58 o58Var2 = this.c;
                                        int read = ((kd3) ma4Var).read(o58Var2.a, 0, 2048);
                                        if (read == i2) {
                                        }
                                        z2 = this.l;
                                        ob obVar2 = this.b;
                                        if (!z2) {
                                        }
                                        obVar = obVar2;
                                        z3 = true;
                                        if (z) {
                                        }
                                    }
                                }
                            } else {
                                i = i5;
                                break;
                            }
                        } catch (EOFException unused3) {
                        }
                    } catch (EOFException unused4) {
                    }
                }
                kd3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                o58 o58Var22 = this.c;
                int read2 = ((kd3) ma4Var).read(o58Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                ob obVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || obVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = obVar22.s;
                            if (j5 != -9223372036854775807L) {
                                na4 na4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                obVar = obVar22;
                                na4Var.Q0(new nv2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                o58Var22.N(0);
                                o58Var22.M(read2);
                                if (!this.k) {
                                    obVar.u = this.g;
                                    this.k = z3;
                                }
                                obVar.b(o58Var22);
                                return 0;
                            }
                        }
                        obVar = obVar22;
                        this.f.Q0(new yd0(-9223372036854775807L));
                        z3 = true;
                        this.l = true;
                        if (z) {
                        }
                    }
                }
                obVar = obVar22;
                z3 = true;
                if (z) {
                }
            }
        }
        i2 = -1;
        o58 o58Var222 = this.c;
        int read22 = ((kd3) ma4Var).read(o58Var222.a, 0, 2048);
        if (read22 == i2) {
        }
        z2 = this.l;
        ob obVar222 = this.b;
        if (!z2) {
        }
        obVar = obVar222;
        z3 = true;
        if (z) {
        }
        j = j3;
        kd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        o58 o58Var2222 = this.c;
        int read222 = ((kd3) ma4Var).read(o58Var2222.a, 0, 2048);
        if (read222 == i2) {
        }
        z2 = this.l;
        ob obVar2222 = this.b;
        if (!z2) {
        }
        obVar = obVar2222;
        z3 = true;
        if (z) {
        }
        j2 = j;
        j = j2;
        kd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        o58 o58Var22222 = this.c;
        int read2222 = ((kd3) ma4Var).read(o58Var22222.a, 0, 2048);
        if (read2222 == i2) {
        }
        z2 = this.l;
        ob obVar22222 = this.b;
        if (!z2) {
        }
        obVar = obVar22222;
        z3 = true;
        if (z) {
        }
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        kd3 kd3Var = (kd3) ma4Var;
        int g = g(kd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            o58 o58Var = this.d;
            kd3Var.d(o58Var.a, 0, 2, false);
            o58Var.N(0);
            if ((o58Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                kd3Var.d(o58Var.a, 0, 4, false);
                jf1 jf1Var = this.e;
                jf1Var.l(14);
                int f = jf1Var.f(13);
                if (f <= 6) {
                    i++;
                    kd3Var.f = 0;
                    kd3Var.a(i, false);
                } else {
                    kd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                kd3Var.f = 0;
                kd3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // la4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.f = na4Var;
        this.b.h(na4Var, new tec(0, 1));
        na4Var.B();
    }

    public final int g(kd3 kd3Var) {
        int i = 0;
        while (true) {
            o58 o58Var = this.d;
            kd3Var.d(o58Var.a, 0, 10, false);
            o58Var.N(0);
            if (o58Var.D() != 4801587) {
                break;
            }
            o58Var.O(3);
            int z = o58Var.z();
            i += z + 10;
            kd3Var.a(z, false);
        }
        kd3Var.f = 0;
        kd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
