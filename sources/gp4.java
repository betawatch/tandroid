// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gp4 implements l94 {
    public final m28 a = new m28(4);
    public final m28 b = new m28(9);
    public final m28 c = new m28(11);
    public final m28 d = new m28();
    public final gz9 e;
    public n94 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public j40 o;
    public llc p;

    public gp4() {
        gz9 gz9Var = new gz9(new wp3());
        gz9Var.b = -9223372036854775807L;
        gz9Var.c = new long[0];
        gz9Var.d = new long[0];
        this.e = gz9Var;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // l94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(m94 m94Var, h21 h21Var) {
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
                m28 m28Var = this.b;
                if (!((ic3) m94Var).c(m28Var.a, 0, 9, true)) {
                    return -1;
                }
                m28Var.N(0);
                m28Var.O(4);
                int A = m28Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new j40(this.f.c0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new llc(this.f.c0(9, 2));
                } else {
                    b = 2;
                }
                this.f.B();
                this.j = m28Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((ic3) m94Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                m28 m28Var2 = this.c;
                if (!((ic3) m94Var).c(m28Var2.a, 0, 11, true)) {
                    return -1;
                }
                m28Var2.N(0);
                this.k = m28Var2.A();
                this.l = m28Var2.D();
                this.m = m28Var2.D();
                this.m = ((m28Var2.A() << 24) | this.m) * 1000;
                m28Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    qmb.c();
                    return 0;
                }
                boolean z6 = this.h;
                gz9 gz9Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (gz9Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((ic3) m94Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                m28 g = g((ic3) m94Var);
                                if (g.A() == 2 && "onMetaData".equals(gz9.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = gz9.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            gz9Var.b = (long) (doubleValue * 1000000.0d);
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
                                            gz9Var.c = new long[size];
                                            gz9Var.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    gz9Var.c = new long[0];
                                                    gz9Var.d = new long[0];
                                                    break;
                                                }
                                                gz9Var.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                gz9Var.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = gz9Var.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.f0(new ls5(j4, gz9Var.d, gz9Var.c));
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
                            llc llcVar = this.p;
                            m28 g2 = g((ic3) m94Var);
                            llcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new wob(mm9.j(i5, "Video format not supported: "));
                            }
                            llcVar.g = i4;
                            if (i4 != 5) {
                                m28 m28Var3 = llcVar.b;
                                a7c a7cVar = (a7c) llcVar.a;
                                m28 m28Var4 = llcVar.c;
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
                                if (A3 == 0 && !llcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    m28 m28Var5 = new m28(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    wc0 a = wc0.a(m28Var5);
                                    llcVar.d = a.b;
                                    jq4 jq4Var = new jq4();
                                    jq4Var.r = pj7.n("video/x-flv");
                                    jq4Var.s = pj7.n("video/avc");
                                    jq4Var.k = a.l;
                                    jq4Var.z = a.c;
                                    jq4Var.A = a.d;
                                    jq4Var.H = a.k;
                                    jq4Var.v = a.a;
                                    nsb.w(jq4Var, a7cVar);
                                    llcVar.e = true;
                                } else if (A3 == 1 && llcVar.e) {
                                    int i10 = llcVar.g == 1 ? 1 : 0;
                                    if (llcVar.f || i10 != 0) {
                                        byte[] bArr3 = m28Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - llcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, llcVar.d, m28Var4.a);
                                            m28Var4.N(0);
                                            int E = m28Var4.E();
                                            m28Var3.N(0);
                                            a7cVar.e(i, m28Var3);
                                            a7cVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((a7c) llcVar.a).a(j5, i10, i12, 0, null);
                                        llcVar.f = true;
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
                        m28 g3 = g((ic3) m94Var);
                        a7c a7cVar2 = (a7c) j40Var.a;
                        if (j40Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            j40Var.d = i13;
                            if (i13 == 2) {
                                int i14 = j40.e[(A4 >> 2) & 3];
                                jq4 jq4Var2 = new jq4();
                                jq4Var2.r = pj7.n("video/x-flv");
                                jq4Var2.s = pj7.n("audio/mpeg");
                                jq4Var2.M = 1;
                                jq4Var2.O = i14;
                                nsb.w(jq4Var2, a7cVar2);
                                j40Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new wob("Audio format not supported: " + j40Var.d);
                                }
                                jq4 jq4Var3 = new jq4();
                                jq4Var3.r = pj7.n("video/x-flv");
                                jq4Var3.s = pj7.n(str);
                                jq4Var3.M = 1;
                                jq4Var3.O = 8000;
                                nsb.w(jq4Var3, a7cVar2);
                                j40Var.c = true;
                            }
                            j40Var.b = true;
                        }
                        a7c a7cVar3 = (a7c) j40Var.a;
                        if (j40Var.d == 2) {
                            int a2 = g3.a();
                            a7cVar3.e(a2, g3);
                            ((a7c) j40Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !j40Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = lo2.j(new ne1(a3, bArr4), false);
                                jq4 jq4Var4 = new jq4();
                                jq4Var4.r = pj7.n("video/x-flv");
                                jq4Var4.s = pj7.n("audio/mp4a-latm");
                                jq4Var4.k = j6.c;
                                jq4Var4.M = j6.b;
                                jq4Var4.O = j6.a;
                                jq4Var4.v = Collections.singletonList(bArr4);
                                nsb.w(jq4Var4, a7cVar3);
                                j40Var.c = true;
                            } else if (j40Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                a7cVar3.e(a4, g3);
                                ((a7c) j40Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = gz9Var.b != j3 ? -this.m : 0L;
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
                ((ic3) m94Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = gz9Var.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        m28 m28Var = this.a;
        ic3 ic3Var = (ic3) m94Var;
        ic3Var.d(m28Var.a, 0, 3, false);
        m28Var.N(0);
        if (m28Var.D() == 4607062) {
            ic3Var.d(m28Var.a, 0, 2, false);
            m28Var.N(0);
            if ((m28Var.H() & nr7.Y3) == 0) {
                ic3Var.d(m28Var.a, 0, 4, false);
                m28Var.N(0);
                int m = m28Var.m();
                ic3Var.f = 0;
                ic3Var.a(m, false);
                ic3Var.d(m28Var.a, 0, 4, false);
                m28Var.N(0);
                if (m28Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // l94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        this.f = n94Var;
    }

    public final m28 g(ic3 ic3Var) {
        int i = this.l;
        m28 m28Var = this.d;
        byte[] bArr = m28Var.a;
        if (i > bArr.length) {
            m28Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            m28Var.N(0);
        }
        m28Var.M(this.l);
        ic3Var.c(m28Var.a, 0, this.l, false);
        return m28Var;
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }
}
