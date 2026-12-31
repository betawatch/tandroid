// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class np4 implements w94 {
    public final h48 a = new h48(4);
    public final h48 b = new h48(9);
    public final h48 c = new h48(11);
    public final h48 d = new h48();
    public final oy9 e;
    public y94 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public x50 o;
    public epf p;

    public np4() {
        oy9 oy9Var = new oy9(new pq3());
        oy9Var.b = -9223372036854775807L;
        oy9Var.c = new long[0];
        oy9Var.d = new long[0];
        this.e = oy9Var;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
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
                h48 h48Var = this.b;
                if (!((ec3) x94Var).e(h48Var.a, 0, 9, true)) {
                    return -1;
                }
                h48Var.N(0);
                h48Var.O(4);
                int A = h48Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new x50(this.f.D1(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new epf(this.f.D1(9, 2));
                } else {
                    b = 2;
                }
                this.f.O0();
                this.j = h48Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((ec3) x94Var).j(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                h48 h48Var2 = this.c;
                if (!((ec3) x94Var).e(h48Var2.a, 0, 11, true)) {
                    return -1;
                }
                h48Var2.N(0);
                this.k = h48Var2.A();
                this.l = h48Var2.D();
                this.m = h48Var2.D();
                this.m = ((h48Var2.A() << 24) | this.m) * 1000;
                h48Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    une.a();
                    return 0;
                }
                boolean z6 = this.h;
                oy9 oy9Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (oy9Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((ec3) x94Var).j(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                h48 g = g((ec3) x94Var);
                                if (g.A() == 2 && "onMetaData".equals(oy9.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = oy9.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            oy9Var.b = (long) (doubleValue * 1000000.0d);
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
                                            oy9Var.c = new long[size];
                                            oy9Var.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    oy9Var.c = new long[0];
                                                    oy9Var.d = new long[0];
                                                    break;
                                                }
                                                oy9Var.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                oy9Var.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = oy9Var.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.S1(new ts5(j4, oy9Var.d, oy9Var.c));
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
                            epf epfVar = this.p;
                            h48 g2 = g((ec3) x94Var);
                            epfVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new tqe(loa.k(i5, "Video format not supported: "));
                            }
                            epfVar.g = i4;
                            if (i4 != 5) {
                                h48 h48Var3 = epfVar.b;
                                m8f m8fVar = (m8f) epfVar.a;
                                h48 h48Var4 = epfVar.c;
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
                                if (A3 == 0 && !epfVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    h48 h48Var5 = new h48(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    ge0 a = ge0.a(h48Var5);
                                    epfVar.d = a.b;
                                    pq4 pq4Var = new pq4();
                                    pq4Var.r = rj7.n("video/x-flv");
                                    pq4Var.s = rj7.n("video/avc");
                                    pq4Var.k = a.l;
                                    pq4Var.z = a.c;
                                    pq4Var.A = a.d;
                                    pq4Var.H = a.k;
                                    pq4Var.v = a.a;
                                    loa.t(pq4Var, m8fVar);
                                    epfVar.e = true;
                                } else if (A3 == 1 && epfVar.e) {
                                    int i10 = epfVar.g == 1 ? 1 : 0;
                                    if (epfVar.f || i10 != 0) {
                                        byte[] bArr3 = h48Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - epfVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, epfVar.d, h48Var4.a);
                                            h48Var4.N(0);
                                            int E = h48Var4.E();
                                            h48Var3.N(0);
                                            m8fVar.e(i, h48Var3);
                                            m8fVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((m8f) epfVar.a).a(j5, i10, i12, 0, null);
                                        epfVar.f = true;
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
                        x50 x50Var = this.o;
                        h48 g3 = g((ec3) x94Var);
                        m8f m8fVar2 = (m8f) x50Var.a;
                        if (x50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            x50Var.d = i13;
                            if (i13 == 2) {
                                int i14 = x50.e[(A4 >> 2) & 3];
                                pq4 pq4Var2 = new pq4();
                                pq4Var2.r = rj7.n("video/x-flv");
                                pq4Var2.s = rj7.n("audio/mpeg");
                                pq4Var2.M = 1;
                                pq4Var2.O = i14;
                                loa.t(pq4Var2, m8fVar2);
                                x50Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new tqe("Audio format not supported: " + x50Var.d);
                                }
                                pq4 pq4Var3 = new pq4();
                                pq4Var3.r = rj7.n("video/x-flv");
                                pq4Var3.s = rj7.n(str);
                                pq4Var3.M = 1;
                                pq4Var3.O = 8000;
                                loa.t(pq4Var3, m8fVar2);
                                x50Var.c = true;
                            }
                            x50Var.b = true;
                        }
                        m8f m8fVar3 = (m8f) x50Var.a;
                        if (x50Var.d == 2) {
                            int a2 = g3.a();
                            m8fVar3.e(a2, g3);
                            ((m8f) x50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !x50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                g1 j6 = rn2.j(new af1(a3, bArr4), false);
                                pq4 pq4Var4 = new pq4();
                                pq4Var4.r = rj7.n("video/x-flv");
                                pq4Var4.s = rj7.n("audio/mp4a-latm");
                                pq4Var4.k = j6.c;
                                pq4Var4.M = j6.b;
                                pq4Var4.O = j6.a;
                                pq4Var4.v = Collections.singletonList(bArr4);
                                loa.t(pq4Var4, m8fVar3);
                                x50Var.c = true;
                            } else if (x50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                m8fVar3.e(a4, g3);
                                ((m8f) x50Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = oy9Var.b != j3 ? -this.m : 0L;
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
                ((ec3) x94Var).j(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = oy9Var.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        h48 h48Var = this.a;
        ec3 ec3Var = (ec3) x94Var;
        ec3Var.f(h48Var.a, 0, 3, false);
        h48Var.N(0);
        if (h48Var.D() == 4607062) {
            ec3Var.f(h48Var.a, 0, 2, false);
            h48Var.N(0);
            if ((h48Var.H() & ws7.Y3) == 0) {
                ec3Var.f(h48Var.a, 0, 4, false);
                h48Var.N(0);
                int m = h48Var.m();
                ec3Var.f = 0;
                ec3Var.a(m, false);
                ec3Var.f(h48Var.a, 0, 4, false);
                h48Var.N(0);
                if (h48Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // w94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.f = y94Var;
    }

    public final h48 g(ec3 ec3Var) {
        int i = this.l;
        h48 h48Var = this.d;
        byte[] bArr = h48Var.a;
        if (i > bArr.length) {
            h48Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            h48Var.N(0);
        }
        h48Var.M(this.l);
        ec3Var.e(h48Var.a, 0, this.l, false);
        return h48Var;
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
