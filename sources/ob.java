// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ob implements tf4 {
    public final int a;
    public final pb b;
    public final ye8 c;
    public final ye8 d;
    public final dh1 e;
    public vf4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new ye8(2048);
        this.i = -1;
        this.h = -1L;
        ye8 ye8Var = new ye8(10);
        this.d = ye8Var;
        byte[] bArr = ye8Var.a;
        this.e = new dh1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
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
        long j4 = ((xg3) uf4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            dh1 dh1Var = this.e;
            ye8 ye8Var = this.d;
            if (!this.j) {
                this.i = -1;
                xg3 xg3Var = (xg3) uf4Var;
                xg3Var.f = 0;
                j = 0;
                if (xg3Var.d == 0) {
                    g(xg3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            xg3 xg3Var2 = (xg3) uf4Var;
                            if (!xg3Var2.h(ye8Var.a, i5, 2, true)) {
                                break;
                            }
                            ye8Var.N(i5);
                            if (((ye8Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!xg3Var2.h(ye8Var.a, i5, 4, true)) {
                                    break;
                                }
                                dh1Var.l(14);
                                int f = dh1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!xg3Var2.a(f - 6, true)) {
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
                                        throw bf8.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        xg3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        ye8 ye8Var2 = this.c;
                                        int read = ((xg3) uf4Var).read(ye8Var2.a, 0, 2048);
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
                xg3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                ye8 ye8Var22 = this.c;
                int read2 = ((xg3) uf4Var).read(ye8Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                pb pbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || pbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = pbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                vf4 vf4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                pbVar = pbVar22;
                                vf4Var.A1(new hy2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                ye8Var22.N(0);
                                ye8Var22.M(read2);
                                if (!this.k) {
                                    pbVar.u = this.g;
                                    this.k = z3;
                                }
                                pbVar.a(ye8Var22);
                                return 0;
                            }
                        }
                        pbVar = pbVar22;
                        this.f.A1(new kf0(-9223372036854775807L));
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
        ye8 ye8Var222 = this.c;
        int read22 = ((xg3) uf4Var).read(ye8Var222.a, 0, 2048);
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
        xg3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        ye8 ye8Var2222 = this.c;
        int read222 = ((xg3) uf4Var).read(ye8Var2222.a, 0, 2048);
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
        xg3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        ye8 ye8Var22222 = this.c;
        int read2222 = ((xg3) uf4Var).read(ye8Var22222.a, 0, 2048);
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

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        xg3 xg3Var = (xg3) uf4Var;
        int g = g(xg3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            ye8 ye8Var = this.d;
            xg3Var.h(ye8Var.a, 0, 2, false);
            ye8Var.N(0);
            if ((ye8Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                xg3Var.h(ye8Var.a, 0, 4, false);
                dh1 dh1Var = this.e;
                dh1Var.l(14);
                int f = dh1Var.f(13);
                if (f <= 6) {
                    i++;
                    xg3Var.f = 0;
                    xg3Var.a(i, false);
                } else {
                    xg3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                xg3Var.f = 0;
                xg3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // tf4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.c();
        this.g = j2;
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.f = vf4Var;
        this.b.g(vf4Var, new rrc(0, 1));
        vf4Var.a0();
    }

    public final int g(xg3 xg3Var) {
        int i = 0;
        while (true) {
            ye8 ye8Var = this.d;
            xg3Var.h(ye8Var.a, 0, 10, false);
            ye8Var.N(0);
            if (ye8Var.D() != 4801587) {
                break;
            }
            ye8Var.O(3);
            int z = ye8Var.z();
            i += z + 10;
            xg3Var.a(z, false);
        }
        xg3Var.f = 0;
        xg3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
