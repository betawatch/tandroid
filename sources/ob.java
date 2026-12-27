// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ob implements mf4 {
    public final int a;
    public final pb b;
    public final te8 c;
    public final te8 d;
    public final xg1 e;
    public of4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new te8(2048);
        this.i = -1;
        this.h = -1L;
        te8 te8Var = new te8(10);
        this.d = te8Var;
        byte[] bArr = te8Var.a;
        this.e = new xg1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
        long j;
        int i;
        int i2;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        pb pbVar;
        boolean z3;
        this.f.getClass();
        long j4 = ((pg3) nf4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            xg1 xg1Var = this.e;
            te8 te8Var = this.d;
            if (!this.j) {
                this.i = -1;
                pg3 pg3Var = (pg3) nf4Var;
                pg3Var.f = 0;
                j = 0;
                if (pg3Var.d == 0) {
                    g(pg3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            pg3 pg3Var2 = (pg3) nf4Var;
                            if (!pg3Var2.e(te8Var.a, i5, 2, true)) {
                                break;
                            }
                            te8Var.N(i5);
                            if (((te8Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!pg3Var2.e(te8Var.a, i5, 4, true)) {
                                    break;
                                }
                                xg1Var.l(14);
                                int f = xg1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!pg3Var2.a(f - 6, true)) {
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
                                        throw we8.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        pg3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        te8 te8Var2 = this.c;
                                        int read = ((pg3) nf4Var).read(te8Var2.a, 0, 2048);
                                        if (read == i2) {
                                        }
                                        z2 = this.l;
                                        pb pbVar2 = this.b;
                                        if (!z2) {
                                        }
                                        pbVar = pbVar2;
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
                pg3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                te8 te8Var22 = this.c;
                int read2 = ((pg3) nf4Var).read(te8Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                pb pbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || pbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = pbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                of4 of4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                pbVar = pbVar22;
                                of4Var.F0(new zx2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                te8Var22.N(0);
                                te8Var22.M(read2);
                                if (!this.k) {
                                    pbVar.u = this.g;
                                    this.k = z3;
                                }
                                pbVar.a(te8Var22);
                                return 0;
                            }
                        }
                        pbVar = pbVar22;
                        this.f.F0(new if0(-9223372036854775807L));
                        z3 = true;
                        this.l = true;
                        if (z) {
                        }
                    }
                }
                pbVar = pbVar22;
                z3 = true;
                if (z) {
                }
            }
        }
        i2 = -1;
        te8 te8Var222 = this.c;
        int read22 = ((pg3) nf4Var).read(te8Var222.a, 0, 2048);
        if (read22 == i2) {
        }
        z2 = this.l;
        pb pbVar222 = this.b;
        if (!z2) {
        }
        pbVar = pbVar222;
        z3 = true;
        if (z) {
        }
        j = j3;
        pg3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        te8 te8Var2222 = this.c;
        int read222 = ((pg3) nf4Var).read(te8Var2222.a, 0, 2048);
        if (read222 == i2) {
        }
        z2 = this.l;
        pb pbVar2222 = this.b;
        if (!z2) {
        }
        pbVar = pbVar2222;
        z3 = true;
        if (z) {
        }
        j2 = j;
        j = j2;
        pg3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        te8 te8Var22222 = this.c;
        int read2222 = ((pg3) nf4Var).read(te8Var22222.a, 0, 2048);
        if (read2222 == i2) {
        }
        z2 = this.l;
        pb pbVar22222 = this.b;
        if (!z2) {
        }
        pbVar = pbVar22222;
        z3 = true;
        if (z) {
        }
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        pg3 pg3Var = (pg3) nf4Var;
        int g = g(pg3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            te8 te8Var = this.d;
            pg3Var.e(te8Var.a, 0, 2, false);
            te8Var.N(0);
            if ((te8Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                pg3Var.e(te8Var.a, 0, 4, false);
                xg1 xg1Var = this.e;
                xg1Var.l(14);
                int f = xg1Var.f(13);
                if (f <= 6) {
                    i++;
                    pg3Var.f = 0;
                    pg3Var.a(i, false);
                } else {
                    pg3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                pg3Var.f = 0;
                pg3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // mf4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.c();
        this.g = j2;
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        this.f = of4Var;
        this.b.g(of4Var, new vae(0, 1));
        of4Var.S();
    }

    public final int g(pg3 pg3Var) {
        int i = 0;
        while (true) {
            te8 te8Var = this.d;
            pg3Var.e(te8Var.a, 0, 10, false);
            te8Var.N(0);
            if (te8Var.D() != 4801587) {
                break;
            }
            te8Var.O(3);
            int z = te8Var.z();
            i += z + 10;
            pg3Var.a(z, false);
        }
        pg3Var.f = 0;
        pg3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }
}
