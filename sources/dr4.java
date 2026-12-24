// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dr4 implements za4 {
    public final m88 a = new m88(4);
    public final m88 b = new m88(9);
    public final m88 c = new m88(11);
    public final m88 d = new m88();
    public final h5a e;
    public bb4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public i50 o;
    public cuc p;

    public dr4() {
        h5a h5aVar = new h5a(new sr3());
        h5aVar.b = -9223372036854775807L;
        h5aVar.c = new long[0];
        h5aVar.d = new long[0];
        this.e = h5aVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, b31 b31Var) {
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
                m88 m88Var = this.b;
                if (!((sd3) ab4Var).c(m88Var.a, 0, 9, true)) {
                    return -1;
                }
                m88Var.N(0);
                m88Var.O(4);
                int A = m88Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new i50(this.f.r0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new cuc(this.f.r0(9, 2));
                } else {
                    b = 2;
                }
                this.f.j0();
                this.j = m88Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((sd3) ab4Var).m(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                m88 m88Var2 = this.c;
                if (!((sd3) ab4Var).c(m88Var2.a, 0, 11, true)) {
                    return -1;
                }
                m88Var2.N(0);
                this.k = m88Var2.A();
                this.l = m88Var2.D();
                this.m = m88Var2.D();
                this.m = ((m88Var2.A() << 24) | this.m) * 1000;
                m88Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    cub.a();
                    return 0;
                }
                boolean z6 = this.h;
                h5a h5aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (h5aVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((sd3) ab4Var).m(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                m88 g = g((sd3) ab4Var);
                                if (g.A() == 2 && "onMetaData".equals(h5a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = h5a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            h5aVar.b = (long) (doubleValue * 1000000.0d);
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
                                            h5aVar.c = new long[size];
                                            h5aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    h5aVar.c = new long[0];
                                                    h5aVar.d = new long[0];
                                                    break;
                                                }
                                                h5aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                h5aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = h5aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.u0(new hw5(j4, h5aVar.d, h5aVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.u0(new zd0(-9223372036854775807L));
                                this.n = true;
                            }
                            cuc cucVar = this.p;
                            m88 g2 = g((sd3) ab4Var);
                            cucVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new hwb(nu9.k(i5, "Video format not supported: "));
                            }
                            cucVar.g = i4;
                            if (i4 != 5) {
                                m88 m88Var3 = cucVar.b;
                                wec wecVar = (wec) cucVar.a;
                                m88 m88Var4 = cucVar.c;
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
                                if (A3 == 0 && !cucVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    m88 m88Var5 = new m88(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    vd0 a = vd0.a(m88Var5);
                                    cucVar.d = a.b;
                                    hs4 hs4Var = new hs4();
                                    hs4Var.r = yn7.n("video/x-flv");
                                    hs4Var.s = yn7.n("video/avc");
                                    hs4Var.k = a.l;
                                    hs4Var.z = a.c;
                                    hs4Var.A = a.d;
                                    hs4Var.H = a.k;
                                    hs4Var.v = a.a;
                                    m0c.v(hs4Var, wecVar);
                                    cucVar.e = true;
                                } else if (A3 == 1 && cucVar.e) {
                                    int i10 = cucVar.g == 1 ? 1 : 0;
                                    if (cucVar.f || i10 != 0) {
                                        byte[] bArr3 = m88Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - cucVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, cucVar.d, m88Var4.a);
                                            m88Var4.N(0);
                                            int E = m88Var4.E();
                                            m88Var3.N(0);
                                            wecVar.e(i, m88Var3);
                                            wecVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((wec) cucVar.a).a(j5, i10, i12, 0, null);
                                        cucVar.f = true;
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
                            this.f.u0(new zd0(-9223372036854775807L));
                            this.n = true;
                        }
                        i50 i50Var = this.o;
                        m88 g3 = g((sd3) ab4Var);
                        wec wecVar2 = (wec) i50Var.a;
                        if (i50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            i50Var.d = i13;
                            if (i13 == 2) {
                                int i14 = i50.e[(A4 >> 2) & 3];
                                hs4 hs4Var2 = new hs4();
                                hs4Var2.r = yn7.n("video/x-flv");
                                hs4Var2.s = yn7.n("audio/mpeg");
                                hs4Var2.M = 1;
                                hs4Var2.O = i14;
                                m0c.v(hs4Var2, wecVar2);
                                i50Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new hwb("Audio format not supported: " + i50Var.d);
                                }
                                hs4 hs4Var3 = new hs4();
                                hs4Var3.r = yn7.n("video/x-flv");
                                hs4Var3.s = yn7.n(str);
                                hs4Var3.M = 1;
                                hs4Var3.O = 8000;
                                m0c.v(hs4Var3, wecVar2);
                                i50Var.c = true;
                            }
                            i50Var.b = true;
                        }
                        wec wecVar3 = (wec) i50Var.a;
                        if (i50Var.d == 2) {
                            int a2 = g3.a();
                            wecVar3.e(a2, g3);
                            ((wec) i50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !i50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = sp2.j(new jf1(a3, bArr4), false);
                                hs4 hs4Var4 = new hs4();
                                hs4Var4.r = yn7.n("video/x-flv");
                                hs4Var4.s = yn7.n("audio/mp4a-latm");
                                hs4Var4.k = j6.c;
                                hs4Var4.M = j6.b;
                                hs4Var4.O = j6.a;
                                hs4Var4.v = Collections.singletonList(bArr4);
                                m0c.v(hs4Var4, wecVar3);
                                i50Var.c = true;
                            } else if (i50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                wecVar3.e(a4, g3);
                                ((wec) i50Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = h5aVar.b != j3 ? -this.m : 0L;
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
                ((sd3) ab4Var).m(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = h5aVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        m88 m88Var = this.a;
        sd3 sd3Var = (sd3) ab4Var;
        sd3Var.d(m88Var.a, 0, 3, false);
        m88Var.N(0);
        if (m88Var.D() == 4607062) {
            sd3Var.d(m88Var.a, 0, 2, false);
            m88Var.N(0);
            if ((m88Var.H() & xw7.Y3) == 0) {
                sd3Var.d(m88Var.a, 0, 4, false);
                m88Var.N(0);
                int m = m88Var.m();
                sd3Var.f = 0;
                sd3Var.a(m, false);
                sd3Var.d(m88Var.a, 0, 4, false);
                m88Var.N(0);
                if (m88Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // za4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
    }

    public final m88 g(sd3 sd3Var) {
        int i = this.l;
        m88 m88Var = this.d;
        byte[] bArr = m88Var.a;
        if (i > bArr.length) {
            m88Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            m88Var.N(0);
        }
        m88Var.M(this.l);
        sd3Var.c(m88Var.a, 0, this.l, false);
        return m88Var;
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
