// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class lb implements fa4 {
    public final int a;
    public final d38 d;
    public final af1 e;
    public ha4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final mb b = new mb(0, null, "audio/mp4a-latm", true);
    public final d38 c = new d38(2048);
    public int i = -1;
    public long h = -1;

    public lb(int i) {
        this.a = i;
        d38 d38Var = new d38(10);
        this.d = d38Var;
        byte[] bArr = d38Var.a;
        this.e = new af1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, u21 u21Var) {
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
        long j4 = ((cd3) ga4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            af1 af1Var = this.e;
            d38 d38Var = this.d;
            if (!this.j) {
                this.i = -1;
                cd3 cd3Var = (cd3) ga4Var;
                cd3Var.f = 0;
                j = 0;
                if (cd3Var.d == 0) {
                    g(cd3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            cd3 cd3Var2 = (cd3) ga4Var;
                            if (!cd3Var2.d(d38Var.a, i5, 2, true)) {
                                break;
                            }
                            d38Var.N(i5);
                            if (((d38Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!cd3Var2.d(d38Var.a, i5, 4, true)) {
                                    break;
                                }
                                af1Var.l(14);
                                int f = af1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!cd3Var2.a(f - 6, true)) {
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
                                        throw g38.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        cd3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        d38 d38Var2 = this.c;
                                        int read = ((cd3) ga4Var).read(d38Var2.a, 0, 2048);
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
                cd3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                d38 d38Var22 = this.c;
                int read2 = ((cd3) ga4Var).read(d38Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                mb mbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || mbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = mbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                ha4 ha4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                mbVar = mbVar22;
                                ha4Var.m0(new gv2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                d38Var22.N(0);
                                d38Var22.M(read2);
                                if (!this.k) {
                                    mbVar.u = this.g;
                                    this.k = z3;
                                }
                                mbVar.b(d38Var22);
                                return 0;
                            }
                        }
                        mbVar = mbVar22;
                        this.f.m0(new od0(-9223372036854775807L));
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
        d38 d38Var222 = this.c;
        int read22 = ((cd3) ga4Var).read(d38Var222.a, 0, 2048);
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
        cd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        d38 d38Var2222 = this.c;
        int read222 = ((cd3) ga4Var).read(d38Var2222.a, 0, 2048);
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
        cd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        d38 d38Var22222 = this.c;
        int read2222 = ((cd3) ga4Var).read(d38Var22222.a, 0, 2048);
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

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        cd3 cd3Var = (cd3) ga4Var;
        int g = g(cd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            d38 d38Var = this.d;
            cd3Var.d(d38Var.a, 0, 2, false);
            d38Var.N(0);
            if ((d38Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                cd3Var.d(d38Var.a, 0, 4, false);
                af1 af1Var = this.e;
                af1Var.l(14);
                int f = af1Var.f(13);
                if (f <= 6) {
                    i++;
                    cd3Var.f = 0;
                    cd3Var.a(i, false);
                } else {
                    cd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                cd3Var.f = 0;
                cd3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // fa4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.f = ha4Var;
        this.b.h(ha4Var, new jcc(0, 1));
        ha4Var.B();
    }

    public final int g(cd3 cd3Var) {
        int i = 0;
        while (true) {
            d38 d38Var = this.d;
            cd3Var.d(d38Var.a, 0, 10, false);
            d38Var.N(0);
            if (d38Var.D() != 4801587) {
                break;
            }
            d38Var.O(3);
            int z = d38Var.z();
            i += z + 10;
            cd3Var.a(z, false);
        }
        cd3Var.f = 0;
        cd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
