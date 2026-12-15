// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class er4 implements cb4 {
    public final t68 a = new t68(4);
    public final t68 b = new t68(9);
    public final t68 c = new t68(11);
    public final t68 d = new t68();
    public final l3a e;
    public eb4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public i50 o;
    public tqc p;

    public er4() {
        l3a l3aVar = new l3a(new pr3());
        l3aVar.b = -9223372036854775807L;
        l3aVar.c = new long[0];
        l3aVar.d = new long[0];
        this.e = l3aVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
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
                t68 t68Var = this.b;
                if (!((yd3) db4Var).d(t68Var.a, 0, 9, true)) {
                    return -1;
                }
                t68Var.N(0);
                t68Var.O(4);
                int A = t68Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new i50(this.f.m0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new tqc(this.f.m0(9, 2));
                } else {
                    b = 2;
                }
                this.f.C();
                this.j = t68Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((yd3) db4Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                t68 t68Var2 = this.c;
                if (!((yd3) db4Var).d(t68Var2.a, 0, 11, true)) {
                    return -1;
                }
                t68Var2.N(0);
                this.k = t68Var2.A();
                this.l = t68Var2.D();
                this.m = t68Var2.D();
                this.m = ((t68Var2.A() << 24) | this.m) * 1000;
                t68Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    trb.a();
                    return 0;
                }
                boolean z6 = this.h;
                l3a l3aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (l3aVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((yd3) db4Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                t68 g = g((yd3) db4Var);
                                if (g.A() == 2 && "onMetaData".equals(l3a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = l3a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            l3aVar.b = (long) (doubleValue * 1000000.0d);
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
                                            l3aVar.c = new long[size];
                                            l3aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    l3aVar.c = new long[0];
                                                    l3aVar.d = new long[0];
                                                    break;
                                                }
                                                l3aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                l3aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = l3aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.w0(new vv5(j4, l3aVar.d, l3aVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.w0(new zd0(-9223372036854775807L));
                                this.n = true;
                            }
                            tqc tqcVar = this.p;
                            t68 g2 = g((yd3) db4Var);
                            tqcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new xtb(qs9.j(i5, "Video format not supported: "));
                            }
                            tqcVar.g = i4;
                            if (i4 != 5) {
                                t68 t68Var3 = tqcVar.b;
                                fcc fccVar = (fcc) tqcVar.a;
                                t68 t68Var4 = tqcVar.c;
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
                                if (A3 == 0 && !tqcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    t68 t68Var5 = new t68(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    vd0 a = vd0.a(t68Var5);
                                    tqcVar.d = a.b;
                                    hs4 hs4Var = new hs4();
                                    hs4Var.r = um7.n("video/x-flv");
                                    hs4Var.s = um7.n("video/avc");
                                    hs4Var.k = a.l;
                                    hs4Var.z = a.c;
                                    hs4Var.A = a.d;
                                    hs4Var.H = a.k;
                                    hs4Var.v = a.a;
                                    l4c.v(hs4Var, fccVar);
                                    tqcVar.e = true;
                                } else if (A3 == 1 && tqcVar.e) {
                                    int i10 = tqcVar.g == 1 ? 1 : 0;
                                    if (tqcVar.f || i10 != 0) {
                                        byte[] bArr3 = t68Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - tqcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, tqcVar.d, t68Var4.a);
                                            t68Var4.N(0);
                                            int E = t68Var4.E();
                                            t68Var3.N(0);
                                            fccVar.e(i, t68Var3);
                                            fccVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((fcc) tqcVar.a).a(j5, i10, i12, 0, null);
                                        tqcVar.f = true;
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
                            this.f.w0(new zd0(-9223372036854775807L));
                            this.n = true;
                        }
                        i50 i50Var = this.o;
                        t68 g3 = g((yd3) db4Var);
                        fcc fccVar2 = (fcc) i50Var.a;
                        if (i50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            i50Var.d = i13;
                            if (i13 == 2) {
                                int i14 = i50.e[(A4 >> 2) & 3];
                                hs4 hs4Var2 = new hs4();
                                hs4Var2.r = um7.n("video/x-flv");
                                hs4Var2.s = um7.n("audio/mpeg");
                                hs4Var2.M = 1;
                                hs4Var2.O = i14;
                                l4c.v(hs4Var2, fccVar2);
                                i50Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new xtb("Audio format not supported: " + i50Var.d);
                                }
                                hs4 hs4Var3 = new hs4();
                                hs4Var3.r = um7.n("video/x-flv");
                                hs4Var3.s = um7.n(str);
                                hs4Var3.M = 1;
                                hs4Var3.O = 8000;
                                l4c.v(hs4Var3, fccVar2);
                                i50Var.c = true;
                            }
                            i50Var.b = true;
                        }
                        fcc fccVar3 = (fcc) i50Var.a;
                        if (i50Var.d == 2) {
                            int a2 = g3.a();
                            fccVar3.e(a2, g3);
                            ((fcc) i50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !i50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = up2.j(new nf1(a3, bArr4), false);
                                hs4 hs4Var4 = new hs4();
                                hs4Var4.r = um7.n("video/x-flv");
                                hs4Var4.s = um7.n("audio/mp4a-latm");
                                hs4Var4.k = j6.c;
                                hs4Var4.M = j6.b;
                                hs4Var4.O = j6.a;
                                hs4Var4.v = Collections.singletonList(bArr4);
                                l4c.v(hs4Var4, fccVar3);
                                i50Var.c = true;
                            } else if (i50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                fccVar3.e(a4, g3);
                                ((fcc) i50Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = l3aVar.b != j3 ? -this.m : 0L;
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
                ((yd3) db4Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = l3aVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        t68 t68Var = this.a;
        yd3 yd3Var = (yd3) db4Var;
        yd3Var.f(t68Var.a, 0, 3, false);
        t68Var.N(0);
        if (t68Var.D() == 4607062) {
            yd3Var.f(t68Var.a, 0, 2, false);
            t68Var.N(0);
            if ((t68Var.H() & sv7.Y3) == 0) {
                yd3Var.f(t68Var.a, 0, 4, false);
                t68Var.N(0);
                int m = t68Var.m();
                yd3Var.f = 0;
                yd3Var.a(m, false);
                yd3Var.f(t68Var.a, 0, 4, false);
                t68Var.N(0);
                if (t68Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // cb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // cb4
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.f = eb4Var;
    }

    public final t68 g(yd3 yd3Var) {
        int i = this.l;
        t68 t68Var = this.d;
        byte[] bArr = t68Var.a;
        if (i > bArr.length) {
            t68Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            t68Var.N(0);
        }
        t68Var.M(this.l);
        yd3Var.d(t68Var.a, 0, this.l, false);
        return t68Var;
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }
}
