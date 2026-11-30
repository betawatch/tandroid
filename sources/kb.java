// default package

import java.io.EOFException;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kb implements n84 {
    public final int a;
    public final b08 d;
    public final be1 e;
    public p84 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final lb b = new lb(0, null, "audio/mp4a-latm", true);
    public final b08 c = new b08(2048);
    public int i = -1;
    public long h = -1;

    public kb(int i) {
        this.a = i;
        b08 b08Var = new b08(10);
        this.d = b08Var;
        byte[] bArr = b08Var.a;
        this.e = new be1(bArr.length, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af  */
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o84 o84Var, w11 w11Var) {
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
        long j4 = ((lb3) o84Var).c;
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && j4 != -1)) {
            be1 be1Var = this.e;
            b08 b08Var = this.d;
            if (!this.j) {
                this.i = -1;
                lb3 lb3Var = (lb3) o84Var;
                lb3Var.f = 0;
                j = 0;
                if (lb3Var.d == 0) {
                    g(lb3Var);
                }
                i = 0;
                while (true) {
                    try {
                        try {
                            lb3 lb3Var2 = (lb3) o84Var;
                            if (!lb3Var2.d(b08Var.a, i5, 2, true)) {
                                break;
                            }
                            b08Var.N(i5);
                            if (((b08Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                                if (!lb3Var2.d(b08Var.a, i5, 4, true)) {
                                    break;
                                }
                                be1Var.l(14);
                                int f = be1Var.f(13);
                                if (f > 6) {
                                    j3 = j + f;
                                    i++;
                                    if (i == 1000) {
                                        break;
                                    }
                                    try {
                                        if (!lb3Var2.a(f - 6, true)) {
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
                                        throw e08.a("Malformed ADTS stream", null);
                                    } catch (EOFException unused2) {
                                        j = j2;
                                        lb3Var.f = 0;
                                        if (i <= 0) {
                                        }
                                        this.j = true;
                                        b08 b08Var2 = this.c;
                                        int read = ((lb3) o84Var).read(b08Var2.a, 0, 2048);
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
                lb3Var.f = 0;
                if (i <= 0) {
                    this.i = (int) (j / i);
                    i2 = -1;
                } else {
                    i2 = -1;
                    this.i = -1;
                }
                this.j = true;
                b08 b08Var22 = this.c;
                int read2 = ((lb3) o84Var).read(b08Var22.a, 0, 2048);
                z = read2 == i2;
                z2 = this.l;
                lb lbVar22 = this.b;
                if (!z2) {
                    boolean z4 = (i3 & 1) != 0 && this.i > 0;
                    if (!z4 || lbVar22.s != -9223372036854775807L || z) {
                        if (z4) {
                            long j5 = lbVar22.s;
                            if (j5 != -9223372036854775807L) {
                                p84 p84Var = this.f;
                                boolean z5 = i4 != 0;
                                int i6 = this.i;
                                lbVar = lbVar22;
                                p84Var.m0(new st2(j4, this.h, (int) (((i6 << 3) * 1000000) / j5), i6, z5, true));
                                z3 = true;
                                this.l = true;
                                if (z) {
                                    return -1;
                                }
                                b08Var22.N(0);
                                b08Var22.M(read2);
                                if (!this.k) {
                                    lbVar.u = this.g;
                                    this.k = z3;
                                }
                                lbVar.b(b08Var22);
                                return 0;
                            }
                        }
                        lbVar = lbVar22;
                        this.f.m0(new qc0(-9223372036854775807L));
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
        b08 b08Var222 = this.c;
        int read22 = ((lb3) o84Var).read(b08Var222.a, 0, 2048);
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
        lb3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        b08 b08Var2222 = this.c;
        int read222 = ((lb3) o84Var).read(b08Var2222.a, 0, 2048);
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
        lb3Var.f = 0;
        if (i <= 0) {
        }
        this.j = true;
        b08 b08Var22222 = this.c;
        int read2222 = ((lb3) o84Var).read(b08Var22222.a, 0, 2048);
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

    @Override // n84
    public final boolean c(o84 o84Var) {
        lb3 lb3Var = (lb3) o84Var;
        int g = g(lb3Var);
        int i = g;
        int i2 = 0;
        int i3 = 0;
        do {
            b08 b08Var = this.d;
            lb3Var.d(b08Var.a, 0, 2, false);
            b08Var.N(0);
            if ((b08Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                lb3Var.d(b08Var.a, 0, 4, false);
                be1 be1Var = this.e;
                be1Var.l(14);
                int f = be1Var.f(13);
                if (f <= 6) {
                    i++;
                    lb3Var.f = 0;
                    lb3Var.a(i, false);
                } else {
                    lb3Var.a(f - 6, false);
                    i3 += f;
                }
            } else {
                i++;
                lb3Var.f = 0;
                lb3Var.a(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - g < 8192);
        return false;
    }

    @Override // n84
    public final void d(long j, long j2) {
        this.k = false;
        this.b.d();
        this.g = j2;
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.f = p84Var;
        this.b.h(p84Var, new b9c(0, 1));
        p84Var.D();
    }

    public final int g(lb3 lb3Var) {
        int i = 0;
        while (true) {
            b08 b08Var = this.d;
            lb3Var.d(b08Var.a, 0, 10, false);
            b08Var.N(0);
            if (b08Var.D() != 4801587) {
                break;
            }
            b08Var.O(3);
            int z = b08Var.z();
            i += z + 10;
            lb3Var.a(z, false);
        }
        lb3Var.f = 0;
        lb3Var.a(i, false);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
