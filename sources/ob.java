// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ob implements e84 {
    public final int a;
    public final pb b;
    public final r18 c;
    public final r18 d;
    public final ue1 e;
    public g84 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public ob(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new pb(0, null, "audio/mp4a-latm", true);
        this.c = new r18(2048);
        this.i = -1;
        this.h = -1L;
        r18 r18Var = new r18(10);
        this.d = r18Var;
        byte[] bArr = r18Var.a;
        this.e = new ue1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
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
        long j4 = ((ab3) f84Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            ue1 ue1Var = this.e;
            r18 r18Var = this.d;
            if (!this.j) {
                this.i = -1;
                ab3 ab3Var = (ab3) f84Var;
                ab3Var.f = 0;
                j = 0;
                if (ab3Var.d == 0) {
                    g(ab3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            ab3 ab3Var2 = (ab3) f84Var;
                            if (!ab3Var2.j(r18Var.a, i5, 2, true)) {
                                break;
                            }
                            r18Var.N(i5);
                            if (((r18Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!ab3Var2.j(r18Var.a, i5, 4, true)) {
                                    break;
                                }
                                ue1Var.l(14);
                                int f = ue1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!ab3Var2.a(f - 6, true)) {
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
                                        throw u18.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        ab3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        r18 r18Var2 = this.c;
                                        int read = ((ab3) f84Var).read(r18Var2.a, 0, 2048);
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
                ab3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                r18 r18Var22 = this.c;
                int read2 = ((ab3) f84Var).read(r18Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                pb pbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || pbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = pbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                g84 g84Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                pbVar = pbVar22;
                                g84Var.I1(new ws2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                r18Var22.N(0);
                                r18Var22.M(read2);
                                if (!this.k) {
                                    pbVar.u = this.g;
                                    this.k = z3;
                                }
                                pbVar.a(r18Var22);
                                return 0;
                            }
                        }
                        pbVar = pbVar22;
                        this.f.I1(new je0(-9223372036854775807L));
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
        r18 r18Var222 = this.c;
        int read22 = ((ab3) f84Var).read(r18Var222.a, 0, 2048);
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
        ab3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        r18 r18Var2222 = this.c;
        int read222 = ((ab3) f84Var).read(r18Var2222.a, 0, 2048);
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
        ab3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        r18 r18Var22222 = this.c;
        int read2222 = ((ab3) f84Var).read(r18Var22222.a, 0, 2048);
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

    @Override // e84
    public final boolean c(f84 f84Var) {
        ab3 ab3Var = (ab3) f84Var;
        int g = g(ab3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            r18 r18Var = this.d;
            ab3Var.j(r18Var.a, 0, 2, false);
            r18Var.N(0);
            if ((r18Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ab3Var.j(r18Var.a, 0, 4, false);
                ue1 ue1Var = this.e;
                ue1Var.l(14);
                int f = ue1Var.f(13);
                if (f <= 6) {
                    i++;
                    ab3Var.f = 0;
                    ab3Var.a(i, false);
                } else {
                    ab3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                ab3Var.f = 0;
                ab3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // e84
    public final void d(long j, long j2) {
        this.k = false;
        this.b.b();
        this.g = j2;
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.f = g84Var;
        this.b.f(g84Var, new ldf(0, 1));
        g84Var.J0();
    }

    public final int g(ab3 ab3Var) {
        int i = 0;
        while (true) {
            r18 r18Var = this.d;
            ab3Var.j(r18Var.a, 0, 10, false);
            r18Var.N(0);
            if (r18Var.D() != 4801587) {
                break;
            }
            r18Var.O(3);
            int z = r18Var.z();
            i += z + 10;
            ab3Var.a(z, false);
        }
        ab3Var.f = 0;
        ab3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
