// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lb implements h94 {
    public final int a;
    public final n08 d;
    public final ze1 e;
    public j94 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final mb b = new mb(0, null, "audio/mp4a-latm", true);
    public final n08 c = new n08(2048);
    public int i = -1;
    public long h = -1;

    public lb(int i) {
        this.a = i;
        n08 n08Var = new n08(10);
        this.d = n08Var;
        byte[] bArr = n08Var.a;
        this.e = new ze1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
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
        long j4 = ((kc3) i94Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            ze1 ze1Var = this.e;
            n08 n08Var = this.d;
            if (!this.j) {
                this.i = -1;
                kc3 kc3Var = (kc3) i94Var;
                kc3Var.f = 0;
                j = 0;
                if (kc3Var.d == 0) {
                    g(kc3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            kc3 kc3Var2 = (kc3) i94Var;
                            if (!kc3Var2.d(n08Var.a, i5, 2, true)) {
                                break;
                            }
                            n08Var.N(i5);
                            if (((n08Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!kc3Var2.d(n08Var.a, i5, 4, true)) {
                                    break;
                                }
                                ze1Var.l(14);
                                int f = ze1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!kc3Var2.a(f - 6, true)) {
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
                                        throw q08.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        kc3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        n08 n08Var2 = this.c;
                                        int read = ((kc3) i94Var).read(n08Var2.a, 0, 2048);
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
                kc3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                n08 n08Var22 = this.c;
                int read2 = ((kc3) i94Var).read(n08Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                mb mbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || mbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = mbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                j94 j94Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                mbVar = mbVar22;
                                j94Var.m0(new ou2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                n08Var22.N(0);
                                n08Var22.M(read2);
                                if (!this.k) {
                                    mbVar.u = this.g;
                                    this.k = z3;
                                }
                                mbVar.b(n08Var22);
                                return 0;
                            }
                        }
                        mbVar = mbVar22;
                        this.f.m0(new qd0(-9223372036854775807L));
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
        n08 n08Var222 = this.c;
        int read22 = ((kc3) i94Var).read(n08Var222.a, 0, 2048);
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
        kc3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        n08 n08Var2222 = this.c;
        int read222 = ((kc3) i94Var).read(n08Var2222.a, 0, 2048);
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
        kc3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        n08 n08Var22222 = this.c;
        int read2222 = ((kc3) i94Var).read(n08Var22222.a, 0, 2048);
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

    @Override // h94
    public final boolean c(i94 i94Var) {
        kc3 kc3Var = (kc3) i94Var;
        int g = g(kc3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            n08 n08Var = this.d;
            kc3Var.d(n08Var.a, 0, 2, false);
            n08Var.N(0);
            if ((n08Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                kc3Var.d(n08Var.a, 0, 4, false);
                ze1 ze1Var = this.e;
                ze1Var.l(14);
                int f = ze1Var.f(13);
                if (f <= 6) {
                    i++;
                    kc3Var.f = 0;
                    kc3Var.a(i, false);
                } else {
                    kc3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                kc3Var.f = 0;
                kc3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // h94
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.f = j94Var;
        this.b.h(j94Var, new m9c(0, 1));
        j94Var.B();
    }

    public final int g(kc3 kc3Var) {
        int i = 0;
        while (true) {
            n08 n08Var = this.d;
            kc3Var.d(n08Var.a, 0, 10, false);
            n08Var.N(0);
            if (n08Var.D() != 4801587) {
                break;
            }
            n08Var.O(3);
            int z = n08Var.z();
            i += z + 10;
            kc3Var.a(z, false);
        }
        kc3Var.f = 0;
        kc3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
