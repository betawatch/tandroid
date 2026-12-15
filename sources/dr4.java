// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dr4 implements bb4 {
    public final s68 a = new s68(4);
    public final s68 b = new s68(9);
    public final s68 c = new s68(11);
    public final s68 d = new s68();
    public final k3a e;
    public db4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public i50 o;
    public rqc p;

    public dr4() {
        k3a k3aVar = new k3a(new or3());
        k3aVar.b = -9223372036854775807L;
        k3aVar.c = new long[0];
        k3aVar.d = new long[0];
        this.e = k3aVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // bb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(cb4 cb4Var, e31 e31Var) {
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
                s68 s68Var = this.b;
                if (!((yd3) cb4Var).d(s68Var.a, 0, 9, true)) {
                    return -1;
                }
                s68Var.N(0);
                s68Var.O(4);
                int A = s68Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new i50(this.f.m0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new rqc(this.f.m0(9, 2));
                } else {
                    b = 2;
                }
                this.f.C();
                this.j = s68Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((yd3) cb4Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                s68 s68Var2 = this.c;
                if (!((yd3) cb4Var).d(s68Var2.a, 0, 11, true)) {
                    return -1;
                }
                s68Var2.N(0);
                this.k = s68Var2.A();
                this.l = s68Var2.D();
                this.m = s68Var2.D();
                this.m = ((s68Var2.A() << 24) | this.m) * 1000;
                s68Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    prb.a();
                    return 0;
                }
                boolean z6 = this.h;
                k3a k3aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (k3aVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((yd3) cb4Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                s68 g = g((yd3) cb4Var);
                                if (g.A() == 2 && "onMetaData".equals(k3a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = k3a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            k3aVar.b = (long) (doubleValue * 1000000.0d);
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
                                            k3aVar.c = new long[size];
                                            k3aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    k3aVar.c = new long[0];
                                                    k3aVar.d = new long[0];
                                                    break;
                                                }
                                                k3aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                k3aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = k3aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.w0(new uv5(j4, k3aVar.d, k3aVar.c));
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
                            rqc rqcVar = this.p;
                            s68 g2 = g((yd3) cb4Var);
                            rqcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new utb(ps9.j(i5, "Video format not supported: "));
                            }
                            rqcVar.g = i4;
                            if (i4 != 5) {
                                s68 s68Var3 = rqcVar.b;
                                dcc dccVar = (dcc) rqcVar.a;
                                s68 s68Var4 = rqcVar.c;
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
                                if (A3 == 0 && !rqcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    s68 s68Var5 = new s68(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    vd0 a = vd0.a(s68Var5);
                                    rqcVar.d = a.b;
                                    gs4 gs4Var = new gs4();
                                    gs4Var.r = tm7.n("video/x-flv");
                                    gs4Var.s = tm7.n("video/avc");
                                    gs4Var.k = a.l;
                                    gs4Var.z = a.c;
                                    gs4Var.A = a.d;
                                    gs4Var.H = a.k;
                                    gs4Var.v = a.a;
                                    j4c.v(gs4Var, dccVar);
                                    rqcVar.e = true;
                                } else if (A3 == 1 && rqcVar.e) {
                                    int i10 = rqcVar.g == 1 ? 1 : 0;
                                    if (rqcVar.f || i10 != 0) {
                                        byte[] bArr3 = s68Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - rqcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, rqcVar.d, s68Var4.a);
                                            s68Var4.N(0);
                                            int E = s68Var4.E();
                                            s68Var3.N(0);
                                            dccVar.e(i, s68Var3);
                                            dccVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((dcc) rqcVar.a).a(j5, i10, i12, 0, null);
                                        rqcVar.f = true;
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
                        s68 g3 = g((yd3) cb4Var);
                        dcc dccVar2 = (dcc) i50Var.a;
                        if (i50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            i50Var.d = i13;
                            if (i13 == 2) {
                                int i14 = i50.e[(A4 >> 2) & 3];
                                gs4 gs4Var2 = new gs4();
                                gs4Var2.r = tm7.n("video/x-flv");
                                gs4Var2.s = tm7.n("audio/mpeg");
                                gs4Var2.M = 1;
                                gs4Var2.O = i14;
                                j4c.v(gs4Var2, dccVar2);
                                i50Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new utb("Audio format not supported: " + i50Var.d);
                                }
                                gs4 gs4Var3 = new gs4();
                                gs4Var3.r = tm7.n("video/x-flv");
                                gs4Var3.s = tm7.n(str);
                                gs4Var3.M = 1;
                                gs4Var3.O = 8000;
                                j4c.v(gs4Var3, dccVar2);
                                i50Var.c = true;
                            }
                            i50Var.b = true;
                        }
                        dcc dccVar3 = (dcc) i50Var.a;
                        if (i50Var.d == 2) {
                            int a2 = g3.a();
                            dccVar3.e(a2, g3);
                            ((dcc) i50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !i50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = up2.j(new nf1(a3, bArr4), false);
                                gs4 gs4Var4 = new gs4();
                                gs4Var4.r = tm7.n("video/x-flv");
                                gs4Var4.s = tm7.n("audio/mp4a-latm");
                                gs4Var4.k = j6.c;
                                gs4Var4.M = j6.b;
                                gs4Var4.O = j6.a;
                                gs4Var4.v = Collections.singletonList(bArr4);
                                j4c.v(gs4Var4, dccVar3);
                                i50Var.c = true;
                            } else if (i50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                dccVar3.e(a4, g3);
                                ((dcc) i50Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = k3aVar.b != j3 ? -this.m : 0L;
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
                ((yd3) cb4Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = k3aVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        s68 s68Var = this.a;
        yd3 yd3Var = (yd3) cb4Var;
        yd3Var.f(s68Var.a, 0, 3, false);
        s68Var.N(0);
        if (s68Var.D() == 4607062) {
            yd3Var.f(s68Var.a, 0, 2, false);
            s68Var.N(0);
            if ((s68Var.H() & rv7.Y3) == 0) {
                yd3Var.f(s68Var.a, 0, 4, false);
                s68Var.N(0);
                int m = s68Var.m();
                yd3Var.f = 0;
                yd3Var.a(m, false);
                yd3Var.f(s68Var.a, 0, 4, false);
                s68Var.N(0);
                if (s68Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // bb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        this.f = db4Var;
    }

    public final s68 g(yd3 yd3Var) {
        int i = this.l;
        s68 s68Var = this.d;
        byte[] bArr = s68Var.a;
        if (i > bArr.length) {
            s68Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            s68Var.N(0);
        }
        s68Var.M(this.l);
        yd3Var.d(s68Var.a, 0, this.l, false);
        return s68Var;
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }

    @Override // bb4
    public final void release() {
    }
}
