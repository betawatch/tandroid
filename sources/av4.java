// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class av4 implements pe4 {
    public final jd8 a = new jd8(4);
    public final jd8 b = new jd8(9);
    public final jd8 c = new jd8(11);
    public final jd8 d = new jd8();
    public final dba e;
    public re4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public t50 o;
    public c1d p;

    public av4() {
        dba dbaVar = new dba(new eu3());
        dbaVar.b = -9223372036854775807L;
        dbaVar.c = new long[0];
        dbaVar.d = new long[0];
        this.e = dbaVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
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
                jd8 jd8Var = this.b;
                if (!((tf3) qe4Var).f(jd8Var.a, 0, 9, true)) {
                    return -1;
                }
                jd8Var.N(0);
                jd8Var.O(4);
                int A = jd8Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new t50(this.f.I1(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new c1d(this.f.I1(9, 2));
                } else {
                    b = 2;
                }
                this.f.E0();
                this.j = jd8Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((tf3) qe4Var).h(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                jd8 jd8Var2 = this.c;
                if (!((tf3) qe4Var).f(jd8Var2.a, 0, 11, true)) {
                    return -1;
                }
                jd8Var2.N(0);
                this.k = jd8Var2.A();
                this.l = jd8Var2.D();
                this.m = jd8Var2.D();
                this.m = ((jd8Var2.A() << 24) | this.m) * 1000;
                jd8Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    wzb.a();
                    return 0;
                }
                boolean z6 = this.h;
                dba dbaVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (dbaVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((tf3) qe4Var).h(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                jd8 g = g((tf3) qe4Var);
                                if (g.A() == 2 && "onMetaData".equals(dba.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = dba.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            dbaVar.b = (long) (doubleValue * 1000000.0d);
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
                                            dbaVar.c = new long[size];
                                            dbaVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    dbaVar.c = new long[0];
                                                    dbaVar.d = new long[0];
                                                    break;
                                                }
                                                dbaVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                dbaVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = dbaVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.S1(new s06(j4, dbaVar.d, dbaVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.S1(new ke0(-9223372036854775807L));
                                this.n = true;
                            }
                            c1d c1dVar = this.p;
                            jd8 g2 = g((tf3) qe4Var);
                            c1dVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new b2c(le9.l(i5, "Video format not supported: "));
                            }
                            c1dVar.g = i4;
                            if (i4 != 5) {
                                jd8 jd8Var3 = c1dVar.b;
                                rkc rkcVar = (rkc) c1dVar.a;
                                jd8 jd8Var4 = c1dVar.c;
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
                                if (A3 == 0 && !c1dVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    jd8 jd8Var5 = new jd8(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    ge0 a = ge0.a(jd8Var5);
                                    c1dVar.d = a.b;
                                    dw4 dw4Var = new dw4();
                                    dw4Var.r = ns7.n("video/x-flv");
                                    dw4Var.s = ns7.n("video/avc");
                                    dw4Var.k = a.l;
                                    dw4Var.z = a.c;
                                    dw4Var.A = a.d;
                                    dw4Var.H = a.k;
                                    dw4Var.v = a.a;
                                    cyb.t(dw4Var, rkcVar);
                                    c1dVar.e = true;
                                } else if (A3 == 1 && c1dVar.e) {
                                    int i10 = c1dVar.g == 1 ? 1 : 0;
                                    if (c1dVar.f || i10 != 0) {
                                        byte[] bArr3 = jd8Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - c1dVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, c1dVar.d, jd8Var4.a);
                                            jd8Var4.N(0);
                                            int E = jd8Var4.E();
                                            jd8Var3.N(0);
                                            rkcVar.e(i, jd8Var3);
                                            rkcVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((rkc) c1dVar.a).a(j5, i10, i12, 0, null);
                                        c1dVar.f = true;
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
                            this.f.S1(new ke0(-9223372036854775807L));
                            this.n = true;
                        }
                        t50 t50Var = this.o;
                        jd8 g3 = g((tf3) qe4Var);
                        rkc rkcVar2 = (rkc) t50Var.a;
                        if (t50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            t50Var.d = i13;
                            if (i13 == 2) {
                                int i14 = t50.e[(A4 >> 2) & 3];
                                dw4 dw4Var2 = new dw4();
                                dw4Var2.r = ns7.n("video/x-flv");
                                dw4Var2.s = ns7.n("audio/mpeg");
                                dw4Var2.M = 1;
                                dw4Var2.O = i14;
                                cyb.t(dw4Var2, rkcVar2);
                                t50Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new b2c("Audio format not supported: " + t50Var.d);
                                }
                                dw4 dw4Var3 = new dw4();
                                dw4Var3.r = ns7.n("video/x-flv");
                                dw4Var3.s = ns7.n(str);
                                dw4Var3.M = 1;
                                dw4Var3.O = 8000;
                                cyb.t(dw4Var3, rkcVar2);
                                t50Var.c = true;
                            }
                            t50Var.b = true;
                        }
                        rkc rkcVar3 = (rkc) t50Var.a;
                        if (t50Var.d == 2) {
                            int a2 = g3.a();
                            rkcVar3.e(a2, g3);
                            ((rkc) t50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !t50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                g1 j6 = yq2.j(new eg1(a3, bArr4), false);
                                dw4 dw4Var4 = new dw4();
                                dw4Var4.r = ns7.n("video/x-flv");
                                dw4Var4.s = ns7.n("audio/mp4a-latm");
                                dw4Var4.k = j6.c;
                                dw4Var4.M = j6.b;
                                dw4Var4.O = j6.a;
                                dw4Var4.v = Collections.singletonList(bArr4);
                                cyb.t(dw4Var4, rkcVar3);
                                t50Var.c = true;
                            } else if (t50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                rkcVar3.e(a4, g3);
                                ((rkc) t50Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = dbaVar.b != j3 ? -this.m : 0L;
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
                ((tf3) qe4Var).h(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = dbaVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        jd8 jd8Var = this.a;
        tf3 tf3Var = (tf3) qe4Var;
        tf3Var.l(jd8Var.a, 0, 3, false);
        jd8Var.N(0);
        if (jd8Var.D() == 4607062) {
            tf3Var.l(jd8Var.a, 0, 2, false);
            jd8Var.N(0);
            if ((jd8Var.H() & v18.Y3) == 0) {
                tf3Var.l(jd8Var.a, 0, 4, false);
                jd8Var.N(0);
                int m = jd8Var.m();
                tf3Var.f = 0;
                tf3Var.a(m, false);
                tf3Var.l(jd8Var.a, 0, 4, false);
                jd8Var.N(0);
                if (jd8Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // pe4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.f = re4Var;
    }

    public final jd8 g(tf3 tf3Var) {
        int i = this.l;
        jd8 jd8Var = this.d;
        byte[] bArr = jd8Var.a;
        if (i > bArr.length) {
            jd8Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            jd8Var.N(0);
        }
        jd8Var.M(this.l);
        tf3Var.f(jd8Var.a, 0, this.l, false);
        return jd8Var;
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
