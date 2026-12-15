// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class er4 implements cb4 {
    public final v68 a = new v68(4);
    public final v68 b = new v68(9);
    public final v68 c = new v68(11);
    public final v68 d = new v68();
    public final n3a e;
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
    public vqc p;

    public er4() {
        n3a n3aVar = new n3a(new pr3());
        n3aVar.b = -9223372036854775807L;
        n3aVar.c = new long[0];
        n3aVar.d = new long[0];
        this.e = n3aVar;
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
                v68 v68Var = this.b;
                if (!((yd3) db4Var).d(v68Var.a, 0, 9, true)) {
                    return -1;
                }
                v68Var.N(0);
                v68Var.O(4);
                int A = v68Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new i50(this.f.m0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new vqc(this.f.m0(9, 2));
                } else {
                    b = 2;
                }
                this.f.C();
                this.j = v68Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((yd3) db4Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                v68 v68Var2 = this.c;
                if (!((yd3) db4Var).d(v68Var2.a, 0, 11, true)) {
                    return -1;
                }
                v68Var2.N(0);
                this.k = v68Var2.A();
                this.l = v68Var2.D();
                this.m = v68Var2.D();
                this.m = ((v68Var2.A() << 24) | this.m) * 1000;
                v68Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    vrb.a();
                    return 0;
                }
                boolean z6 = this.h;
                n3a n3aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (n3aVar.b == -9223372036854775807L) {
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
                                v68 g = g((yd3) db4Var);
                                if (g.A() == 2 && "onMetaData".equals(n3a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = n3a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            n3aVar.b = (long) (doubleValue * 1000000.0d);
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
                                            n3aVar.c = new long[size];
                                            n3aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    n3aVar.c = new long[0];
                                                    n3aVar.d = new long[0];
                                                    break;
                                                }
                                                n3aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                n3aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = n3aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.w0(new xv5(j4, n3aVar.d, n3aVar.c));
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
                            vqc vqcVar = this.p;
                            v68 g2 = g((yd3) db4Var);
                            vqcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new aub(ss9.j(i5, "Video format not supported: "));
                            }
                            vqcVar.g = i4;
                            if (i4 != 5) {
                                v68 v68Var3 = vqcVar.b;
                                hcc hccVar = (hcc) vqcVar.a;
                                v68 v68Var4 = vqcVar.c;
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
                                if (A3 == 0 && !vqcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    v68 v68Var5 = new v68(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    vd0 a = vd0.a(v68Var5);
                                    vqcVar.d = a.b;
                                    hs4 hs4Var = new hs4();
                                    hs4Var.r = wm7.n("video/x-flv");
                                    hs4Var.s = wm7.n("video/avc");
                                    hs4Var.k = a.l;
                                    hs4Var.z = a.c;
                                    hs4Var.A = a.d;
                                    hs4Var.H = a.k;
                                    hs4Var.v = a.a;
                                    n4c.v(hs4Var, hccVar);
                                    vqcVar.e = true;
                                } else if (A3 == 1 && vqcVar.e) {
                                    int i10 = vqcVar.g == 1 ? 1 : 0;
                                    if (vqcVar.f || i10 != 0) {
                                        byte[] bArr3 = v68Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - vqcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, vqcVar.d, v68Var4.a);
                                            v68Var4.N(0);
                                            int E = v68Var4.E();
                                            v68Var3.N(0);
                                            hccVar.e(i, v68Var3);
                                            hccVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((hcc) vqcVar.a).a(j5, i10, i12, 0, null);
                                        vqcVar.f = true;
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
                        v68 g3 = g((yd3) db4Var);
                        hcc hccVar2 = (hcc) i50Var.a;
                        if (i50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            i50Var.d = i13;
                            if (i13 == 2) {
                                int i14 = i50.e[(A4 >> 2) & 3];
                                hs4 hs4Var2 = new hs4();
                                hs4Var2.r = wm7.n("video/x-flv");
                                hs4Var2.s = wm7.n("audio/mpeg");
                                hs4Var2.M = 1;
                                hs4Var2.O = i14;
                                n4c.v(hs4Var2, hccVar2);
                                i50Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new aub("Audio format not supported: " + i50Var.d);
                                }
                                hs4 hs4Var3 = new hs4();
                                hs4Var3.r = wm7.n("video/x-flv");
                                hs4Var3.s = wm7.n(str);
                                hs4Var3.M = 1;
                                hs4Var3.O = 8000;
                                n4c.v(hs4Var3, hccVar2);
                                i50Var.c = true;
                            }
                            i50Var.b = true;
                        }
                        hcc hccVar3 = (hcc) i50Var.a;
                        if (i50Var.d == 2) {
                            int a2 = g3.a();
                            hccVar3.e(a2, g3);
                            ((hcc) i50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !i50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = up2.j(new nf1(a3, bArr4), false);
                                hs4 hs4Var4 = new hs4();
                                hs4Var4.r = wm7.n("video/x-flv");
                                hs4Var4.s = wm7.n("audio/mp4a-latm");
                                hs4Var4.k = j6.c;
                                hs4Var4.M = j6.b;
                                hs4Var4.O = j6.a;
                                hs4Var4.v = Collections.singletonList(bArr4);
                                n4c.v(hs4Var4, hccVar3);
                                i50Var.c = true;
                            } else if (i50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                hccVar3.e(a4, g3);
                                ((hcc) i50Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = n3aVar.b != j3 ? -this.m : 0L;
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
                    this.i = n3aVar.b != j3 ? -this.m : 0L;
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
        v68 v68Var = this.a;
        yd3 yd3Var = (yd3) db4Var;
        yd3Var.f(v68Var.a, 0, 3, false);
        v68Var.N(0);
        if (v68Var.D() == 4607062) {
            yd3Var.f(v68Var.a, 0, 2, false);
            v68Var.N(0);
            if ((v68Var.H() & uv7.Y3) == 0) {
                yd3Var.f(v68Var.a, 0, 4, false);
                v68Var.N(0);
                int m = v68Var.m();
                yd3Var.f = 0;
                yd3Var.a(m, false);
                yd3Var.f(v68Var.a, 0, 4, false);
                v68Var.N(0);
                if (v68Var.m() == 0) {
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
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.f = eb4Var;
    }

    public final v68 g(yd3 yd3Var) {
        int i = this.l;
        v68 v68Var = this.d;
        byte[] bArr = v68Var.a;
        if (i > bArr.length) {
            v68Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            v68Var.N(0);
        }
        v68Var.M(this.l);
        yd3Var.d(v68Var.a, 0, this.l, false);
        return v68Var;
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }
}
