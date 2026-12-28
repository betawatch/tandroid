// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class as4 implements wb4 {
    public final z68 a = new z68(4);
    public final z68 b = new z68(9);
    public final z68 c = new z68(11);
    public final z68 d = new z68();
    public final r2a e;
    public yb4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public c60 o;
    public fdf p;

    public as4() {
        r2a r2aVar = new r2a(new es3());
        r2aVar.b = -9223372036854775807L;
        r2aVar.c = new long[0];
        r2aVar.d = new long[0];
        this.e = r2aVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
        long j;
        long j2;
        short s;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        byte b;
        this.f.getClass();
        while (true) {
            byte b2 = this.g;
            if (b2 == 1) {
                z68 z68Var = this.b;
                if (!((sd3) xb4Var).g(z68Var.a, 0, 9, true)) {
                    return -1;
                }
                z68Var.N(0);
                z68Var.O(4);
                int A = z68Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new c60(this.f.X0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new fdf(this.f.X0(9, 2));
                } else {
                    b = 2;
                }
                this.f.n0();
                this.j = z68Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((sd3) xb4Var).h(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                z68 z68Var2 = this.c;
                if (!((sd3) xb4Var).g(z68Var2.a, 0, 11, true)) {
                    return -1;
                }
                z68Var2.N(0);
                this.k = z68Var2.A();
                this.l = z68Var2.D();
                this.m = z68Var2.D();
                this.m = ((z68Var2.A() << 24) | this.m) * 1000;
                z68Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    vce.a();
                    return 0;
                }
                boolean z6 = this.h;
                r2a r2aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (r2aVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((sd3) xb4Var).h(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                z68 g = g((sd3) xb4Var);
                                if (g.A() == 2 && "onMetaData".equals(r2a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = r2a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            r2aVar.b = (long) (doubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = i2.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            r2aVar.c = new long[size];
                                            r2aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    r2aVar.c = new long[0];
                                                    r2aVar.d = new long[0];
                                                    break;
                                                }
                                                r2aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                r2aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = r2aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.Z0(new bw5(j4, r2aVar.d, r2aVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.Z0(new pe0(-9223372036854775807L));
                                this.n = true;
                            }
                            fdf fdfVar = this.p;
                            z68 g2 = g((sd3) xb4Var);
                            fdfVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new uee(emb.j(i5, "Video format not supported: "));
                            }
                            fdfVar.g = i4;
                            if (i4 != 5) {
                                z68 z68Var3 = fdfVar.b;
                                axe axeVar = (axe) fdfVar.a;
                                z68 z68Var4 = fdfVar.c;
                                int A3 = g2.A();
                                g2.f(3);
                                byte[] bArr = g2.a;
                                j3 = -9223372036854775807L;
                                int i6 = g2.b;
                                int i7 = i6 + 1;
                                g2.b = i7;
                                int i8 = ((bArr[i6] & 255) << 24) >> 8;
                                g2.b = i6 + 2;
                                int i9 = i8 | ((bArr[i7] & 255) << 8);
                                g2.b = i6 + 3;
                                long j5 = ((i9 | (bArr[r5] & 255)) * 1000) + j2;
                                if (A3 == 0 && !fdfVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    z68 z68Var5 = new z68(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    le0 a = le0.a(z68Var5);
                                    fdfVar.d = a.b;
                                    ct4 ct4Var = new ct4();
                                    ct4Var.r = sm7.n("video/x-flv");
                                    ct4Var.s = sm7.n("video/avc");
                                    ct4Var.k = a.l;
                                    ct4Var.z = a.c;
                                    ct4Var.A = a.d;
                                    ct4Var.H = a.k;
                                    ct4Var.v = a.a;
                                    emb.u(ct4Var, axeVar);
                                    fdfVar.e = true;
                                } else if (A3 == 1 && fdfVar.e) {
                                    int i10 = fdfVar.g == 1 ? 1 : 0;
                                    if (fdfVar.f || i10 != 0) {
                                        byte[] bArr3 = z68Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - fdfVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, fdfVar.d, z68Var4.a);
                                            z68Var4.N(0);
                                            int E = z68Var4.E();
                                            z68Var3.N(0);
                                            axeVar.e(i, z68Var3);
                                            axeVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((axe) fdfVar.a).a(j5, i10, i12, 0, null);
                                        fdfVar.f = true;
                                        z3 = true;
                                        if (z3) {
                                            z = true;
                                            z2 = true;
                                        }
                                    }
                                }
                                z3 = false;
                                if (z3) {
                                }
                            } else {
                                j3 = -9223372036854775807L;
                            }
                            z = false;
                            z2 = true;
                        }
                    } else {
                        if (!this.n) {
                            this.f.Z0(new pe0(-9223372036854775807L));
                            this.n = true;
                        }
                        c60 c60Var = this.o;
                        z68 g3 = g((sd3) xb4Var);
                        axe axeVar2 = (axe) c60Var.a;
                        if (c60Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            c60Var.d = i13;
                            if (i13 == 2) {
                                int i14 = c60.e[(A4 >> 2) & 3];
                                ct4 ct4Var2 = new ct4();
                                ct4Var2.r = sm7.n("video/x-flv");
                                ct4Var2.s = sm7.n("audio/mpeg");
                                ct4Var2.M = 1;
                                ct4Var2.O = i14;
                                emb.u(ct4Var2, axeVar2);
                                c60Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new uee("Audio format not supported: " + c60Var.d);
                                }
                                ct4 ct4Var3 = new ct4();
                                ct4Var3.r = sm7.n("video/x-flv");
                                ct4Var3.s = sm7.n(str);
                                ct4Var3.M = 1;
                                ct4Var3.O = 8000;
                                emb.u(ct4Var3, axeVar2);
                                c60Var.c = true;
                            }
                            c60Var.b = true;
                        }
                        axe axeVar3 = (axe) c60Var.a;
                        if (c60Var.d == 2) {
                            int a2 = g3.a();
                            axeVar3.e(a2, g3);
                            ((axe) c60Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !c60Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                g1 j6 = ep2.j(new of1(a3, bArr4), false);
                                ct4 ct4Var4 = new ct4();
                                ct4Var4.r = sm7.n("video/x-flv");
                                ct4Var4.s = sm7.n("audio/mp4a-latm");
                                ct4Var4.k = j6.c;
                                ct4Var4.M = j6.b;
                                ct4Var4.O = j6.a;
                                ct4Var4.v = Collections.singletonList(bArr4);
                                emb.u(ct4Var4, axeVar3);
                                c60Var.c = true;
                            } else if (c60Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                axeVar3.e(a4, g3);
                                ((axe) c60Var.a).a(j2, 1, a4, 0, null);
                            }
                            z = false;
                            z2 = true;
                            j3 = -9223372036854775807L;
                        }
                        z = true;
                        z2 = true;
                        j3 = -9223372036854775807L;
                    }
                    if (!this.h && z) {
                        this.h = true;
                        this.i = r2aVar.b != j3 ? -this.m : 0L;
                    }
                    this.j = 4;
                    this.g = (byte) 2;
                    if (!z2) {
                        return 0;
                    }
                } else {
                    j = this.m;
                }
                j2 = j;
                s = this.k;
                if (s == 8) {
                }
                int i15 = 4;
                if (s == 9) {
                }
                j3 = -9223372036854775807L;
                if (s == 18) {
                }
                ((sd3) xb4Var).h(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = r2aVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        z68 z68Var = this.a;
        sd3 sd3Var = (sd3) xb4Var;
        sd3Var.i(z68Var.a, 0, 3, false);
        z68Var.N(0);
        if (z68Var.D() == 4607062) {
            sd3Var.i(z68Var.a, 0, 2, false);
            z68Var.N(0);
            if ((z68Var.H() & yv7.Y3) == 0) {
                sd3Var.i(z68Var.a, 0, 4, false);
                z68Var.N(0);
                int m = z68Var.m();
                sd3Var.f = 0;
                sd3Var.a(m, false);
                sd3Var.i(z68Var.a, 0, 4, false);
                z68Var.N(0);
                if (z68Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // wb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        this.f = yb4Var;
    }

    public final z68 g(sd3 sd3Var) {
        int i = this.l;
        z68 z68Var = this.d;
        byte[] bArr = z68Var.a;
        if (i > bArr.length) {
            z68Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            z68Var.N(0);
        }
        z68Var.M(this.l);
        sd3Var.g(z68Var.a, 0, this.l, false);
        return z68Var;
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
