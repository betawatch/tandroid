// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ob implements w94 {
    public final int a;
    public final pb b;
    public final h48 c;
    public final h48 d;
    public final af1 e;
    public y94 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new h48(2048);
        this.i = -1;
        this.h = -1L;
        h48 h48Var = new h48(10);
        this.d = h48Var;
        byte[] bArr = h48Var.a;
        this.e = new af1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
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
        long j4 = ((ec3) x94Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            af1 af1Var = this.e;
            h48 h48Var = this.d;
            if (!this.j) {
                this.i = -1;
                ec3 ec3Var = (ec3) x94Var;
                ec3Var.f = 0;
                j = 0;
                if (ec3Var.d == 0) {
                    g(ec3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            ec3 ec3Var2 = (ec3) x94Var;
                            if (!ec3Var2.f(h48Var.a, i5, 2, true)) {
                                break;
                            }
                            h48Var.N(i5);
                            if (((h48Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!ec3Var2.f(h48Var.a, i5, 4, true)) {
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
                                        if (!ec3Var2.a(f - 6, true)) {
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
                                        throw k48.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        ec3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        h48 h48Var2 = this.c;
                                        int read = ((ec3) x94Var).read(h48Var2.a, 0, 2048);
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
                ec3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                h48 h48Var22 = this.c;
                int read2 = ((ec3) x94Var).read(h48Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                pb pbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || pbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = pbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                y94 y94Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                pbVar = pbVar22;
                                y94Var.S1(new tt2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                h48Var22.N(0);
                                h48Var22.M(read2);
                                if (!this.k) {
                                    pbVar.u = this.g;
                                    this.k = z3;
                                }
                                pbVar.c(h48Var22);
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
        h48 h48Var222 = this.c;
        int read22 = ((ec3) x94Var).read(h48Var222.a, 0, 2048);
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
        ec3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        h48 h48Var2222 = this.c;
        int read222 = ((ec3) x94Var).read(h48Var2222.a, 0, 2048);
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
        ec3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        h48 h48Var22222 = this.c;
        int read2222 = ((ec3) x94Var).read(h48Var22222.a, 0, 2048);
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

    @Override // w94
    public final boolean c(x94 x94Var) {
        ec3 ec3Var = (ec3) x94Var;
        int g = g(ec3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            h48 h48Var = this.d;
            ec3Var.f(h48Var.a, 0, 2, false);
            h48Var.N(0);
            if ((h48Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ec3Var.f(h48Var.a, 0, 4, false);
                af1 af1Var = this.e;
                af1Var.l(14);
                int f = af1Var.f(13);
                if (f <= 6) {
                    i++;
                    ec3Var.f = 0;
                    ec3Var.a(i, false);
                } else {
                    ec3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                ec3Var.f = 0;
                ec3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // w94
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.f = y94Var;
        this.b.h(y94Var, new mdf(0, 1));
        y94Var.O0();
    }

    public final int g(ec3 ec3Var) {
        int i = 0;
        while (true) {
            h48 h48Var = this.d;
            ec3Var.f(h48Var.a, 0, 10, false);
            h48Var.N(0);
            if (h48Var.D() != 4801587) {
                break;
            }
            h48Var.O(3);
            int z = h48Var.z();
            i += z + 10;
            ec3Var.a(z, false);
        }
        ec3Var.f = 0;
        ec3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
