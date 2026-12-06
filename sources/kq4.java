// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kq4 implements ia4 {
    public final r48 a = new r48(4);
    public final r48 b = new r48(9);
    public final r48 c = new r48(11);
    public final r48 d = new r48();
    public final p1a e;
    public ka4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public c50 o;
    public goc p;

    public kq4() {
        p1a p1aVar = new p1a(new wq3());
        p1aVar.b = -9223372036854775807L;
        p1aVar.c = new long[0];
        p1aVar.d = new long[0];
        this.e = p1aVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ja4 ja4Var, z21 z21Var) {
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
                r48 r48Var = this.b;
                if (!((hd3) ja4Var).c(r48Var.a, 0, 9, true)) {
                    return -1;
                }
                r48Var.N(0);
                r48Var.O(4);
                int A = r48Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new c50(this.f.a0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new goc(this.f.a0(9, 2));
                } else {
                    b = 2;
                }
                this.f.B();
                this.j = r48Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((hd3) ja4Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                r48 r48Var2 = this.c;
                if (!((hd3) ja4Var).c(r48Var2.a, 0, 11, true)) {
                    return -1;
                }
                r48Var2.N(0);
                this.k = r48Var2.A();
                this.l = r48Var2.D();
                this.m = r48Var2.D();
                this.m = ((r48Var2.A() << 24) | this.m) * 1000;
                r48Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    fpb.b();
                    return 0;
                }
                boolean z6 = this.h;
                p1a p1aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (p1aVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((hd3) ja4Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                r48 g = g((hd3) ja4Var);
                                if (g.A() == 2 && "onMetaData".equals(p1a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = p1a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            p1aVar.b = (long) (doubleValue * 1000000.0d);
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
                                            p1aVar.c = new long[size];
                                            p1aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    p1aVar.c = new long[0];
                                                    p1aVar.d = new long[0];
                                                    break;
                                                }
                                                p1aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                p1aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = p1aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.l0(new ut5(j4, p1aVar.d, p1aVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.l0(new td0(-9223372036854775807L));
                                this.n = true;
                            }
                            goc gocVar = this.p;
                            r48 g2 = g((hd3) ja4Var);
                            gocVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new krb(to9.k(i5, "Video format not supported: "));
                            }
                            gocVar.g = i4;
                            if (i4 != 5) {
                                r48 r48Var3 = gocVar.b;
                                p9c p9cVar = (p9c) gocVar.a;
                                r48 r48Var4 = gocVar.c;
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
                                if (A3 == 0 && !gocVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    r48 r48Var5 = new r48(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    pd0 a = pd0.a(r48Var5);
                                    gocVar.d = a.b;
                                    nr4 nr4Var = new nr4();
                                    nr4Var.r = al7.n("video/x-flv");
                                    nr4Var.s = al7.n("video/avc");
                                    nr4Var.k = a.l;
                                    nr4Var.z = a.c;
                                    nr4Var.A = a.d;
                                    nr4Var.H = a.k;
                                    nr4Var.v = a.a;
                                    pvb.v(nr4Var, p9cVar);
                                    gocVar.e = true;
                                } else if (A3 == 1 && gocVar.e) {
                                    int i10 = gocVar.g == 1 ? 1 : 0;
                                    if (gocVar.f || i10 != 0) {
                                        byte[] bArr3 = r48Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - gocVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, gocVar.d, r48Var4.a);
                                            r48Var4.N(0);
                                            int E = r48Var4.E();
                                            r48Var3.N(0);
                                            p9cVar.e(i, r48Var3);
                                            p9cVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((p9c) gocVar.a).a(j5, i10, i12, 0, null);
                                        gocVar.f = true;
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
                            this.f.l0(new td0(-9223372036854775807L));
                            this.n = true;
                        }
                        c50 c50Var = this.o;
                        r48 g3 = g((hd3) ja4Var);
                        p9c p9cVar2 = (p9c) c50Var.a;
                        if (c50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            c50Var.d = i13;
                            if (i13 == 2) {
                                int i14 = c50.e[(A4 >> 2) & 3];
                                nr4 nr4Var2 = new nr4();
                                nr4Var2.r = al7.n("video/x-flv");
                                nr4Var2.s = al7.n("audio/mpeg");
                                nr4Var2.M = 1;
                                nr4Var2.O = i14;
                                pvb.v(nr4Var2, p9cVar2);
                                c50Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new krb("Audio format not supported: " + c50Var.d);
                                }
                                nr4 nr4Var3 = new nr4();
                                nr4Var3.r = al7.n("video/x-flv");
                                nr4Var3.s = al7.n(str);
                                nr4Var3.M = 1;
                                nr4Var3.O = 8000;
                                pvb.v(nr4Var3, p9cVar2);
                                c50Var.c = true;
                            }
                            c50Var.b = true;
                        }
                        p9c p9cVar3 = (p9c) c50Var.a;
                        if (c50Var.d == 2) {
                            int a2 = g3.a();
                            p9cVar3.e(a2, g3);
                            ((p9c) c50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !c50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = dp2.j(new ef1(a3, bArr4), false);
                                nr4 nr4Var4 = new nr4();
                                nr4Var4.r = al7.n("video/x-flv");
                                nr4Var4.s = al7.n("audio/mp4a-latm");
                                nr4Var4.k = j6.c;
                                nr4Var4.M = j6.b;
                                nr4Var4.O = j6.a;
                                nr4Var4.v = Collections.singletonList(bArr4);
                                pvb.v(nr4Var4, p9cVar3);
                                c50Var.c = true;
                            } else if (c50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                p9cVar3.e(a4, g3);
                                ((p9c) c50Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = p1aVar.b != j3 ? -this.m : 0L;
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
                ((hd3) ja4Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = p1aVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        r48 r48Var = this.a;
        hd3 hd3Var = (hd3) ja4Var;
        hd3Var.d(r48Var.a, 0, 3, false);
        r48Var.N(0);
        if (r48Var.D() == 4607062) {
            hd3Var.d(r48Var.a, 0, 2, false);
            r48Var.N(0);
            if ((r48Var.H() & yt7.Y3) == 0) {
                hd3Var.d(r48Var.a, 0, 4, false);
                r48Var.N(0);
                int m = r48Var.m();
                hd3Var.f = 0;
                hd3Var.a(m, false);
                hd3Var.d(r48Var.a, 0, 4, false);
                r48Var.N(0);
                if (r48Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ia4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.f = ka4Var;
    }

    public final r48 g(hd3 hd3Var) {
        int i = this.l;
        r48 r48Var = this.d;
        byte[] bArr = r48Var.a;
        if (i > bArr.length) {
            r48Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            r48Var.N(0);
        }
        r48Var.M(this.l);
        hd3Var.c(r48Var.a, 0, this.l, false);
        return r48Var;
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
