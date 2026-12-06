// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nb implements ia4 {
    public final int a;
    public final r48 d;
    public final ef1 e;
    public ka4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final ob b = new ob(0, null, "audio/mp4a-latm", true);
    public final r48 c = new r48(2048);
    public int i = -1;
    public long h = -1;

    public nb(int i) {
        this.a = i;
        r48 r48Var = new r48(10);
        this.d = r48Var;
        byte[] bArr = r48Var.a;
        this.e = new ef1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ja4 ja4Var, z21 z21Var) {
        long j;
        int i;
        int i2;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        ob obVar;
        boolean z3;
        this.f.getClass();
        long j4 = ((hd3) ja4Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            ef1 ef1Var = this.e;
            r48 r48Var = this.d;
            if (!this.j) {
                this.i = -1;
                hd3 hd3Var = (hd3) ja4Var;
                hd3Var.f = 0;
                j = 0;
                if (hd3Var.d == 0) {
                    g(hd3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            hd3 hd3Var2 = (hd3) ja4Var;
                            if (!hd3Var2.d(r48Var.a, i5, 2, true)) {
                                break;
                            }
                            r48Var.N(i5);
                            if (((r48Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!hd3Var2.d(r48Var.a, i5, 4, true)) {
                                    break;
                                }
                                ef1Var.l(14);
                                int f = ef1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!hd3Var2.a(f - 6, true)) {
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
                                        throw u48.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        hd3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        r48 r48Var2 = this.c;
                                        int read = ((hd3) ja4Var).read(r48Var2.a, 0, 2048);
                                        if (read == i2) {
                                        }
                                        z2 = this.l;
                                        ob obVar2 = this.b;
                                        if (!z2) {
                                        }
                                        obVar = obVar2;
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
                hd3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                r48 r48Var22 = this.c;
                int read2 = ((hd3) ja4Var).read(r48Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                ob obVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || obVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = obVar22.s;
                            if (j5 != -9223372036854775807L) {
                                ka4 ka4Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                obVar = obVar22;
                                ka4Var.l0(new jv2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                r48Var22.N(0);
                                r48Var22.M(read2);
                                if (!this.k) {
                                    obVar.u = this.g;
                                    this.k = z3;
                                }
                                obVar.b(r48Var22);
                                return 0;
                            }
                        }
                        obVar = obVar22;
                        this.f.l0(new td0(-9223372036854775807L));
                        z3 = true;
                        this.l = true;
                        if (z) {
                        }
                    }
                }
                obVar = obVar22;
                z3 = true;
                if (z) {
                }
            }
        }
        i2 = -1;
        r48 r48Var222 = this.c;
        int read22 = ((hd3) ja4Var).read(r48Var222.a, 0, 2048);
        if (read22 == i2) {
        }
        z2 = this.l;
        ob obVar222 = this.b;
        if (!z2) {
        }
        obVar = obVar222;
        z3 = true;
        if (z) {
        }
        j = j3;
        hd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        r48 r48Var2222 = this.c;
        int read222 = ((hd3) ja4Var).read(r48Var2222.a, 0, 2048);
        if (read222 == i2) {
        }
        z2 = this.l;
        ob obVar2222 = this.b;
        if (!z2) {
        }
        obVar = obVar2222;
        z3 = true;
        if (z) {
        }
        j2 = j;
        j = j2;
        hd3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        r48 r48Var22222 = this.c;
        int read2222 = ((hd3) ja4Var).read(r48Var22222.a, 0, 2048);
        if (read2222 == i2) {
        }
        z2 = this.l;
        ob obVar22222 = this.b;
        if (!z2) {
        }
        obVar = obVar22222;
        z3 = true;
        if (z) {
        }
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        hd3 hd3Var = (hd3) ja4Var;
        int g = g(hd3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            r48 r48Var = this.d;
            hd3Var.d(r48Var.a, 0, 2, false);
            r48Var.N(0);
            if ((r48Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                hd3Var.d(r48Var.a, 0, 4, false);
                ef1 ef1Var = this.e;
                ef1Var.l(14);
                int f = ef1Var.f(13);
                if (f <= 6) {
                    i++;
                    hd3Var.f = 0;
                    hd3Var.a(i, false);
                } else {
                    hd3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                hd3Var.f = 0;
                hd3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // ia4
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.f = ka4Var;
        this.b.h(ka4Var, new eec(0, 1));
        ka4Var.B();
    }

    public final int g(hd3 hd3Var) {
        int i = 0;
        while (true) {
            r48 r48Var = this.d;
            hd3Var.d(r48Var.a, 0, 10, false);
            r48Var.N(0);
            if (r48Var.D() != 4801587) {
                break;
            }
            r48Var.O(3);
            int z = r48Var.z();
            i += z + 10;
            hd3Var.a(z, false);
        }
        hd3Var.f = 0;
        hd3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
