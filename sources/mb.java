// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mb implements wb4 {
    public final int a;
    public final nb b;
    public final z68 c;
    public final z68 d;
    public final of1 e;
    public yb4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public mb(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new nb(0, null, "audio/mp4a-latm", true);
        this.c = new z68(2048);
        this.i = -1;
        this.h = -1L;
        z68 z68Var = new z68(10);
        this.d = z68Var;
        byte[] bArr = z68Var.a;
        this.e = new of1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
        long j;
        int i;
        int i2;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        nb nbVar;
        boolean z3;
        this.f.getClass();
        long j4 = ((sd3) xb4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            of1 of1Var = this.e;
            z68 z68Var = this.d;
            if (!this.j) {
                this.i = -1;
                sd3 sd3Var = (sd3) xb4Var;
                sd3Var.f = 0;
                j = 0;
                if (sd3Var.d == 0) {
                    g(sd3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            sd3 sd3Var2 = (sd3) xb4Var;
                            if (!sd3Var2.i(z68Var.a, i5, 2, true)) {
                                break;
                            }
                            z68Var.N(i5);
                            if (((z68Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!sd3Var2.i(z68Var.a, i5, 4, true)) {
                                    break;
                                }
                                of1Var.l(14);
                                int f = of1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!sd3Var2.a(f - 6, true)) {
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
                                        throw c78.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        sd3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        z68 z68Var2 = this.c;
                                        int read = ((sd3) xb4Var).read(z68Var2.a, 0, 2048);
                                        if (read == i2) {
                                        }
                                        z2 = this.l;
                                        nb nbVar2 = this.b;
                                        if (!z2) {
                                        }
                                        nbVar = nbVar2;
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
                sd3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                z68 z68Var22 = this.c;
                int read2 = ((sd3) xb4Var).read(z68Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                nb nbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || nbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = nbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                yb4 yb4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                nbVar = nbVar22;
                                yb4Var.Z0(new hv2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                z68Var22.N(0);
                                z68Var22.M(read2);
                                if (!this.k) {
                                    nbVar.u = this.g;
                                    this.k = z3;
                                }
                                nbVar.e(z68Var22);
                                return 0;
                            }
                        }
                        nbVar = nbVar22;
                        this.f.Z0(new pe0(-9223372036854775807L));
                        z3 = true;
                        this.l = true;
                        if (z) {
                        }
                    }
                }
                nbVar = nbVar22;
                z3 = true;
                if (z) {
                }
            }
        }
        i2 = -1;
        z68 z68Var222 = this.c;
        int read22 = ((sd3) xb4Var).read(z68Var222.a, 0, 2048);
        if (read22 == i2) {
        }
        z2 = this.l;
        nb nbVar222 = this.b;
        if (!z2) {
        }
        nbVar = nbVar222;
        z3 = true;
        if (z) {
        }
        j = j3;
        sd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        z68 z68Var2222 = this.c;
        int read222 = ((sd3) xb4Var).read(z68Var2222.a, 0, 2048);
        if (read222 == i2) {
        }
        z2 = this.l;
        nb nbVar2222 = this.b;
        if (!z2) {
        }
        nbVar = nbVar2222;
        z3 = true;
        if (z) {
        }
        j2 = j;
        j = j2;
        sd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        z68 z68Var22222 = this.c;
        int read2222 = ((sd3) xb4Var).read(z68Var22222.a, 0, 2048);
        if (read2222 == i2) {
        }
        z2 = this.l;
        nb nbVar22222 = this.b;
        if (!z2) {
        }
        nbVar = nbVar22222;
        z3 = true;
        if (z) {
        }
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        sd3 sd3Var = (sd3) xb4Var;
        int g = g(sd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            z68 z68Var = this.d;
            sd3Var.i(z68Var.a, 0, 2, false);
            z68Var.N(0);
            if ((z68Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                sd3Var.i(z68Var.a, 0, 4, false);
                of1 of1Var = this.e;
                of1Var.l(14);
                int f = of1Var.f(13);
                if (f <= 6) {
                    i++;
                    sd3Var.f = 0;
                    sd3Var.a(i, false);
                } else {
                    sd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                sd3Var.f = 0;
                sd3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // wb4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.g();
        this.g = j2;
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        this.f = yb4Var;
        this.b.k(yb4Var, new o1f(0, 1));
        yb4Var.n0();
    }

    public final int g(sd3 sd3Var) {
        int i = 0;
        while (true) {
            z68 z68Var = this.d;
            sd3Var.i(z68Var.a, 0, 10, false);
            z68Var.N(0);
            if (z68Var.D() != 4801587) {
                break;
            }
            z68Var.O(3);
            int z = z68Var.z();
            i += z + 10;
            sd3Var.a(z, false);
        }
        sd3Var.f = 0;
        sd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
