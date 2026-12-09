// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qq4 implements ma4 {
    public final z58 a = new z58(4);
    public final z58 b = new z58(9);
    public final z58 c = new z58(11);
    public final z58 d = new z58();
    public final k2a e;
    public oa4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public h50 o;
    public apc p;

    public qq4() {
        k2a k2aVar = new k2a(new zq3());
        k2aVar.b = -9223372036854775807L;
        k2aVar.c = new long[0];
        k2aVar.d = new long[0];
        this.e = k2aVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(na4 na4Var, e31 e31Var) {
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
                z58 z58Var = this.b;
                if (!((md3) na4Var).c(z58Var.a, 0, 9, true)) {
                    return -1;
                }
                z58Var.N(0);
                z58Var.O(4);
                int A = z58Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new h50(this.f.m0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new apc(this.f.m0(9, 2));
                } else {
                    b = 2;
                }
                this.f.A();
                this.j = z58Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((md3) na4Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                z58 z58Var2 = this.c;
                if (!((md3) na4Var).c(z58Var2.a, 0, 11, true)) {
                    return -1;
                }
                z58Var2.N(0);
                this.k = z58Var2.A();
                this.l = z58Var2.D();
                this.m = z58Var2.D();
                this.m = ((z58Var2.A() << 24) | this.m) * 1000;
                z58Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    bqb.b();
                    return 0;
                }
                boolean z6 = this.h;
                k2a k2aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (k2aVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((md3) na4Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                z58 g = g((md3) na4Var);
                                if (g.A() == 2 && "onMetaData".equals(k2a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = k2a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            k2aVar.b = (long) (doubleValue * 1000000.0d);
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
                                            k2aVar.c = new long[size];
                                            k2aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    k2aVar.c = new long[0];
                                                    k2aVar.d = new long[0];
                                                    break;
                                                }
                                                k2aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                k2aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = k2aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.x0(new yu5(j4, k2aVar.d, k2aVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.x0(new yd0(-9223372036854775807L));
                                this.n = true;
                            }
                            apc apcVar = this.p;
                            z58 g2 = g((md3) na4Var);
                            apcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new fsb(op9.k(i5, "Video format not supported: "));
                            }
                            apcVar.g = i4;
                            if (i4 != 5) {
                                z58 z58Var3 = apcVar.b;
                                jac jacVar = (jac) apcVar.a;
                                z58 z58Var4 = apcVar.c;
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
                                if (A3 == 0 && !apcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    z58 z58Var5 = new z58(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    ud0 a = ud0.a(z58Var5);
                                    apcVar.d = a.b;
                                    tr4 tr4Var = new tr4();
                                    tr4Var.r = gm7.n("video/x-flv");
                                    tr4Var.s = gm7.n("video/avc");
                                    tr4Var.k = a.l;
                                    tr4Var.z = a.c;
                                    tr4Var.A = a.d;
                                    tr4Var.H = a.k;
                                    tr4Var.v = a.a;
                                    kwb.v(tr4Var, jacVar);
                                    apcVar.e = true;
                                } else if (A3 == 1 && apcVar.e) {
                                    int i10 = apcVar.g == 1 ? 1 : 0;
                                    if (apcVar.f || i10 != 0) {
                                        byte[] bArr3 = z58Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - apcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, apcVar.d, z58Var4.a);
                                            z58Var4.N(0);
                                            int E = z58Var4.E();
                                            z58Var3.N(0);
                                            jacVar.e(i, z58Var3);
                                            jacVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((jac) apcVar.a).a(j5, i10, i12, 0, null);
                                        apcVar.f = true;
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
                            this.f.x0(new yd0(-9223372036854775807L));
                            this.n = true;
                        }
                        h50 h50Var = this.o;
                        z58 g3 = g((md3) na4Var);
                        jac jacVar2 = (jac) h50Var.a;
                        if (h50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            h50Var.d = i13;
                            if (i13 == 2) {
                                int i14 = h50.e[(A4 >> 2) & 3];
                                tr4 tr4Var2 = new tr4();
                                tr4Var2.r = gm7.n("video/x-flv");
                                tr4Var2.s = gm7.n("audio/mpeg");
                                tr4Var2.M = 1;
                                tr4Var2.O = i14;
                                kwb.v(tr4Var2, jacVar2);
                                h50Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new fsb("Audio format not supported: " + h50Var.d);
                                }
                                tr4 tr4Var3 = new tr4();
                                tr4Var3.r = gm7.n("video/x-flv");
                                tr4Var3.s = gm7.n(str);
                                tr4Var3.M = 1;
                                tr4Var3.O = 8000;
                                kwb.v(tr4Var3, jacVar2);
                                h50Var.c = true;
                            }
                            h50Var.b = true;
                        }
                        jac jacVar3 = (jac) h50Var.a;
                        if (h50Var.d == 2) {
                            int a2 = g3.a();
                            jacVar3.e(a2, g3);
                            ((jac) h50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !h50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = ip2.j(new kf1(a3, bArr4), false);
                                tr4 tr4Var4 = new tr4();
                                tr4Var4.r = gm7.n("video/x-flv");
                                tr4Var4.s = gm7.n("audio/mp4a-latm");
                                tr4Var4.k = j6.c;
                                tr4Var4.M = j6.b;
                                tr4Var4.O = j6.a;
                                tr4Var4.v = Collections.singletonList(bArr4);
                                kwb.v(tr4Var4, jacVar3);
                                h50Var.c = true;
                            } else if (h50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                jacVar3.e(a4, g3);
                                ((jac) h50Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = k2aVar.b != j3 ? -this.m : 0L;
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
                ((md3) na4Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = k2aVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        z58 z58Var = this.a;
        md3 md3Var = (md3) na4Var;
        md3Var.d(z58Var.a, 0, 3, false);
        z58Var.N(0);
        if (z58Var.D() == 4607062) {
            md3Var.d(z58Var.a, 0, 2, false);
            z58Var.N(0);
            if ((z58Var.H() & dv7.Y3) == 0) {
                md3Var.d(z58Var.a, 0, 4, false);
                z58Var.N(0);
                int m = z58Var.m();
                md3Var.f = 0;
                md3Var.a(m, false);
                md3Var.d(z58Var.a, 0, 4, false);
                z58Var.N(0);
                if (z58Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ma4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.f = oa4Var;
    }

    public final z58 g(md3 md3Var) {
        int i = this.l;
        z58 z58Var = this.d;
        byte[] bArr = z58Var.a;
        if (i > bArr.length) {
            z58Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            z58Var.N(0);
        }
        z58Var.M(this.l);
        md3Var.c(z58Var.a, 0, this.l, false);
        return z58Var;
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
