// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lb implements ea4 {
    public final int a;
    public final l48 d;
    public final af1 e;
    public ga4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final mb b = new mb(0, null, "audio/mp4a-latm", true);
    public final l48 c = new l48(2048);
    public int i = -1;
    public long h = -1;

    public lb(int i) {
        this.a = i;
        l48 l48Var = new l48(10);
        this.d = l48Var;
        byte[] bArr = l48Var.a;
        this.e = new af1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, u21 u21Var) {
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
        long j4 = ((bd3) fa4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            af1 af1Var = this.e;
            l48 l48Var = this.d;
            if (!this.j) {
                this.i = -1;
                bd3 bd3Var = (bd3) fa4Var;
                bd3Var.f = 0;
                j = 0;
                if (bd3Var.d == 0) {
                    g(bd3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            bd3 bd3Var2 = (bd3) fa4Var;
                            if (!bd3Var2.d(l48Var.a, i5, 2, true)) {
                                break;
                            }
                            l48Var.N(i5);
                            if (((l48Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!bd3Var2.d(l48Var.a, i5, 4, true)) {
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
                                        if (!bd3Var2.a(f - 6, true)) {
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
                                        throw o48.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        bd3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        l48 l48Var2 = this.c;
                                        int read = ((bd3) fa4Var).read(l48Var2.a, 0, 2048);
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
                bd3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                l48 l48Var22 = this.c;
                int read2 = ((bd3) fa4Var).read(l48Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                mb mbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || mbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = mbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                ga4 ga4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                mbVar = mbVar22;
                                ga4Var.m0(new fv2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                l48Var22.N(0);
                                l48Var22.M(read2);
                                if (!this.k) {
                                    mbVar.u = this.g;
                                    this.k = z3;
                                }
                                mbVar.b(l48Var22);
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
        l48 l48Var222 = this.c;
        int read22 = ((bd3) fa4Var).read(l48Var222.a, 0, 2048);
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
        bd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        l48 l48Var2222 = this.c;
        int read222 = ((bd3) fa4Var).read(l48Var2222.a, 0, 2048);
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
        bd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        l48 l48Var22222 = this.c;
        int read2222 = ((bd3) fa4Var).read(l48Var22222.a, 0, 2048);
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

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var = (bd3) fa4Var;
        int g = g(bd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            l48 l48Var = this.d;
            bd3Var.d(l48Var.a, 0, 2, false);
            l48Var.N(0);
            if ((l48Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                bd3Var.d(l48Var.a, 0, 4, false);
                af1 af1Var = this.e;
                af1Var.l(14);
                int f = af1Var.f(13);
                if (f <= 6) {
                    i++;
                    bd3Var.f = 0;
                    bd3Var.a(i, false);
                } else {
                    bd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                bd3Var.f = 0;
                bd3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // ea4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
        this.b.h(ga4Var, new ydc(0, 1));
        ga4Var.B();
    }

    public final int g(bd3 bd3Var) {
        int i = 0;
        while (true) {
            l48 l48Var = this.d;
            bd3Var.d(l48Var.a, 0, 10, false);
            l48Var.N(0);
            if (l48Var.D() != 4801587) {
                break;
            }
            l48Var.O(3);
            int z = l48Var.z();
            i += z + 10;
            bd3Var.a(z, false);
        }
        bd3Var.f = 0;
        bd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
