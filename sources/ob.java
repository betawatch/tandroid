// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ob implements za4 {
    public final int a;
    public final m88 d;
    public final jf1 e;
    public bb4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final pb b = new pb(0, null, "audio/mp4a-latm", true);
    public final m88 c = new m88(2048);
    public int i = -1;
    public long h = -1;

    public ob(int i) {
        this.a = i;
        m88 m88Var = new m88(10);
        this.d = m88Var;
        byte[] bArr = m88Var.a;
        this.e = new jf1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, b31 b31Var) {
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
        long j4 = ((sd3) ab4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            jf1 jf1Var = this.e;
            m88 m88Var = this.d;
            if (!this.j) {
                this.i = -1;
                sd3 sd3Var = (sd3) ab4Var;
                sd3Var.f = 0;
                j = 0;
                if (sd3Var.d == 0) {
                    g(sd3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            sd3 sd3Var2 = (sd3) ab4Var;
                            if (!sd3Var2.d(m88Var.a, i5, 2, true)) {
                                break;
                            }
                            m88Var.N(i5);
                            if (((m88Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!sd3Var2.d(m88Var.a, i5, 4, true)) {
                                    break;
                                }
                                jf1Var.l(14);
                                int f = jf1Var.f(13);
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
                                        throw p88.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        sd3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        m88 m88Var2 = this.c;
                                        int read = ((sd3) ab4Var).read(m88Var2.a, 0, 2048);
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
                sd3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                m88 m88Var22 = this.c;
                int read2 = ((sd3) ab4Var).read(m88Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                pb pbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || pbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = pbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                bb4 bb4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                pbVar = pbVar22;
                                bb4Var.u0(new xv2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                m88Var22.N(0);
                                m88Var22.M(read2);
                                if (!this.k) {
                                    pbVar.u = this.g;
                                    this.k = z3;
                                }
                                pbVar.b(m88Var22);
                                return 0;
                            }
                        }
                        pbVar = pbVar22;
                        this.f.u0(new zd0(-9223372036854775807L));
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
        m88 m88Var222 = this.c;
        int read22 = ((sd3) ab4Var).read(m88Var222.a, 0, 2048);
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
        sd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        m88 m88Var2222 = this.c;
        int read222 = ((sd3) ab4Var).read(m88Var2222.a, 0, 2048);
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
        sd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        m88 m88Var22222 = this.c;
        int read2222 = ((sd3) ab4Var).read(m88Var22222.a, 0, 2048);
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

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        sd3 sd3Var = (sd3) ab4Var;
        int g = g(sd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            m88 m88Var = this.d;
            sd3Var.d(m88Var.a, 0, 2, false);
            m88Var.N(0);
            if ((m88Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                sd3Var.d(m88Var.a, 0, 4, false);
                jf1 jf1Var = this.e;
                jf1Var.l(14);
                int f = jf1Var.f(13);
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

    @Override // za4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
        this.b.h(bb4Var, new ljc(0, 1));
        bb4Var.j0();
    }

    public final int g(sd3 sd3Var) {
        int i = 0;
        while (true) {
            m88 m88Var = this.d;
            sd3Var.d(m88Var.a, 0, 10, false);
            m88Var.N(0);
            if (m88Var.D() != 4801587) {
                break;
            }
            m88Var.O(3);
            int z = m88Var.z();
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

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
