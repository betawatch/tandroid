// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ob implements cb4 {
    public final int a;
    public final t68 d;
    public final nf1 e;
    public eb4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final pb b = new pb(0, null, "audio/mp4a-latm", true);
    public final t68 c = new t68(2048);
    public int i = -1;
    public long h = -1;

    public ob(int i) {
        this.a = i;
        t68 t68Var = new t68(10);
        this.d = t68Var;
        byte[] bArr = t68Var.a;
        this.e = new nf1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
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
        long j4 = ((yd3) db4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            nf1 nf1Var = this.e;
            t68 t68Var = this.d;
            if (!this.j) {
                this.i = -1;
                yd3 yd3Var = (yd3) db4Var;
                yd3Var.f = 0;
                j = 0;
                if (yd3Var.d == 0) {
                    g(yd3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            yd3 yd3Var2 = (yd3) db4Var;
                            if (!yd3Var2.f(t68Var.a, i5, 2, true)) {
                                break;
                            }
                            t68Var.N(i5);
                            if (((t68Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!yd3Var2.f(t68Var.a, i5, 4, true)) {
                                    break;
                                }
                                nf1Var.l(14);
                                int f = nf1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!yd3Var2.a(f - 6, true)) {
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
                                        throw w68.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        yd3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        t68 t68Var2 = this.c;
                                        int read = ((yd3) db4Var).read(t68Var2.a, 0, 2048);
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
                yd3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                t68 t68Var22 = this.c;
                int read2 = ((yd3) db4Var).read(t68Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                pb pbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || pbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = pbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                eb4 eb4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                pbVar = pbVar22;
                                eb4Var.w0(new zv2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                t68Var22.N(0);
                                t68Var22.M(read2);
                                if (!this.k) {
                                    pbVar.u = this.g;
                                    this.k = z3;
                                }
                                pbVar.b(t68Var22);
                                return 0;
                            }
                        }
                        pbVar = pbVar22;
                        this.f.w0(new zd0(-9223372036854775807L));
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
        t68 t68Var222 = this.c;
        int read22 = ((yd3) db4Var).read(t68Var222.a, 0, 2048);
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
        yd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        t68 t68Var2222 = this.c;
        int read222 = ((yd3) db4Var).read(t68Var2222.a, 0, 2048);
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
        yd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        t68 t68Var22222 = this.c;
        int read2222 = ((yd3) db4Var).read(t68Var22222.a, 0, 2048);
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

    @Override // cb4
    public final boolean c(db4 db4Var) {
        yd3 yd3Var = (yd3) db4Var;
        int g = g(yd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            t68 t68Var = this.d;
            yd3Var.f(t68Var.a, 0, 2, false);
            t68Var.N(0);
            if ((t68Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                yd3Var.f(t68Var.a, 0, 4, false);
                nf1 nf1Var = this.e;
                nf1Var.l(14);
                int f = nf1Var.f(13);
                if (f <= 6) {
                    i++;
                    yd3Var.f = 0;
                    yd3Var.a(i, false);
                } else {
                    yd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                yd3Var.f = 0;
                yd3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // cb4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // cb4
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.f = eb4Var;
        this.b.h(eb4Var, new vgc(0, 1));
        eb4Var.C();
    }

    public final int g(yd3 yd3Var) {
        int i = 0;
        while (true) {
            t68 t68Var = this.d;
            yd3Var.f(t68Var.a, 0, 10, false);
            t68Var.N(0);
            if (t68Var.D() != 4801587) {
                break;
            }
            t68Var.O(3);
            int z = t68Var.z();
            i += z + 10;
            yd3Var.a(z, false);
        }
        yd3Var.f = 0;
        yd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }
}
