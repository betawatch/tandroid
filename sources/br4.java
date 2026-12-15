// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class br4 implements za4 {
    public final p68 a = new p68(4);
    public final p68 b = new p68(9);
    public final p68 c = new p68(11);
    public final p68 d = new p68();
    public final h3a e;
    public bb4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public i50 o;
    public jqc p;

    public br4() {
        h3a h3aVar = new h3a(new mr3());
        h3aVar.b = -9223372036854775807L;
        h3aVar.c = new long[0];
        h3aVar.d = new long[0];
        this.e = h3aVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, e31 e31Var) {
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
                p68 p68Var = this.b;
                if (!((yd3) ab4Var).d(p68Var.a, 0, 9, true)) {
                    return -1;
                }
                p68Var.N(0);
                p68Var.O(4);
                int A = p68Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new i50(this.f.m0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new jqc(this.f.m0(9, 2));
                } else {
                    b = 2;
                }
                this.f.C();
                this.j = p68Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((yd3) ab4Var).l(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                p68 p68Var2 = this.c;
                if (!((yd3) ab4Var).d(p68Var2.a, 0, 11, true)) {
                    return -1;
                }
                p68Var2.N(0);
                this.k = p68Var2.A();
                this.l = p68Var2.D();
                this.m = p68Var2.D();
                this.m = ((p68Var2.A() << 24) | this.m) * 1000;
                p68Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    irb.a();
                    return 0;
                }
                boolean z6 = this.h;
                h3a h3aVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (h3aVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((yd3) ab4Var).l(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                p68 g = g((yd3) ab4Var);
                                if (g.A() == 2 && "onMetaData".equals(h3a.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = h3a.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            h3aVar.b = (long) (doubleValue * 1000000.0d);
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
                                            h3aVar.c = new long[size];
                                            h3aVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    h3aVar.c = new long[0];
                                                    h3aVar.d = new long[0];
                                                    break;
                                                }
                                                h3aVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                h3aVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = h3aVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.w0(new sv5(j4, h3aVar.d, h3aVar.c));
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
                            jqc jqcVar = this.p;
                            p68 g2 = g((yd3) ab4Var);
                            jqcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new ntb(ms9.j(i5, "Video format not supported: "));
                            }
                            jqcVar.g = i4;
                            if (i4 != 5) {
                                p68 p68Var3 = jqcVar.b;
                                wbc wbcVar = (wbc) jqcVar.a;
                                p68 p68Var4 = jqcVar.c;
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
                                if (A3 == 0 && !jqcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    p68 p68Var5 = new p68(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    vd0 a = vd0.a(p68Var5);
                                    jqcVar.d = a.b;
                                    es4 es4Var = new es4();
                                    es4Var.r = qm7.n("video/x-flv");
                                    es4Var.s = qm7.n("video/avc");
                                    es4Var.k = a.l;
                                    es4Var.z = a.c;
                                    es4Var.A = a.d;
                                    es4Var.H = a.k;
                                    es4Var.v = a.a;
                                    c4c.v(es4Var, wbcVar);
                                    jqcVar.e = true;
                                } else if (A3 == 1 && jqcVar.e) {
                                    int i10 = jqcVar.g == 1 ? 1 : 0;
                                    if (jqcVar.f || i10 != 0) {
                                        byte[] bArr3 = p68Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - jqcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, jqcVar.d, p68Var4.a);
                                            p68Var4.N(0);
                                            int E = p68Var4.E();
                                            p68Var3.N(0);
                                            wbcVar.e(i, p68Var3);
                                            wbcVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((wbc) jqcVar.a).a(j5, i10, i12, 0, null);
                                        jqcVar.f = true;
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
                        p68 g3 = g((yd3) ab4Var);
                        wbc wbcVar2 = (wbc) i50Var.a;
                        if (i50Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            i50Var.d = i13;
                            if (i13 == 2) {
                                int i14 = i50.e[(A4 >> 2) & 3];
                                es4 es4Var2 = new es4();
                                es4Var2.r = qm7.n("video/x-flv");
                                es4Var2.s = qm7.n("audio/mpeg");
                                es4Var2.M = 1;
                                es4Var2.O = i14;
                                c4c.v(es4Var2, wbcVar2);
                                i50Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new ntb("Audio format not supported: " + i50Var.d);
                                }
                                es4 es4Var3 = new es4();
                                es4Var3.r = qm7.n("video/x-flv");
                                es4Var3.s = qm7.n(str);
                                es4Var3.M = 1;
                                es4Var3.O = 8000;
                                c4c.v(es4Var3, wbcVar2);
                                i50Var.c = true;
                            }
                            i50Var.b = true;
                        }
                        wbc wbcVar3 = (wbc) i50Var.a;
                        if (i50Var.d == 2) {
                            int a2 = g3.a();
                            wbcVar3.e(a2, g3);
                            ((wbc) i50Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !i50Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = up2.j(new nf1(a3, bArr4), false);
                                es4 es4Var4 = new es4();
                                es4Var4.r = qm7.n("video/x-flv");
                                es4Var4.s = qm7.n("audio/mp4a-latm");
                                es4Var4.k = j6.c;
                                es4Var4.M = j6.b;
                                es4Var4.O = j6.a;
                                es4Var4.v = Collections.singletonList(bArr4);
                                c4c.v(es4Var4, wbcVar3);
                                i50Var.c = true;
                            } else if (i50Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                wbcVar3.e(a4, g3);
                                ((wbc) i50Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = h3aVar.b != j3 ? -this.m : 0L;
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
                ((yd3) ab4Var).l(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = h3aVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        p68 p68Var = this.a;
        yd3 yd3Var = (yd3) ab4Var;
        yd3Var.f(p68Var.a, 0, 3, false);
        p68Var.N(0);
        if (p68Var.D() == 4607062) {
            yd3Var.f(p68Var.a, 0, 2, false);
            p68Var.N(0);
            if ((p68Var.H() & ov7.Y3) == 0) {
                yd3Var.f(p68Var.a, 0, 4, false);
                p68Var.N(0);
                int m = p68Var.m();
                yd3Var.f = 0;
                yd3Var.a(m, false);
                yd3Var.f(p68Var.a, 0, 4, false);
                p68Var.N(0);
                if (p68Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // za4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // za4
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
    }

    public final p68 g(yd3 yd3Var) {
        int i = this.l;
        p68 p68Var = this.d;
        byte[] bArr = p68Var.a;
        if (i > bArr.length) {
            p68Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            p68Var.N(0);
        }
        p68Var.M(this.l);
        yd3Var.d(p68Var.a, 0, this.l, false);
        return p68Var;
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
