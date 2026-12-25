// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ob implements rf4 {
    public final int a;
    public final pb b;
    public final yd8 c;
    public final yd8 d;
    public final bh1 e;
    public tf4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new yd8(2048);
        this.i = -1;
        this.h = -1L;
        yd8 yd8Var = new yd8(10);
        this.d = yd8Var;
        byte[] bArr = yd8Var.a;
        this.e = new bh1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(sf4 sf4Var, u41 u41Var) {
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
        long j4 = ((vg3) sf4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            bh1 bh1Var = this.e;
            yd8 yd8Var = this.d;
            if (!this.j) {
                this.i = -1;
                vg3 vg3Var = (vg3) sf4Var;
                vg3Var.f = 0;
                j = 0;
                if (vg3Var.d == 0) {
                    g(vg3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            vg3 vg3Var2 = (vg3) sf4Var;
                            if (!vg3Var2.h(yd8Var.a, i5, 2, true)) {
                                break;
                            }
                            yd8Var.N(i5);
                            if (((yd8Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!vg3Var2.h(yd8Var.a, i5, 4, true)) {
                                    break;
                                }
                                bh1Var.l(14);
                                int f = bh1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!vg3Var2.a(f - 6, true)) {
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
                                        throw be8.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        vg3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        yd8 yd8Var2 = this.c;
                                        int read = ((vg3) sf4Var).read(yd8Var2.a, 0, 2048);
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
                vg3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                yd8 yd8Var22 = this.c;
                int read2 = ((vg3) sf4Var).read(yd8Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                pb pbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || pbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = pbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                tf4 tf4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                pbVar = pbVar22;
                                tf4Var.z1(new fy2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                yd8Var22.N(0);
                                yd8Var22.M(read2);
                                if (!this.k) {
                                    pbVar.u = this.g;
                                    this.k = z3;
                                }
                                pbVar.a(yd8Var22);
                                return 0;
                            }
                        }
                        pbVar = pbVar22;
                        this.f.z1(new kf0(-9223372036854775807L));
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
        yd8 yd8Var222 = this.c;
        int read22 = ((vg3) sf4Var).read(yd8Var222.a, 0, 2048);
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
        vg3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        yd8 yd8Var2222 = this.c;
        int read222 = ((vg3) sf4Var).read(yd8Var2222.a, 0, 2048);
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
        vg3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        yd8 yd8Var22222 = this.c;
        int read2222 = ((vg3) sf4Var).read(yd8Var22222.a, 0, 2048);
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

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        vg3 vg3Var = (vg3) sf4Var;
        int g = g(vg3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            yd8 yd8Var = this.d;
            vg3Var.h(yd8Var.a, 0, 2, false);
            yd8Var.N(0);
            if ((yd8Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                vg3Var.h(yd8Var.a, 0, 4, false);
                bh1 bh1Var = this.e;
                bh1Var.l(14);
                int f = bh1Var.f(13);
                if (f <= 6) {
                    i++;
                    vg3Var.f = 0;
                    vg3Var.a(i, false);
                } else {
                    vg3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                vg3Var.f = 0;
                vg3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // rf4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.c();
        this.g = j2;
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        this.f = tf4Var;
        this.b.g(tf4Var, new iqc(0, 1));
        tf4Var.Z();
    }

    public final int g(vg3 vg3Var) {
        int i = 0;
        while (true) {
            yd8 yd8Var = this.d;
            vg3Var.h(yd8Var.a, 0, 10, false);
            yd8Var.N(0);
            if (yd8Var.D() != 4801587) {
                break;
            }
            yd8Var.O(3);
            int z = yd8Var.z();
            i += z + 10;
            vg3Var.a(z, false);
        }
        vg3Var.f = 0;
        vg3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
