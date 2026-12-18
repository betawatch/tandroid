// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ob implements pe4 {
    public final int a;
    public final pb b;
    public final jd8 c;
    public final jd8 d;
    public final eg1 e;
    public re4 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new jd8(2048);
        this.i = -1;
        this.h = -1L;
        jd8 jd8Var = new jd8(10);
        this.d = jd8Var;
        byte[] bArr = jd8Var.a;
        this.e = new eg1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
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
        long j4 = ((tf3) qe4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            eg1 eg1Var = this.e;
            jd8 jd8Var = this.d;
            if (!this.j) {
                this.i = -1;
                tf3 tf3Var = (tf3) qe4Var;
                tf3Var.f = 0;
                j = 0;
                if (tf3Var.d == 0) {
                    g(tf3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            tf3 tf3Var2 = (tf3) qe4Var;
                            if (!tf3Var2.l(jd8Var.a, i5, 2, true)) {
                                break;
                            }
                            jd8Var.N(i5);
                            if (((jd8Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!tf3Var2.l(jd8Var.a, i5, 4, true)) {
                                    break;
                                }
                                eg1Var.l(14);
                                int f = eg1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!tf3Var2.a(f - 6, true)) {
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
                                        throw md8.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        tf3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        jd8 jd8Var2 = this.c;
                                        int read = ((tf3) qe4Var).read(jd8Var2.a, 0, 2048);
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
                tf3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                jd8 jd8Var22 = this.c;
                int read2 = ((tf3) qe4Var).read(jd8Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                pb pbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || pbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = pbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                re4 re4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                pbVar = pbVar22;
                                re4Var.S1(new ex2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                jd8Var22.N(0);
                                jd8Var22.M(read2);
                                if (!this.k) {
                                    pbVar.u = this.g;
                                    this.k = z3;
                                }
                                pbVar.b(jd8Var22);
                                return 0;
                            }
                        }
                        pbVar = pbVar22;
                        this.f.S1(new ke0(-9223372036854775807L));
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
        jd8 jd8Var222 = this.c;
        int read22 = ((tf3) qe4Var).read(jd8Var222.a, 0, 2048);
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
        tf3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        jd8 jd8Var2222 = this.c;
        int read222 = ((tf3) qe4Var).read(jd8Var2222.a, 0, 2048);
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
        tf3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        jd8 jd8Var22222 = this.c;
        int read2222 = ((tf3) qe4Var).read(jd8Var22222.a, 0, 2048);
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

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        tf3 tf3Var = (tf3) qe4Var;
        int g = g(tf3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            jd8 jd8Var = this.d;
            tf3Var.l(jd8Var.a, 0, 2, false);
            jd8Var.N(0);
            if ((jd8Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                tf3Var.l(jd8Var.a, 0, 4, false);
                eg1 eg1Var = this.e;
                eg1Var.l(14);
                int f = eg1Var.f(13);
                if (f <= 6) {
                    i++;
                    tf3Var.f = 0;
                    tf3Var.a(i, false);
                } else {
                    tf3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                tf3Var.f = 0;
                tf3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // pe4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.f = re4Var;
        this.b.h(re4Var, new mpc(0, 1));
        re4Var.E0();
    }

    public final int g(tf3 tf3Var) {
        int i = 0;
        while (true) {
            jd8 jd8Var = this.d;
            tf3Var.l(jd8Var.a, 0, 10, false);
            jd8Var.N(0);
            if (jd8Var.D() != 4801587) {
                break;
            }
            jd8Var.O(3);
            int z = jd8Var.z();
            i += z + 10;
            tf3Var.a(z, false);
        }
        tf3Var.f = 0;
        tf3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
