// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oq4 implements la4 {
    public final o58 a = new o58(4);
    public final o58 b = new o58(9);
    public final o58 c = new o58(11);
    public final o58 d = new o58();
    public final b2a e;
    public na4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public h50 o;
    public qoc p;

    public oq4() {
        b2a b2aVar = new b2a(new yq3());
        b2aVar.b = -9223372036854775807L;
        b2aVar.c = new long[0];
        b2aVar.d = new long[0];
        this.e = b2aVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ma4 ma4Var, e31 e31Var) {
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
                o58 o58Var = this.b;
                if (!((kd3) ma4Var).c(o58Var.a, 0, 9, true)) {
                    return -1;
                }
                o58Var.N(0);
                o58Var.O(4);
                int A = o58Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new h50(this.f.o0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new qoc(this.f.o0(9, 2));
                } else {
                    b = 2;
                }
                this.f.B();
                this.j = o58Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((kd3) ma4Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                o58 o58Var2 = this.c;
                if (!((kd3) ma4Var).c(o58Var2.a, 0, 11, true)) {
                    return -1;
                }
                o58Var2.N(0);
                this.k = o58Var2.A();
                this.l = o58Var2.D();
                this.m = o58Var2.D();
                this.m = ((o58Var2.A() << 24) | this.m) * 1000;
                o58Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    xpb.b();
                    return 0;
                }
                boolean z6 = this.h;
                b2a b2aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (b2aVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((kd3) ma4Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                o58 g = g((kd3) ma4Var);
                                if (g.A() == 2 && "onMetaData".equals(b2a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = b2a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            b2aVar.b = (long) (doubleValue * 1000000.0d);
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
                                            b2aVar.c = new long[size];
                                            b2aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    b2aVar.c = new long[0];
                                                    b2aVar.d = new long[0];
                                                    break;
                                                }
                                                b2aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                b2aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = b2aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.Q0(new xu5(j4, b2aVar.d, b2aVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.Q0(new yd0(-9223372036854775807L));
                                this.n = true;
                            }
                            qoc qocVar = this.p;
                            o58 g2 = g((kd3) ma4Var);
                            qocVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new bsb(gp9.k(i5, "Video format not supported: "));
                            }
                            qocVar.g = i4;
                            if (i4 != 5) {
                                o58 o58Var3 = qocVar.b;
                                dac dacVar = (dac) qocVar.a;
                                o58 o58Var4 = qocVar.c;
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
                                if (A3 == 0 && !qocVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    o58 o58Var5 = new o58(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    ud0 a = ud0.a(o58Var5);
                                    qocVar.d = a.b;
                                    rr4 rr4Var = new rr4();
                                    rr4Var.r = tl7.n("video/x-flv");
                                    rr4Var.s = tl7.n("video/avc");
                                    rr4Var.k = a.l;
                                    rr4Var.z = a.c;
                                    rr4Var.A = a.d;
                                    rr4Var.H = a.k;
                                    rr4Var.v = a.a;
                                    gwb.v(rr4Var, dacVar);
                                    qocVar.e = true;
                                } else if (A3 == 1 && qocVar.e) {
                                    int i10 = qocVar.g == 1 ? 1 : 0;
                                    if (qocVar.f || i10 != 0) {
                                        byte[] bArr3 = o58Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - qocVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, qocVar.d, o58Var4.a);
                                            o58Var4.N(0);
                                            int E = o58Var4.E();
                                            o58Var3.N(0);
                                            dacVar.e(i, o58Var3);
                                            dacVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((dac) qocVar.a).a(j5, i10, i12, 0, null);
                                        qocVar.f = true;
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
                            this.f.Q0(new yd0(-9223372036854775807L));
                            this.n = true;
                        }
                        h50 h50Var = this.o;
                        o58 g3 = g((kd3) ma4Var);
                        dac dacVar2 = (dac) h50Var.a;
                        if (h50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            h50Var.d = i13;
                            if (i13 == 2) {
                                int i14 = h50.e[(A4 >> 2) & 3];
                                rr4 rr4Var2 = new rr4();
                                rr4Var2.r = tl7.n("video/x-flv");
                                rr4Var2.s = tl7.n("audio/mpeg");
                                rr4Var2.M = 1;
                                rr4Var2.O = i14;
                                gwb.v(rr4Var2, dacVar2);
                                h50Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new bsb("Audio format not supported: " + h50Var.d);
                                }
                                rr4 rr4Var3 = new rr4();
                                rr4Var3.r = tl7.n("video/x-flv");
                                rr4Var3.s = tl7.n(str);
                                rr4Var3.M = 1;
                                rr4Var3.O = 8000;
                                gwb.v(rr4Var3, dacVar2);
                                h50Var.c = true;
                            }
                            h50Var.b = true;
                        }
                        dac dacVar3 = (dac) h50Var.a;
                        if (h50Var.d == 2) {
                            int a2 = g3.a();
                            dacVar3.e(a2, g3);
                            ((dac) h50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !h50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = ip2.j(new jf1(a3, bArr4), false);
                                rr4 rr4Var4 = new rr4();
                                rr4Var4.r = tl7.n("video/x-flv");
                                rr4Var4.s = tl7.n("audio/mp4a-latm");
                                rr4Var4.k = j6.c;
                                rr4Var4.M = j6.b;
                                rr4Var4.O = j6.a;
                                rr4Var4.v = Collections.singletonList(bArr4);
                                gwb.v(rr4Var4, dacVar3);
                                h50Var.c = true;
                            } else if (h50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                dacVar3.e(a4, g3);
                                ((dac) h50Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = b2aVar.b != j3 ? -this.m : 0L;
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
                ((kd3) ma4Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = b2aVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        o58 o58Var = this.a;
        kd3 kd3Var = (kd3) ma4Var;
        kd3Var.d(o58Var.a, 0, 3, false);
        o58Var.N(0);
        if (o58Var.D() == 4607062) {
            kd3Var.d(o58Var.a, 0, 2, false);
            o58Var.N(0);
            if ((o58Var.H() & ru7.Y3) == 0) {
                kd3Var.d(o58Var.a, 0, 4, false);
                o58Var.N(0);
                int m = o58Var.m();
                kd3Var.f = 0;
                kd3Var.a(m, false);
                kd3Var.d(o58Var.a, 0, 4, false);
                o58Var.N(0);
                if (o58Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // la4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.f = na4Var;
    }

    public final o58 g(kd3 kd3Var) {
        int i = this.l;
        o58 o58Var = this.d;
        byte[] bArr = o58Var.a;
        if (i > bArr.length) {
            o58Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            o58Var.N(0);
        }
        o58Var.M(this.l);
        kd3Var.c(o58Var.a, 0, this.l, false);
        return o58Var;
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
