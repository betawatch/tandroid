// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ob implements ma4 {
    public final int a;
    public final z58 d;
    public final kf1 e;
    public oa4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final pb b = new pb(0, null, "audio/mp4a-latm", true);
    public final z58 c = new z58(2048);
    public int i = -1;
    public long h = -1;

    public ob(int i) {
        this.a = i;
        z58 z58Var = new z58(10);
        this.d = z58Var;
        byte[] bArr = z58Var.a;
        this.e = new kf1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(na4 na4Var, e31 e31Var) {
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
        long j4 = ((md3) na4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            kf1 kf1Var = this.e;
            z58 z58Var = this.d;
            if (!this.j) {
                this.i = -1;
                md3 md3Var = (md3) na4Var;
                md3Var.f = 0;
                j = 0;
                if (md3Var.d == 0) {
                    g(md3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            md3 md3Var2 = (md3) na4Var;
                            if (!md3Var2.d(z58Var.a, i5, 2, true)) {
                                break;
                            }
                            z58Var.N(i5);
                            if (((z58Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!md3Var2.d(z58Var.a, i5, 4, true)) {
                                    break;
                                }
                                kf1Var.l(14);
                                int f = kf1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!md3Var2.a(f - 6, true)) {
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
                                        throw c68.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        md3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        z58 z58Var2 = this.c;
                                        int read = ((md3) na4Var).read(z58Var2.a, 0, 2048);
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
                md3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                z58 z58Var22 = this.c;
                int read2 = ((md3) na4Var).read(z58Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                pb pbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || pbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = pbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                oa4 oa4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                pbVar = pbVar22;
                                oa4Var.x0(new pv2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                z58Var22.N(0);
                                z58Var22.M(read2);
                                if (!this.k) {
                                    pbVar.u = this.g;
                                    this.k = z3;
                                }
                                pbVar.b(z58Var22);
                                return 0;
                            }
                        }
                        pbVar = pbVar22;
                        this.f.x0(new yd0(-9223372036854775807L));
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
        z58 z58Var222 = this.c;
        int read22 = ((md3) na4Var).read(z58Var222.a, 0, 2048);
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
        md3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        z58 z58Var2222 = this.c;
        int read222 = ((md3) na4Var).read(z58Var2222.a, 0, 2048);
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
        md3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        z58 z58Var22222 = this.c;
        int read2222 = ((md3) na4Var).read(z58Var22222.a, 0, 2048);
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

    @Override // ma4
    public final boolean c(na4 na4Var) {
        md3 md3Var = (md3) na4Var;
        int g = g(md3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            z58 z58Var = this.d;
            md3Var.d(z58Var.a, 0, 2, false);
            z58Var.N(0);
            if ((z58Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                md3Var.d(z58Var.a, 0, 4, false);
                kf1 kf1Var = this.e;
                kf1Var.l(14);
                int f = kf1Var.f(13);
                if (f <= 6) {
                    i++;
                    md3Var.f = 0;
                    md3Var.a(i, false);
                } else {
                    md3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                md3Var.f = 0;
                md3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // ma4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.f = oa4Var;
        this.b.h(oa4Var, new yec(0, 1));
        oa4Var.A();
    }

    public final int g(md3 md3Var) {
        int i = 0;
        while (true) {
            z58 z58Var = this.d;
            md3Var.d(z58Var.a, 0, 10, false);
            z58Var.N(0);
            if (z58Var.D() != 4801587) {
                break;
            }
            z58Var.O(3);
            int z = z58Var.z();
            i += z + 10;
            md3Var.a(z, false);
        }
        md3Var.f = 0;
        md3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
