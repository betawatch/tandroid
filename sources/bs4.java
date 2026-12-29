// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bs4 implements xb4 {
    public final r88 a = new r88(4);
    public final r88 b = new r88(9);
    public final r88 c = new r88(11);
    public final r88 d = new r88();
    public final m4a e;
    public zb4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public c60 o;
    public bhf p;

    public bs4() {
        m4a m4aVar = new m4a(new fs3());
        m4aVar.b = -9223372036854775807L;
        m4aVar.c = new long[0];
        m4aVar.d = new long[0];
        this.e = m4aVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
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
                r88 r88Var = this.b;
                if (!((td3) yb4Var).g(r88Var.a, 0, 9, true)) {
                    return -1;
                }
                r88Var.N(0);
                r88Var.O(4);
                int A = r88Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new c60(this.f.Z0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new bhf(this.f.Z0(9, 2));
                } else {
                    b = 2;
                }
                this.f.z0();
                this.j = r88Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((td3) yb4Var).h(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                r88 r88Var2 = this.c;
                if (!((td3) yb4Var).g(r88Var2.a, 0, 11, true)) {
                    return -1;
                }
                r88Var2.N(0);
                this.k = r88Var2.A();
                this.l = r88Var2.D();
                this.m = r88Var2.D();
                this.m = ((r88Var2.A() << 24) | this.m) * 1000;
                r88Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    rfe.a();
                    return 0;
                }
                boolean z6 = this.h;
                m4a m4aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (m4aVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((td3) yb4Var).h(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                r88 g = g((td3) yb4Var);
                                if (g.A() == 2 && "onMetaData".equals(m4a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = m4a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            m4aVar.b = (long) (doubleValue * 1000000.0d);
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
                                            m4aVar.c = new long[size];
                                            m4aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    m4aVar.c = new long[0];
                                                    m4aVar.d = new long[0];
                                                    break;
                                                }
                                                m4aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                m4aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = m4aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.h1(new dw5(j4, m4aVar.d, m4aVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.h1(new pe0(-9223372036854775807L));
                                this.n = true;
                            }
                            bhf bhfVar = this.p;
                            r88 g2 = g((td3) yb4Var);
                            bhfVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new qhe(mob.j(i5, "Video format not supported: "));
                            }
                            bhfVar.g = i4;
                            if (i4 != 5) {
                                r88 r88Var3 = bhfVar.b;
                                e0f e0fVar = (e0f) bhfVar.a;
                                r88 r88Var4 = bhfVar.c;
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
                                if (A3 == 0 && !bhfVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    r88 r88Var5 = new r88(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    le0 a = le0.a(r88Var5);
                                    bhfVar.d = a.b;
                                    dt4 dt4Var = new dt4();
                                    dt4Var.r = xn7.n("video/x-flv");
                                    dt4Var.s = xn7.n("video/avc");
                                    dt4Var.k = a.l;
                                    dt4Var.z = a.c;
                                    dt4Var.A = a.d;
                                    dt4Var.H = a.k;
                                    dt4Var.v = a.a;
                                    mob.u(dt4Var, e0fVar);
                                    bhfVar.e = true;
                                } else if (A3 == 1 && bhfVar.e) {
                                    int i10 = bhfVar.g == 1 ? 1 : 0;
                                    if (bhfVar.f || i10 != 0) {
                                        byte[] bArr3 = r88Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - bhfVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, bhfVar.d, r88Var4.a);
                                            r88Var4.N(0);
                                            int E = r88Var4.E();
                                            r88Var3.N(0);
                                            e0fVar.e(i, r88Var3);
                                            e0fVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((e0f) bhfVar.a).a(j5, i10, i12, 0, null);
                                        bhfVar.f = true;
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
                            this.f.h1(new pe0(-9223372036854775807L));
                            this.n = true;
                        }
                        c60 c60Var = this.o;
                        r88 g3 = g((td3) yb4Var);
                        e0f e0fVar2 = (e0f) c60Var.a;
                        if (c60Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            c60Var.d = i13;
                            if (i13 == 2) {
                                int i14 = c60.e[(A4 >> 2) & 3];
                                dt4 dt4Var2 = new dt4();
                                dt4Var2.r = xn7.n("video/x-flv");
                                dt4Var2.s = xn7.n("audio/mpeg");
                                dt4Var2.M = 1;
                                dt4Var2.O = i14;
                                mob.u(dt4Var2, e0fVar2);
                                c60Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new qhe("Audio format not supported: " + c60Var.d);
                                }
                                dt4 dt4Var3 = new dt4();
                                dt4Var3.r = xn7.n("video/x-flv");
                                dt4Var3.s = xn7.n(str);
                                dt4Var3.M = 1;
                                dt4Var3.O = 8000;
                                mob.u(dt4Var3, e0fVar2);
                                c60Var.c = true;
                            }
                            c60Var.b = true;
                        }
                        e0f e0fVar3 = (e0f) c60Var.a;
                        if (c60Var.d == 2) {
                            int a2 = g3.a();
                            e0fVar3.e(a2, g3);
                            ((e0f) c60Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !c60Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                g1 j6 = fp2.j(new pf1(a3, bArr4), false);
                                dt4 dt4Var4 = new dt4();
                                dt4Var4.r = xn7.n("video/x-flv");
                                dt4Var4.s = xn7.n("audio/mp4a-latm");
                                dt4Var4.k = j6.c;
                                dt4Var4.M = j6.b;
                                dt4Var4.O = j6.a;
                                dt4Var4.v = Collections.singletonList(bArr4);
                                mob.u(dt4Var4, e0fVar3);
                                c60Var.c = true;
                            } else if (c60Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                e0fVar3.e(a4, g3);
                                ((e0f) c60Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = m4aVar.b != j3 ? -this.m : 0L;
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
                ((td3) yb4Var).h(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = m4aVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        r88 r88Var = this.a;
        td3 td3Var = (td3) yb4Var;
        td3Var.i(r88Var.a, 0, 3, false);
        r88Var.N(0);
        if (r88Var.D() == 4607062) {
            td3Var.i(r88Var.a, 0, 2, false);
            r88Var.N(0);
            if ((r88Var.H() & ex7.Y3) == 0) {
                td3Var.i(r88Var.a, 0, 4, false);
                r88Var.N(0);
                int m = r88Var.m();
                td3Var.f = 0;
                td3Var.a(m, false);
                td3Var.i(r88Var.a, 0, 4, false);
                r88Var.N(0);
                if (r88Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // xb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.f = zb4Var;
    }

    public final r88 g(td3 td3Var) {
        int i = this.l;
        r88 r88Var = this.d;
        byte[] bArr = r88Var.a;
        if (i > bArr.length) {
            r88Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            r88Var.N(0);
        }
        r88Var.M(this.l);
        td3Var.g(r88Var.a, 0, this.l, false);
        return r88Var;
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
