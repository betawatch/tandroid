// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lb implements p84 {
    public final int a;
    public final i18 d;
    public final ae1 e;
    public r84 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final mb b = new mb(0, null, "audio/mp4a-latm", true);
    public final i18 c = new i18(2048);
    public int i = -1;
    public long h = -1;

    public lb(int i) {
        this.a = i;
        i18 i18Var = new i18(10);
        this.d = i18Var;
        byte[] bArr = i18Var.a;
        this.e = new ae1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(q84 q84Var, w11 w11Var) {
        long j;
        int i;
        int i2;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        mb mbVar;
        boolean z3;
        this.f.getClass();
        long j4 = ((ob3) q84Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            ae1 ae1Var = this.e;
            i18 i18Var = this.d;
            if (!this.j) {
                this.i = -1;
                ob3 ob3Var = (ob3) q84Var;
                ob3Var.f = 0;
                j = 0;
                if (ob3Var.d == 0) {
                    g(ob3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            ob3 ob3Var2 = (ob3) q84Var;
                            if (!ob3Var2.d(i18Var.a, i5, 2, true)) {
                                break;
                            }
                            i18Var.N(i5);
                            if (((i18Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!ob3Var2.d(i18Var.a, i5, 4, true)) {
                                    break;
                                }
                                ae1Var.l(14);
                                int f = ae1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!ob3Var2.a(f - 6, true)) {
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
                                        throw l18.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        ob3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        i18 i18Var2 = this.c;
                                        int read = ((ob3) q84Var).read(i18Var2.a, 0, 2048);
                                        if (read == i2) {
                                        }
                                        z2 = this.l;
                                        mb mbVar2 = this.b;
                                        if (!z2) {
                                        }
                                        mbVar = mbVar2;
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
                ob3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                i18 i18Var22 = this.c;
                int read2 = ((ob3) q84Var).read(i18Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                mb mbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || mbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = mbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                r84 r84Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                mbVar = mbVar22;
                                r84Var.m0(new st2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                i18Var22.N(0);
                                i18Var22.M(read2);
                                if (!this.k) {
                                    mbVar.u = this.g;
                                    this.k = z3;
                                }
                                mbVar.b(i18Var22);
                                return 0;
                            }
                        }
                        mbVar = mbVar22;
                        this.f.m0(new qc0(-9223372036854775807L));
                        z3 = true;
                        this.l = true;
                        if (z) {
                        }
                    }
                }
                mbVar = mbVar22;
                z3 = true;
                if (z) {
                }
            }
        }
        i2 = -1;
        i18 i18Var222 = this.c;
        int read22 = ((ob3) q84Var).read(i18Var222.a, 0, 2048);
        if (read22 == i2) {
        }
        z2 = this.l;
        mb mbVar222 = this.b;
        if (!z2) {
        }
        mbVar = mbVar222;
        z3 = true;
        if (z) {
        }
        j = j3;
        ob3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        i18 i18Var2222 = this.c;
        int read222 = ((ob3) q84Var).read(i18Var2222.a, 0, 2048);
        if (read222 == i2) {
        }
        z2 = this.l;
        mb mbVar2222 = this.b;
        if (!z2) {
        }
        mbVar = mbVar2222;
        z3 = true;
        if (z) {
        }
        j2 = j;
        j = j2;
        ob3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        i18 i18Var22222 = this.c;
        int read2222 = ((ob3) q84Var).read(i18Var22222.a, 0, 2048);
        if (read2222 == i2) {
        }
        z2 = this.l;
        mb mbVar22222 = this.b;
        if (!z2) {
        }
        mbVar = mbVar22222;
        z3 = true;
        if (z) {
        }
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        ob3 ob3Var = (ob3) q84Var;
        int g = g(ob3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            i18 i18Var = this.d;
            ob3Var.d(i18Var.a, 0, 2, false);
            i18Var.N(0);
            if ((i18Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ob3Var.d(i18Var.a, 0, 4, false);
                ae1 ae1Var = this.e;
                ae1Var.l(14);
                int f = ae1Var.f(13);
                if (f <= 6) {
                    i++;
                    ob3Var.f = 0;
                    ob3Var.a(i, false);
                } else {
                    ob3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                ob3Var.f = 0;
                ob3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // p84
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.f = r84Var;
        this.b.h(r84Var, new iac(0, 1));
        r84Var.C();
    }

    public final int g(ob3 ob3Var) {
        int i = 0;
        while (true) {
            i18 i18Var = this.d;
            ob3Var.d(i18Var.a, 0, 10, false);
            i18Var.N(0);
            if (i18Var.D() != 4801587) {
                break;
            }
            i18Var.O(3);
            int z = i18Var.z();
            i += z + 10;
            ob3Var.a(z, false);
        }
        ob3Var.f = 0;
        ob3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
