// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class iq4 implements ea4 {
    public final l48 a = new l48(4);
    public final l48 b = new l48(9);
    public final l48 c = new l48(11);
    public final l48 d = new l48();
    public final e1a e;
    public ga4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public x40 o;
    public znc p;

    public iq4() {
        e1a e1aVar = new e1a(new rq3());
        e1aVar.b = -9223372036854775807L;
        e1aVar.c = new long[0];
        e1aVar.d = new long[0];
        this.e = e1aVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, u21 u21Var) {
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
                l48 l48Var = this.b;
                if (!((bd3) fa4Var).c(l48Var.a, 0, 9, true)) {
                    return -1;
                }
                l48Var.N(0);
                l48Var.O(4);
                int A = l48Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new x40(this.f.e0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new znc(this.f.e0(9, 2));
                } else {
                    b = 2;
                }
                this.f.B();
                this.j = l48Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((bd3) fa4Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                l48 l48Var2 = this.c;
                if (!((bd3) fa4Var).c(l48Var2.a, 0, 11, true)) {
                    return -1;
                }
                l48Var2.N(0);
                this.k = l48Var2.A();
                this.l = l48Var2.D();
                this.m = l48Var2.D();
                this.m = ((l48Var2.A() << 24) | this.m) * 1000;
                l48Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    xob.b();
                    return 0;
                }
                boolean z6 = this.h;
                e1a e1aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (e1aVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((bd3) fa4Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                l48 g = g((bd3) fa4Var);
                                if (g.A() == 2 && "onMetaData".equals(e1a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = e1a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            e1aVar.b = (long) (doubleValue * 1000000.0d);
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
                                            e1aVar.c = new long[size];
                                            e1aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    e1aVar.c = new long[0];
                                                    e1aVar.d = new long[0];
                                                    break;
                                                }
                                                e1aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                e1aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = e1aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.m0(new nt5(j4, e1aVar.d, e1aVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.m0(new od0(-9223372036854775807L));
                                this.n = true;
                            }
                            znc zncVar = this.p;
                            l48 g2 = g((bd3) fa4Var);
                            zncVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new drb(io9.j(i5, "Video format not supported: "));
                            }
                            zncVar.g = i4;
                            if (i4 != 5) {
                                l48 l48Var3 = zncVar.b;
                                j9c j9cVar = (j9c) zncVar.a;
                                l48 l48Var4 = zncVar.c;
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
                                if (A3 == 0 && !zncVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    l48 l48Var5 = new l48(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    kd0 a = kd0.a(l48Var5);
                                    zncVar.d = a.b;
                                    lr4 lr4Var = new lr4();
                                    lr4Var.r = uk7.n("video/x-flv");
                                    lr4Var.s = uk7.n("video/avc");
                                    lr4Var.k = a.l;
                                    lr4Var.z = a.c;
                                    lr4Var.A = a.d;
                                    lr4Var.H = a.k;
                                    lr4Var.v = a.a;
                                    wub.w(lr4Var, j9cVar);
                                    zncVar.e = true;
                                } else if (A3 == 1 && zncVar.e) {
                                    int i10 = zncVar.g == 1 ? 1 : 0;
                                    if (zncVar.f || i10 != 0) {
                                        byte[] bArr3 = l48Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - zncVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, zncVar.d, l48Var4.a);
                                            l48Var4.N(0);
                                            int E = l48Var4.E();
                                            l48Var3.N(0);
                                            j9cVar.e(i, l48Var3);
                                            j9cVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((j9c) zncVar.a).a(j5, i10, i12, 0, null);
                                        zncVar.f = true;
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
                            this.f.m0(new od0(-9223372036854775807L));
                            this.n = true;
                        }
                        x40 x40Var = this.o;
                        l48 g3 = g((bd3) fa4Var);
                        j9c j9cVar2 = (j9c) x40Var.a;
                        if (x40Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            x40Var.d = i13;
                            if (i13 == 2) {
                                int i14 = x40.e[(A4 >> 2) & 3];
                                lr4 lr4Var2 = new lr4();
                                lr4Var2.r = uk7.n("video/x-flv");
                                lr4Var2.s = uk7.n("audio/mpeg");
                                lr4Var2.M = 1;
                                lr4Var2.O = i14;
                                wub.w(lr4Var2, j9cVar2);
                                x40Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new drb("Audio format not supported: " + x40Var.d);
                                }
                                lr4 lr4Var3 = new lr4();
                                lr4Var3.r = uk7.n("video/x-flv");
                                lr4Var3.s = uk7.n(str);
                                lr4Var3.M = 1;
                                lr4Var3.O = 8000;
                                wub.w(lr4Var3, j9cVar2);
                                x40Var.c = true;
                            }
                            x40Var.b = true;
                        }
                        j9c j9cVar3 = (j9c) x40Var.a;
                        if (x40Var.d == 2) {
                            int a2 = g3.a();
                            j9cVar3.e(a2, g3);
                            ((j9c) x40Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !x40Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = zo2.j(new af1(a3, bArr4), false);
                                lr4 lr4Var4 = new lr4();
                                lr4Var4.r = uk7.n("video/x-flv");
                                lr4Var4.s = uk7.n("audio/mp4a-latm");
                                lr4Var4.k = j6.c;
                                lr4Var4.M = j6.b;
                                lr4Var4.O = j6.a;
                                lr4Var4.v = Collections.singletonList(bArr4);
                                wub.w(lr4Var4, j9cVar3);
                                x40Var.c = true;
                            } else if (x40Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                j9cVar3.e(a4, g3);
                                ((j9c) x40Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = e1aVar.b != j3 ? -this.m : 0L;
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
                ((bd3) fa4Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = e1aVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        l48 l48Var = this.a;
        bd3 bd3Var = (bd3) fa4Var;
        bd3Var.d(l48Var.a, 0, 3, false);
        l48Var.N(0);
        if (l48Var.D() == 4607062) {
            bd3Var.d(l48Var.a, 0, 2, false);
            l48Var.N(0);
            if ((l48Var.H() & rt7.Y3) == 0) {
                bd3Var.d(l48Var.a, 0, 4, false);
                l48Var.N(0);
                int m = l48Var.m();
                bd3Var.f = 0;
                bd3Var.a(m, false);
                bd3Var.d(l48Var.a, 0, 4, false);
                l48Var.N(0);
                if (l48Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ea4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
    }

    public final l48 g(bd3 bd3Var) {
        int i = this.l;
        l48 l48Var = this.d;
        byte[] bArr = l48Var.a;
        if (i > bArr.length) {
            l48Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            l48Var.N(0);
        }
        l48Var.M(this.l);
        bd3Var.c(l48Var.a, 0, this.l, false);
        return l48Var;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
