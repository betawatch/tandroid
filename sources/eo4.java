// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class eo4 implements n84 {
    public final b08 a = new b08(4);
    public final b08 b = new b08(9);
    public final b08 c = new b08(11);
    public final b08 d = new b08();
    public final xw9 e;
    public p84 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public z30 o;
    public yic p;

    public eo4() {
        xw9 xw9Var = new xw9(new zo3());
        xw9Var.b = -9223372036854775807L;
        xw9Var.c = new long[0];
        xw9Var.d = new long[0];
        this.e = xw9Var;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o84 o84Var, w11 w11Var) {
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
                b08 b08Var = this.b;
                if (!((lb3) o84Var).c(b08Var.a, 0, 9, true)) {
                    return -1;
                }
                b08Var.N(0);
                b08Var.O(4);
                int A = b08Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new z30(this.f.e0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new yic(this.f.e0(9, 2));
                } else {
                    b = 2;
                }
                this.f.D();
                this.j = b08Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((lb3) o84Var).m(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                b08 b08Var2 = this.c;
                if (!((lb3) o84Var).c(b08Var2.a, 0, 11, true)) {
                    return -1;
                }
                b08Var2.N(0);
                this.k = b08Var2.A();
                this.l = b08Var2.D();
                this.m = b08Var2.D();
                this.m = ((b08Var2.A() << 24) | this.m) * 1000;
                b08Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    wtb.g();
                    return 0;
                }
                boolean z6 = this.h;
                xw9 xw9Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (xw9Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((lb3) o84Var).m(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                b08 g = g((lb3) o84Var);
                                if (g.A() == 2 && "onMetaData".equals(xw9.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = xw9.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            xw9Var.b = (long) (doubleValue * 1000000.0d);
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
                                            xw9Var.c = new long[size];
                                            xw9Var.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    xw9Var.c = new long[0];
                                                    xw9Var.d = new long[0];
                                                    break;
                                                }
                                                xw9Var.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                xw9Var.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = xw9Var.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.m0(new kq5(j4, xw9Var.d, xw9Var.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.m0(new qc0(-9223372036854775807L));
                                this.n = true;
                            }
                            yic yicVar = this.p;
                            b08 g2 = g((lb3) o84Var);
                            yicVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new imb(ck9.k(i5, "Video format not supported: "));
                            }
                            yicVar.g = i4;
                            if (i4 != 5) {
                                b08 b08Var3 = yicVar.b;
                                o4c o4cVar = (o4c) yicVar.a;
                                b08 b08Var4 = yicVar.c;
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
                                if (A3 == 0 && !yicVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    b08 b08Var5 = new b08(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    mc0 a = mc0.a(b08Var5);
                                    yicVar.d = a.b;
                                    hp4 hp4Var = new hp4();
                                    hp4Var.r = lh7.n("video/x-flv");
                                    hp4Var.s = lh7.n("video/avc");
                                    hp4Var.k = a.l;
                                    hp4Var.z = a.c;
                                    hp4Var.A = a.d;
                                    hp4Var.H = a.k;
                                    hp4Var.v = a.a;
                                    mqb.v(hp4Var, o4cVar);
                                    yicVar.e = true;
                                } else if (A3 == 1 && yicVar.e) {
                                    int i10 = yicVar.g == 1 ? 1 : 0;
                                    if (yicVar.f || i10 != 0) {
                                        byte[] bArr3 = b08Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - yicVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, yicVar.d, b08Var4.a);
                                            b08Var4.N(0);
                                            int E = b08Var4.E();
                                            b08Var3.N(0);
                                            o4cVar.e(i, b08Var3);
                                            o4cVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((o4c) yicVar.a).a(j5, i10, i12, 0, null);
                                        yicVar.f = true;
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
                            this.f.m0(new qc0(-9223372036854775807L));
                            this.n = true;
                        }
                        z30 z30Var = this.o;
                        b08 g3 = g((lb3) o84Var);
                        o4c o4cVar2 = (o4c) z30Var.a;
                        if (z30Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            z30Var.d = i13;
                            if (i13 == 2) {
                                int i14 = z30.e[(A4 >> 2) & 3];
                                hp4 hp4Var2 = new hp4();
                                hp4Var2.r = lh7.n("video/x-flv");
                                hp4Var2.s = lh7.n("audio/mpeg");
                                hp4Var2.M = 1;
                                hp4Var2.O = i14;
                                mqb.v(hp4Var2, o4cVar2);
                                z30Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new imb("Audio format not supported: " + z30Var.d);
                                }
                                hp4 hp4Var3 = new hp4();
                                hp4Var3.r = lh7.n("video/x-flv");
                                hp4Var3.s = lh7.n(str);
                                hp4Var3.M = 1;
                                hp4Var3.O = 8000;
                                mqb.v(hp4Var3, o4cVar2);
                                z30Var.c = true;
                            }
                            z30Var.b = true;
                        }
                        o4c o4cVar3 = (o4c) z30Var.a;
                        if (z30Var.d == 2) {
                            int a2 = g3.a();
                            o4cVar3.e(a2, g3);
                            ((o4c) z30Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !z30Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = sn2.j(new be1(a3, bArr4), false);
                                hp4 hp4Var4 = new hp4();
                                hp4Var4.r = lh7.n("video/x-flv");
                                hp4Var4.s = lh7.n("audio/mp4a-latm");
                                hp4Var4.k = j6.c;
                                hp4Var4.M = j6.b;
                                hp4Var4.O = j6.a;
                                hp4Var4.v = Collections.singletonList(bArr4);
                                mqb.v(hp4Var4, o4cVar3);
                                z30Var.c = true;
                            } else if (z30Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                o4cVar3.e(a4, g3);
                                ((o4c) z30Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = xw9Var.b != j3 ? -this.m : 0L;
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
                ((lb3) o84Var).m(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = xw9Var.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        b08 b08Var = this.a;
        lb3 lb3Var = (lb3) o84Var;
        lb3Var.d(b08Var.a, 0, 3, false);
        b08Var.N(0);
        if (b08Var.D() == 4607062) {
            lb3Var.d(b08Var.a, 0, 2, false);
            b08Var.N(0);
            if ((b08Var.H() & ep7.Y3) == 0) {
                lb3Var.d(b08Var.a, 0, 4, false);
                b08Var.N(0);
                int m = b08Var.m();
                lb3Var.f = 0;
                lb3Var.a(m, false);
                lb3Var.d(b08Var.a, 0, 4, false);
                b08Var.N(0);
                if (b08Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // n84
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.f = p84Var;
    }

    public final b08 g(lb3 lb3Var) {
        int i = this.l;
        b08 b08Var = this.d;
        byte[] bArr = b08Var.a;
        if (i > bArr.length) {
            b08Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            b08Var.N(0);
        }
        b08Var.M(this.l);
        lb3Var.c(b08Var.a, 0, this.l, false);
        return b08Var;
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
