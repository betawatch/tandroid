// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class kb implements k94 {
    public final int a;
    public final n28 d;
    public final ne1 e;
    public m94 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final lb b = new lb(0, null, "audio/mp4a-latm", true);
    public final n28 c = new n28(2048);
    public int i = -1;
    public long h = -1;

    public kb(int i) {
        this.a = i;
        n28 n28Var = new n28(10);
        this.d = n28Var;
        byte[] bArr = n28Var.a;
        this.e = new ne1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(l94 l94Var, h21 h21Var) {
        long j;
        int i;
        int i2;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        lb lbVar;
        boolean z3;
        this.f.getClass();
        long j4 = ((ic3) l94Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            ne1 ne1Var = this.e;
            n28 n28Var = this.d;
            if (!this.j) {
                this.i = -1;
                ic3 ic3Var = (ic3) l94Var;
                ic3Var.f = 0;
                j = 0;
                if (ic3Var.d == 0) {
                    g(ic3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            ic3 ic3Var2 = (ic3) l94Var;
                            if (!ic3Var2.d(n28Var.a, i5, 2, true)) {
                                break;
                            }
                            n28Var.N(i5);
                            if (((n28Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!ic3Var2.d(n28Var.a, i5, 4, true)) {
                                    break;
                                }
                                ne1Var.l(14);
                                int f = ne1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!ic3Var2.a(f - 6, true)) {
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
                                        throw q28.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        ic3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        n28 n28Var2 = this.c;
                                        int read = ((ic3) l94Var).read(n28Var2.a, 0, 2048);
                                        if (read == i2) {
                                        }
                                        z2 = this.l;
                                        lb lbVar2 = this.b;
                                        if (!z2) {
                                        }
                                        lbVar = lbVar2;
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
                ic3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                n28 n28Var22 = this.c;
                int read2 = ((ic3) l94Var).read(n28Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                lb lbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || lbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = lbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                m94 m94Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                lbVar = lbVar22;
                                m94Var.f0(new mu2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                n28Var22.N(0);
                                n28Var22.M(read2);
                                if (!this.k) {
                                    lbVar.u = this.g;
                                    this.k = z3;
                                }
                                lbVar.b(n28Var22);
                                return 0;
                            }
                        }
                        lbVar = lbVar22;
                        this.f.f0(new ad0(-9223372036854775807L));
                        z3 = true;
                        this.l = true;
                        if (z) {
                        }
                    }
                }
                lbVar = lbVar22;
                z3 = true;
                if (z) {
                }
            }
        }
        i2 = -1;
        n28 n28Var222 = this.c;
        int read22 = ((ic3) l94Var).read(n28Var222.a, 0, 2048);
        if (read22 == i2) {
        }
        z2 = this.l;
        lb lbVar222 = this.b;
        if (!z2) {
        }
        lbVar = lbVar222;
        z3 = true;
        if (z) {
        }
        j = j3;
        ic3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        n28 n28Var2222 = this.c;
        int read222 = ((ic3) l94Var).read(n28Var2222.a, 0, 2048);
        if (read222 == i2) {
        }
        z2 = this.l;
        lb lbVar2222 = this.b;
        if (!z2) {
        }
        lbVar = lbVar2222;
        z3 = true;
        if (z) {
        }
        j2 = j;
        j = j2;
        ic3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        n28 n28Var22222 = this.c;
        int read2222 = ((ic3) l94Var).read(n28Var22222.a, 0, 2048);
        if (read2222 == i2) {
        }
        z2 = this.l;
        lb lbVar22222 = this.b;
        if (!z2) {
        }
        lbVar = lbVar22222;
        z3 = true;
        if (z) {
        }
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        ic3 ic3Var = (ic3) l94Var;
        int g = g(ic3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            n28 n28Var = this.d;
            ic3Var.d(n28Var.a, 0, 2, false);
            n28Var.N(0);
            if ((n28Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ic3Var.d(n28Var.a, 0, 4, false);
                ne1 ne1Var = this.e;
                ne1Var.l(14);
                int f = ne1Var.f(13);
                if (f <= 6) {
                    i++;
                    ic3Var.f = 0;
                    ic3Var.a(i, false);
                } else {
                    ic3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                ic3Var.f = 0;
                ic3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // k94
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // k94
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        this.f = m94Var;
        this.b.h(m94Var, new qbc(0, 1));
        m94Var.B();
    }

    public final int g(ic3 ic3Var) {
        int i = 0;
        while (true) {
            n28 n28Var = this.d;
            ic3Var.d(n28Var.a, 0, 10, false);
            n28Var.N(0);
            if (n28Var.D() != 4801587) {
                break;
            }
            n28Var.O(3);
            int z = n28Var.z();
            i += z + 10;
            ic3Var.a(z, false);
        }
        ic3Var.f = 0;
        ic3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
