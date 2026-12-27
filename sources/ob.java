// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ob implements lf4 {
    public final int a;
    public final pb b;
    public final td8 c;
    public final td8 d;
    public final wg1 e;
    public nf4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new td8(2048);
        this.i = -1;
        this.h = -1L;
        td8 td8Var = new td8(10);
        this.d = td8Var;
        byte[] bArr = td8Var.a;
        this.e = new wg1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(mf4 mf4Var, p41 p41Var) {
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
        long j4 = ((og3) mf4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            wg1 wg1Var = this.e;
            td8 td8Var = this.d;
            if (!this.j) {
                this.i = -1;
                og3 og3Var = (og3) mf4Var;
                og3Var.f = 0;
                j = 0;
                if (og3Var.d == 0) {
                    g(og3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            og3 og3Var2 = (og3) mf4Var;
                            if (!og3Var2.e(td8Var.a, i5, 2, true)) {
                                break;
                            }
                            td8Var.N(i5);
                            if (((td8Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!og3Var2.e(td8Var.a, i5, 4, true)) {
                                    break;
                                }
                                wg1Var.l(14);
                                int f = wg1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!og3Var2.a(f - 6, true)) {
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
                                        throw wd8.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        og3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        td8 td8Var2 = this.c;
                                        int read = ((og3) mf4Var).read(td8Var2.a, 0, 2048);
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
                og3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                td8 td8Var22 = this.c;
                int read2 = ((og3) mf4Var).read(td8Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                pb pbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || pbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = pbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                nf4 nf4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                pbVar = pbVar22;
                                nf4Var.E0(new yx2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                td8Var22.N(0);
                                td8Var22.M(read2);
                                if (!this.k) {
                                    pbVar.u = this.g;
                                    this.k = z3;
                                }
                                pbVar.a(td8Var22);
                                return 0;
                            }
                        }
                        pbVar = pbVar22;
                        this.f.E0(new if0(-9223372036854775807L));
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
        td8 td8Var222 = this.c;
        int read22 = ((og3) mf4Var).read(td8Var222.a, 0, 2048);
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
        og3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        td8 td8Var2222 = this.c;
        int read222 = ((og3) mf4Var).read(td8Var2222.a, 0, 2048);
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
        og3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        td8 td8Var22222 = this.c;
        int read2222 = ((og3) mf4Var).read(td8Var22222.a, 0, 2048);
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

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        og3 og3Var = (og3) mf4Var;
        int g = g(og3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            td8 td8Var = this.d;
            og3Var.e(td8Var.a, 0, 2, false);
            td8Var.N(0);
            if ((td8Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                og3Var.e(td8Var.a, 0, 4, false);
                wg1 wg1Var = this.e;
                wg1Var.l(14);
                int f = wg1Var.f(13);
                if (f <= 6) {
                    i++;
                    og3Var.f = 0;
                    og3Var.a(i, false);
                } else {
                    og3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                og3Var.f = 0;
                og3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // lf4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.c();
        this.g = j2;
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.f = nf4Var;
        this.b.g(nf4Var, new j9e(0, 1));
        nf4Var.S();
    }

    public final int g(og3 og3Var) {
        int i = 0;
        while (true) {
            td8 td8Var = this.d;
            og3Var.e(td8Var.a, 0, 10, false);
            td8Var.N(0);
            if (td8Var.D() != 4801587) {
                break;
            }
            td8Var.O(3);
            int z = td8Var.z();
            i += z + 10;
            og3Var.a(z, false);
        }
        og3Var.f = 0;
        og3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
