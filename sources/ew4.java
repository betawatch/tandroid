// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ew4 implements tf4 {
    public final ye8 a = new ye8(4);
    public final ye8 b = new ye8(9);
    public final ye8 c = new ye8(11);
    public final ye8 d = new ye8();
    public final rca e;
    public vf4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public t60 o;
    public m3d p;

    public ew4() {
        rca rcaVar = new rca(new lv3());
        rcaVar.b = -9223372036854775807L;
        rcaVar.c = new long[0];
        rcaVar.d = new long[0];
        this.e = rcaVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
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
                ye8 ye8Var = this.b;
                if (!((xg3) uf4Var).f(ye8Var.a, 0, 9, true)) {
                    return -1;
                }
                ye8Var.N(0);
                ye8Var.O(4);
                int A = ye8Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new t60(this.f.n1(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new m3d(this.f.n1(9, 2));
                } else {
                    b = 2;
                }
                this.f.a0();
                this.j = ye8Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((xg3) uf4Var).i(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                ye8 ye8Var2 = this.c;
                if (!((xg3) uf4Var).f(ye8Var2.a, 0, 11, true)) {
                    return -1;
                }
                ye8Var2.N(0);
                this.k = ye8Var2.A();
                this.l = ye8Var2.D();
                this.m = ye8Var2.D();
                this.m = ((ye8Var2.A() << 24) | this.m) * 1000;
                ye8Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    w5c.e();
                    return 0;
                }
                boolean z6 = this.h;
                rca rcaVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (rcaVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((xg3) uf4Var).i(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                ye8 g = g((xg3) uf4Var);
                                if (g.A() == 2 && "onMetaData".equals(rca.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = rca.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            rcaVar.b = (long) (doubleValue * 1000000.0d);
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
                                            rcaVar.c = new long[size];
                                            rcaVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    rcaVar.c = new long[0];
                                                    rcaVar.d = new long[0];
                                                    break;
                                                }
                                                rcaVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                rcaVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = rcaVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.A1(new z16(j4, rcaVar.d, rcaVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.A1(new kf0(-9223372036854775807L));
                                this.n = true;
                            }
                            m3d m3dVar = this.p;
                            ye8 g2 = g((xg3) uf4Var);
                            m3dVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new c4c(dg9.m(i5, "Video format not supported: "));
                            }
                            m3dVar.g = i4;
                            if (i4 != 5) {
                                ye8 ye8Var3 = m3dVar.b;
                                vmc vmcVar = (vmc) m3dVar.a;
                                ye8 ye8Var4 = m3dVar.c;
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
                                if (A3 == 0 && !m3dVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    ye8 ye8Var5 = new ye8(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    gf0 a = gf0.a(ye8Var5);
                                    m3dVar.d = a.b;
                                    hx4 hx4Var = new hx4();
                                    hx4Var.r = zt7.n("video/x-flv");
                                    hx4Var.s = zt7.n("video/avc");
                                    hx4Var.k = a.l;
                                    hx4Var.z = a.c;
                                    hx4Var.A = a.d;
                                    hx4Var.H = a.k;
                                    hx4Var.v = a.a;
                                    xyb.t(hx4Var, vmcVar);
                                    m3dVar.e = true;
                                } else if (A3 == 1 && m3dVar.e) {
                                    int i10 = m3dVar.g == 1 ? 1 : 0;
                                    if (m3dVar.f || i10 != 0) {
                                        byte[] bArr3 = ye8Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - m3dVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, m3dVar.d, ye8Var4.a);
                                            ye8Var4.N(0);
                                            int E = ye8Var4.E();
                                            ye8Var3.N(0);
                                            vmcVar.e(i, ye8Var3);
                                            vmcVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((vmc) m3dVar.a).a(j5, i10, i12, 0, null);
                                        m3dVar.f = true;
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
                            this.f.A1(new kf0(-9223372036854775807L));
                            this.n = true;
                        }
                        t60 t60Var = this.o;
                        ye8 g3 = g((xg3) uf4Var);
                        vmc vmcVar2 = (vmc) t60Var.a;
                        if (t60Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            t60Var.d = i13;
                            if (i13 == 2) {
                                int i14 = t60.e[(A4 >> 2) & 3];
                                hx4 hx4Var2 = new hx4();
                                hx4Var2.r = zt7.n("video/x-flv");
                                hx4Var2.s = zt7.n("audio/mpeg");
                                hx4Var2.M = 1;
                                hx4Var2.O = i14;
                                xyb.t(hx4Var2, vmcVar2);
                                t60Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new c4c("Audio format not supported: " + t60Var.d);
                                }
                                hx4 hx4Var3 = new hx4();
                                hx4Var3.r = zt7.n("video/x-flv");
                                hx4Var3.s = zt7.n(str);
                                hx4Var3.M = 1;
                                hx4Var3.O = 8000;
                                xyb.t(hx4Var3, vmcVar2);
                                t60Var.c = true;
                            }
                            t60Var.b = true;
                        }
                        vmc vmcVar3 = (vmc) t60Var.a;
                        if (t60Var.d == 2) {
                            int a2 = g3.a();
                            vmcVar3.e(a2, g3);
                            ((vmc) t60Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !t60Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                g1 j6 = bs2.j(new dh1(a3, bArr4), false);
                                hx4 hx4Var4 = new hx4();
                                hx4Var4.r = zt7.n("video/x-flv");
                                hx4Var4.s = zt7.n("audio/mp4a-latm");
                                hx4Var4.k = j6.c;
                                hx4Var4.M = j6.b;
                                hx4Var4.O = j6.a;
                                hx4Var4.v = Collections.singletonList(bArr4);
                                xyb.t(hx4Var4, vmcVar3);
                                t60Var.c = true;
                            } else if (t60Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                vmcVar3.e(a4, g3);
                                ((vmc) t60Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = rcaVar.b != j3 ? -this.m : 0L;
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
                ((xg3) uf4Var).i(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = rcaVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        ye8 ye8Var = this.a;
        xg3 xg3Var = (xg3) uf4Var;
        xg3Var.h(ye8Var.a, 0, 3, false);
        ye8Var.N(0);
        if (ye8Var.D() == 4607062) {
            xg3Var.h(ye8Var.a, 0, 2, false);
            ye8Var.N(0);
            if ((ye8Var.H() & j38.Y3) == 0) {
                xg3Var.h(ye8Var.a, 0, 4, false);
                ye8Var.N(0);
                int m = ye8Var.m();
                xg3Var.f = 0;
                xg3Var.a(m, false);
                xg3Var.h(ye8Var.a, 0, 4, false);
                ye8Var.N(0);
                if (ye8Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // tf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.f = vf4Var;
    }

    public final ye8 g(xg3 xg3Var) {
        int i = this.l;
        ye8 ye8Var = this.d;
        byte[] bArr = ye8Var.a;
        if (i > bArr.length) {
            ye8Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            ye8Var.N(0);
        }
        ye8Var.M(this.l);
        xg3Var.f(ye8Var.a, 0, this.l, false);
        return ye8Var;
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
