// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mb implements xb4 {
    public final int a;
    public final nb b;
    public final r88 c;
    public final r88 d;
    public final pf1 e;
    public zb4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public mb(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new nb(0, null, "audio/mp4a-latm", true);
        this.c = new r88(2048);
        this.i = -1;
        this.h = -1L;
        r88 r88Var = new r88(10);
        this.d = r88Var;
        byte[] bArr = r88Var.a;
        this.e = new pf1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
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
        long j4 = ((td3) yb4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            pf1 pf1Var = this.e;
            r88 r88Var = this.d;
            if (!this.j) {
                this.i = -1;
                td3 td3Var = (td3) yb4Var;
                td3Var.f = 0;
                j = 0;
                if (td3Var.d == 0) {
                    g(td3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            td3 td3Var2 = (td3) yb4Var;
                            if (!td3Var2.i(r88Var.a, i5, 2, true)) {
                                break;
                            }
                            r88Var.N(i5);
                            if (((r88Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!td3Var2.i(r88Var.a, i5, 4, true)) {
                                    break;
                                }
                                pf1Var.l(14);
                                int f = pf1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!td3Var2.a(f - 6, true)) {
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
                                        throw u88.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        td3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        r88 r88Var2 = this.c;
                                        int read = ((td3) yb4Var).read(r88Var2.a, 0, 2048);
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
                td3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                r88 r88Var22 = this.c;
                int read2 = ((td3) yb4Var).read(r88Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                nb nbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || nbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = nbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                zb4 zb4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                nbVar = nbVar22;
                                zb4Var.h1(new iv2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                r88Var22.N(0);
                                r88Var22.M(read2);
                                if (!this.k) {
                                    nbVar.u = this.g;
                                    this.k = z3;
                                }
                                nbVar.e(r88Var22);
                                return 0;
                            }
                        }
                        nbVar = nbVar22;
                        this.f.h1(new pe0(-9223372036854775807L));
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
        r88 r88Var222 = this.c;
        int read22 = ((td3) yb4Var).read(r88Var222.a, 0, 2048);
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
        td3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        r88 r88Var2222 = this.c;
        int read222 = ((td3) yb4Var).read(r88Var2222.a, 0, 2048);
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
        td3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        r88 r88Var22222 = this.c;
        int read2222 = ((td3) yb4Var).read(r88Var22222.a, 0, 2048);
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

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        td3 td3Var = (td3) yb4Var;
        int g = g(td3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            r88 r88Var = this.d;
            td3Var.i(r88Var.a, 0, 2, false);
            r88Var.N(0);
            if ((r88Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                td3Var.i(r88Var.a, 0, 4, false);
                pf1 pf1Var = this.e;
                pf1Var.l(14);
                int f = pf1Var.f(13);
                if (f <= 6) {
                    i++;
                    td3Var.f = 0;
                    td3Var.a(i, false);
                } else {
                    td3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                td3Var.f = 0;
                td3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // xb4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.g();
        this.g = j2;
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.f = zb4Var;
        this.b.k(zb4Var, new g5f(0, 1));
        zb4Var.z0();
    }

    public final int g(td3 td3Var) {
        int i = 0;
        while (true) {
            r88 r88Var = this.d;
            td3Var.i(r88Var.a, 0, 10, false);
            r88Var.N(0);
            if (r88Var.D() != 4801587) {
                break;
            }
            r88Var.O(3);
            int z = r88Var.z();
            i += z + 10;
            td3Var.a(z, false);
        }
        td3Var.f = 0;
        td3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
