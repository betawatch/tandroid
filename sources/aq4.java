// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class aq4 implements fa4 {
    public final d38 a = new d38(4);
    public final d38 b = new d38(9);
    public final d38 c = new d38(11);
    public final d38 d = new d38();
    public final xz9 e;
    public ha4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public x40 o;
    public kmc p;

    public aq4() {
        xz9 xz9Var = new xz9(new rq3());
        xz9Var.b = -9223372036854775807L;
        xz9Var.c = new long[0];
        xz9Var.d = new long[0];
        this.e = xz9Var;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, u21 u21Var) {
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
                d38 d38Var = this.b;
                if (!((cd3) ga4Var).c(d38Var.a, 0, 9, true)) {
                    return -1;
                }
                d38Var.N(0);
                d38Var.O(4);
                int A = d38Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new x40(this.f.e0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new kmc(this.f.e0(9, 2));
                } else {
                    b = 2;
                }
                this.f.B();
                this.j = d38Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((cd3) ga4Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                d38 d38Var2 = this.c;
                if (!((cd3) ga4Var).c(d38Var2.a, 0, 11, true)) {
                    return -1;
                }
                d38Var2.N(0);
                this.k = d38Var2.A();
                this.l = d38Var2.D();
                this.m = d38Var2.D();
                this.m = ((d38Var2.A() << 24) | this.m) * 1000;
                d38Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    knb.c();
                    return 0;
                }
                boolean z6 = this.h;
                xz9 xz9Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (xz9Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((cd3) ga4Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                d38 g = g((cd3) ga4Var);
                                if (g.A() == 2 && "onMetaData".equals(xz9.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = xz9.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            xz9Var.b = (long) (doubleValue * 1000000.0d);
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
                                            xz9Var.c = new long[size];
                                            xz9Var.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    xz9Var.c = new long[0];
                                                    xz9Var.d = new long[0];
                                                    break;
                                                }
                                                xz9Var.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                xz9Var.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = xz9Var.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.m0(new gt5(j4, xz9Var.d, xz9Var.c));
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
                            kmc kmcVar = this.p;
                            d38 g2 = g((cd3) ga4Var);
                            kmcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new qpb(ep9.j(i5, "Video format not supported: "));
                            }
                            kmcVar.g = i4;
                            if (i4 != 5) {
                                d38 d38Var3 = kmcVar.b;
                                v7c v7cVar = (v7c) kmcVar.a;
                                d38 d38Var4 = kmcVar.c;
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
                                if (A3 == 0 && !kmcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    d38 d38Var5 = new d38(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    kd0 a = kd0.a(d38Var5);
                                    kmcVar.d = a.b;
                                    dr4 dr4Var = new dr4();
                                    dr4Var.r = jk7.n("video/x-flv");
                                    dr4Var.s = jk7.n("video/avc");
                                    dr4Var.k = a.l;
                                    dr4Var.z = a.c;
                                    dr4Var.A = a.d;
                                    dr4Var.H = a.k;
                                    dr4Var.v = a.a;
                                    zzb.v(dr4Var, v7cVar);
                                    kmcVar.e = true;
                                } else if (A3 == 1 && kmcVar.e) {
                                    int i10 = kmcVar.g == 1 ? 1 : 0;
                                    if (kmcVar.f || i10 != 0) {
                                        byte[] bArr3 = d38Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - kmcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, kmcVar.d, d38Var4.a);
                                            d38Var4.N(0);
                                            int E = d38Var4.E();
                                            d38Var3.N(0);
                                            v7cVar.e(i, d38Var3);
                                            v7cVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((v7c) kmcVar.a).a(j5, i10, i12, 0, null);
                                        kmcVar.f = true;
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
                        d38 g3 = g((cd3) ga4Var);
                        v7c v7cVar2 = (v7c) x40Var.a;
                        if (x40Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            x40Var.d = i13;
                            if (i13 == 2) {
                                int i14 = x40.e[(A4 >> 2) & 3];
                                dr4 dr4Var2 = new dr4();
                                dr4Var2.r = jk7.n("video/x-flv");
                                dr4Var2.s = jk7.n("audio/mpeg");
                                dr4Var2.M = 1;
                                dr4Var2.O = i14;
                                zzb.v(dr4Var2, v7cVar2);
                                x40Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new qpb("Audio format not supported: " + x40Var.d);
                                }
                                dr4 dr4Var3 = new dr4();
                                dr4Var3.r = jk7.n("video/x-flv");
                                dr4Var3.s = jk7.n(str);
                                dr4Var3.M = 1;
                                dr4Var3.O = 8000;
                                zzb.v(dr4Var3, v7cVar2);
                                x40Var.c = true;
                            }
                            x40Var.b = true;
                        }
                        v7c v7cVar3 = (v7c) x40Var.a;
                        if (x40Var.d == 2) {
                            int a2 = g3.a();
                            v7cVar3.e(a2, g3);
                            ((v7c) x40Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !x40Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = zo2.j(new af1(a3, bArr4), false);
                                dr4 dr4Var4 = new dr4();
                                dr4Var4.r = jk7.n("video/x-flv");
                                dr4Var4.s = jk7.n("audio/mp4a-latm");
                                dr4Var4.k = j6.c;
                                dr4Var4.M = j6.b;
                                dr4Var4.O = j6.a;
                                dr4Var4.v = Collections.singletonList(bArr4);
                                zzb.v(dr4Var4, v7cVar3);
                                x40Var.c = true;
                            } else if (x40Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                v7cVar3.e(a4, g3);
                                ((v7c) x40Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = xz9Var.b != j3 ? -this.m : 0L;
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
                ((cd3) ga4Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = xz9Var.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        d38 d38Var = this.a;
        cd3 cd3Var = (cd3) ga4Var;
        cd3Var.d(d38Var.a, 0, 3, false);
        d38Var.N(0);
        if (d38Var.D() == 4607062) {
            cd3Var.d(d38Var.a, 0, 2, false);
            d38Var.N(0);
            if ((d38Var.H() & es7.Y3) == 0) {
                cd3Var.d(d38Var.a, 0, 4, false);
                d38Var.N(0);
                int m = d38Var.m();
                cd3Var.f = 0;
                cd3Var.a(m, false);
                cd3Var.d(d38Var.a, 0, 4, false);
                d38Var.N(0);
                if (d38Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fa4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.f = ha4Var;
    }

    public final d38 g(cd3 cd3Var) {
        int i = this.l;
        d38 d38Var = this.d;
        byte[] bArr = d38Var.a;
        if (i > bArr.length) {
            d38Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            d38Var.N(0);
        }
        d38Var.M(this.l);
        cd3Var.c(d38Var.a, 0, this.l, false);
        return d38Var;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
