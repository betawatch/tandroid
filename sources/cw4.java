// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cw4 implements rf4 {
    public final yd8 a = new yd8(4);
    public final yd8 b = new yd8(9);
    public final yd8 c = new yd8(11);
    public final yd8 d = new yd8();
    public final rba e;
    public tf4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public t60 o;
    public b2d p;

    public cw4() {
        rba rbaVar = new rba(new jv3());
        rbaVar.b = -9223372036854775807L;
        rbaVar.c = new long[0];
        rbaVar.d = new long[0];
        this.e = rbaVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(sf4 sf4Var, u41 u41Var) {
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
                yd8 yd8Var = this.b;
                if (!((vg3) sf4Var).f(yd8Var.a, 0, 9, true)) {
                    return -1;
                }
                yd8Var.N(0);
                yd8Var.O(4);
                int A = yd8Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new t60(this.f.m1(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new b2d(this.f.m1(9, 2));
                } else {
                    b = 2;
                }
                this.f.Z();
                this.j = yd8Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((vg3) sf4Var).i(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                yd8 yd8Var2 = this.c;
                if (!((vg3) sf4Var).f(yd8Var2.a, 0, 11, true)) {
                    return -1;
                }
                yd8Var2.N(0);
                this.k = yd8Var2.A();
                this.l = yd8Var2.D();
                this.m = yd8Var2.D();
                this.m = ((yd8Var2.A() << 24) | this.m) * 1000;
                yd8Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    qac.e();
                    return 0;
                }
                boolean z6 = this.h;
                rba rbaVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (rbaVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((vg3) sf4Var).i(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                yd8 g = g((vg3) sf4Var);
                                if (g.A() == 2 && "onMetaData".equals(rba.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = rba.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            rbaVar.b = (long) (doubleValue * 1000000.0d);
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
                                            rbaVar.c = new long[size];
                                            rbaVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    rbaVar.c = new long[0];
                                                    rbaVar.d = new long[0];
                                                    break;
                                                }
                                                rbaVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                rbaVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = rbaVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.z1(new v16(j4, rbaVar.d, rbaVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.z1(new kf0(-9223372036854775807L));
                                this.n = true;
                            }
                            b2d b2dVar = this.p;
                            yd8 g2 = g((vg3) sf4Var);
                            b2dVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new w2c(bxb.i(i5, "Video format not supported: "));
                            }
                            b2dVar.g = i4;
                            if (i4 != 5) {
                                yd8 yd8Var3 = b2dVar.b;
                                llc llcVar = (llc) b2dVar.a;
                                yd8 yd8Var4 = b2dVar.c;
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
                                if (A3 == 0 && !b2dVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    yd8 yd8Var5 = new yd8(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    gf0 a = gf0.a(yd8Var5);
                                    b2dVar.d = a.b;
                                    fx4 fx4Var = new fx4();
                                    fx4Var.r = lt7.n("video/x-flv");
                                    fx4Var.s = lt7.n("video/avc");
                                    fx4Var.k = a.l;
                                    fx4Var.z = a.c;
                                    fx4Var.A = a.d;
                                    fx4Var.H = a.k;
                                    fx4Var.v = a.a;
                                    bxb.t(fx4Var, llcVar);
                                    b2dVar.e = true;
                                } else if (A3 == 1 && b2dVar.e) {
                                    int i10 = b2dVar.g == 1 ? 1 : 0;
                                    if (b2dVar.f || i10 != 0) {
                                        byte[] bArr3 = yd8Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - b2dVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, b2dVar.d, yd8Var4.a);
                                            yd8Var4.N(0);
                                            int E = yd8Var4.E();
                                            yd8Var3.N(0);
                                            llcVar.e(i, yd8Var3);
                                            llcVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((llc) b2dVar.a).a(j5, i10, i12, 0, null);
                                        b2dVar.f = true;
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
                            this.f.z1(new kf0(-9223372036854775807L));
                            this.n = true;
                        }
                        t60 t60Var = this.o;
                        yd8 g3 = g((vg3) sf4Var);
                        llc llcVar2 = (llc) t60Var.a;
                        if (t60Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            t60Var.d = i13;
                            if (i13 == 2) {
                                int i14 = t60.e[(A4 >> 2) & 3];
                                fx4 fx4Var2 = new fx4();
                                fx4Var2.r = lt7.n("video/x-flv");
                                fx4Var2.s = lt7.n("audio/mpeg");
                                fx4Var2.M = 1;
                                fx4Var2.O = i14;
                                bxb.t(fx4Var2, llcVar2);
                                t60Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new w2c("Audio format not supported: " + t60Var.d);
                                }
                                fx4 fx4Var3 = new fx4();
                                fx4Var3.r = lt7.n("video/x-flv");
                                fx4Var3.s = lt7.n(str);
                                fx4Var3.M = 1;
                                fx4Var3.O = 8000;
                                bxb.t(fx4Var3, llcVar2);
                                t60Var.c = true;
                            }
                            t60Var.b = true;
                        }
                        llc llcVar3 = (llc) t60Var.a;
                        if (t60Var.d == 2) {
                            int a2 = g3.a();
                            llcVar3.e(a2, g3);
                            ((llc) t60Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !t60Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                g1 j6 = zr2.j(new bh1(a3, bArr4), false);
                                fx4 fx4Var4 = new fx4();
                                fx4Var4.r = lt7.n("video/x-flv");
                                fx4Var4.s = lt7.n("audio/mp4a-latm");
                                fx4Var4.k = j6.c;
                                fx4Var4.M = j6.b;
                                fx4Var4.O = j6.a;
                                fx4Var4.v = Collections.singletonList(bArr4);
                                bxb.t(fx4Var4, llcVar3);
                                t60Var.c = true;
                            } else if (t60Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                llcVar3.e(a4, g3);
                                ((llc) t60Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = rbaVar.b != j3 ? -this.m : 0L;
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
                ((vg3) sf4Var).i(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = rbaVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        yd8 yd8Var = this.a;
        vg3 vg3Var = (vg3) sf4Var;
        vg3Var.h(yd8Var.a, 0, 3, false);
        yd8Var.N(0);
        if (yd8Var.D() == 4607062) {
            vg3Var.h(yd8Var.a, 0, 2, false);
            yd8Var.N(0);
            if ((yd8Var.H() & v28.Y3) == 0) {
                vg3Var.h(yd8Var.a, 0, 4, false);
                yd8Var.N(0);
                int m = yd8Var.m();
                vg3Var.f = 0;
                vg3Var.a(m, false);
                vg3Var.h(yd8Var.a, 0, 4, false);
                yd8Var.N(0);
                if (yd8Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // rf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        this.f = tf4Var;
    }

    public final yd8 g(vg3 vg3Var) {
        int i = this.l;
        yd8 yd8Var = this.d;
        byte[] bArr = yd8Var.a;
        if (i > bArr.length) {
            yd8Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            yd8Var.N(0);
        }
        yd8Var.M(this.l);
        vg3Var.f(yd8Var.a, 0, this.l, false);
        return yd8Var;
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
