// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class fp4 implements k94 {
    public final n28 a = new n28(4);
    public final n28 b = new n28(9);
    public final n28 c = new n28(11);
    public final n28 d = new n28();
    public final hz9 e;
    public m94 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public j40 o;
    public plc p;

    public fp4() {
        hz9 hz9Var = new hz9(new vp3());
        hz9Var.b = -9223372036854775807L;
        hz9Var.c = new long[0];
        hz9Var.d = new long[0];
        this.e = hz9Var;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(l94 l94Var, h21 h21Var) {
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
                n28 n28Var = this.b;
                if (!((ic3) l94Var).c(n28Var.a, 0, 9, true)) {
                    return -1;
                }
                n28Var.N(0);
                n28Var.O(4);
                int A = n28Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new j40(this.f.c0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new plc(this.f.c0(9, 2));
                } else {
                    b = 2;
                }
                this.f.B();
                this.j = n28Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((ic3) l94Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                n28 n28Var2 = this.c;
                if (!((ic3) l94Var).c(n28Var2.a, 0, 11, true)) {
                    return -1;
                }
                n28Var2.N(0);
                this.k = n28Var2.A();
                this.l = n28Var2.D();
                this.m = n28Var2.D();
                this.m = ((n28Var2.A() << 24) | this.m) * 1000;
                n28Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    rmb.c();
                    return 0;
                }
                boolean z6 = this.h;
                hz9 hz9Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (hz9Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((ic3) l94Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                n28 g = g((ic3) l94Var);
                                if (g.A() == 2 && "onMetaData".equals(hz9.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = hz9.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            hz9Var.b = (long) (doubleValue * 1000000.0d);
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
                                            hz9Var.c = new long[size];
                                            hz9Var.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    hz9Var.c = new long[0];
                                                    hz9Var.d = new long[0];
                                                    break;
                                                }
                                                hz9Var.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                hz9Var.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = hz9Var.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.f0(new ks5(j4, hz9Var.d, hz9Var.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.f0(new ad0(-9223372036854775807L));
                                this.n = true;
                            }
                            plc plcVar = this.p;
                            n28 g2 = g((ic3) l94Var);
                            plcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new xob(nm9.j(i5, "Video format not supported: "));
                            }
                            plcVar.g = i4;
                            if (i4 != 5) {
                                n28 n28Var3 = plcVar.b;
                                c7c c7cVar = (c7c) plcVar.a;
                                n28 n28Var4 = plcVar.c;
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
                                if (A3 == 0 && !plcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    n28 n28Var5 = new n28(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    wc0 a = wc0.a(n28Var5);
                                    plcVar.d = a.b;
                                    iq4 iq4Var = new iq4();
                                    iq4Var.r = pj7.n("video/x-flv");
                                    iq4Var.s = pj7.n("video/avc");
                                    iq4Var.k = a.l;
                                    iq4Var.z = a.c;
                                    iq4Var.A = a.d;
                                    iq4Var.H = a.k;
                                    iq4Var.v = a.a;
                                    psb.w(iq4Var, c7cVar);
                                    plcVar.e = true;
                                } else if (A3 == 1 && plcVar.e) {
                                    int i10 = plcVar.g == 1 ? 1 : 0;
                                    if (plcVar.f || i10 != 0) {
                                        byte[] bArr3 = n28Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - plcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, plcVar.d, n28Var4.a);
                                            n28Var4.N(0);
                                            int E = n28Var4.E();
                                            n28Var3.N(0);
                                            c7cVar.e(i, n28Var3);
                                            c7cVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((c7c) plcVar.a).a(j5, i10, i12, 0, null);
                                        plcVar.f = true;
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
                            this.f.f0(new ad0(-9223372036854775807L));
                            this.n = true;
                        }
                        j40 j40Var = this.o;
                        n28 g3 = g((ic3) l94Var);
                        c7c c7cVar2 = (c7c) j40Var.a;
                        if (j40Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            j40Var.d = i13;
                            if (i13 == 2) {
                                int i14 = j40.e[(A4 >> 2) & 3];
                                iq4 iq4Var2 = new iq4();
                                iq4Var2.r = pj7.n("video/x-flv");
                                iq4Var2.s = pj7.n("audio/mpeg");
                                iq4Var2.M = 1;
                                iq4Var2.O = i14;
                                psb.w(iq4Var2, c7cVar2);
                                j40Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new xob("Audio format not supported: " + j40Var.d);
                                }
                                iq4 iq4Var3 = new iq4();
                                iq4Var3.r = pj7.n("video/x-flv");
                                iq4Var3.s = pj7.n(str);
                                iq4Var3.M = 1;
                                iq4Var3.O = 8000;
                                psb.w(iq4Var3, c7cVar2);
                                j40Var.c = true;
                            }
                            j40Var.b = true;
                        }
                        c7c c7cVar3 = (c7c) j40Var.a;
                        if (j40Var.d == 2) {
                            int a2 = g3.a();
                            c7cVar3.e(a2, g3);
                            ((c7c) j40Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !j40Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = lo2.j(new ne1(a3, bArr4), false);
                                iq4 iq4Var4 = new iq4();
                                iq4Var4.r = pj7.n("video/x-flv");
                                iq4Var4.s = pj7.n("audio/mp4a-latm");
                                iq4Var4.k = j6.c;
                                iq4Var4.M = j6.b;
                                iq4Var4.O = j6.a;
                                iq4Var4.v = Collections.singletonList(bArr4);
                                psb.w(iq4Var4, c7cVar3);
                                j40Var.c = true;
                            } else if (j40Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                c7cVar3.e(a4, g3);
                                ((c7c) j40Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = hz9Var.b != j3 ? -this.m : 0L;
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
                ((ic3) l94Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = hz9Var.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        n28 n28Var = this.a;
        ic3 ic3Var = (ic3) l94Var;
        ic3Var.d(n28Var.a, 0, 3, false);
        n28Var.N(0);
        if (n28Var.D() == 4607062) {
            ic3Var.d(n28Var.a, 0, 2, false);
            n28Var.N(0);
            if ((n28Var.H() & or7.Y3) == 0) {
                ic3Var.d(n28Var.a, 0, 4, false);
                n28Var.N(0);
                int m = n28Var.m();
                ic3Var.f = 0;
                ic3Var.a(m, false);
                ic3Var.d(n28Var.a, 0, 4, false);
                n28Var.N(0);
                if (n28Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // k94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // k94
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        this.f = m94Var;
    }

    public final n28 g(ic3 ic3Var) {
        int i = this.l;
        n28 n28Var = this.d;
        byte[] bArr = n28Var.a;
        if (i > bArr.length) {
            n28Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            n28Var.N(0);
        }
        n28Var.M(this.l);
        ic3Var.c(n28Var.a, 0, this.l, false);
        return n28Var;
    }

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
