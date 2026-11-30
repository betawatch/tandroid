// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jo4 implements p84 {
    public final i18 a = new i18(4);
    public final i18 b = new i18(9);
    public final i18 c = new i18(11);
    public final i18 d = new i18();
    public final ey9 e;
    public r84 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public z30 o;
    public gkc p;

    public jo4() {
        ey9 ey9Var = new ey9(new cp3());
        ey9Var.b = -9223372036854775807L;
        ey9Var.c = new long[0];
        ey9Var.d = new long[0];
        this.e = ey9Var;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(q84 q84Var, w11 w11Var) {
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
                i18 i18Var = this.b;
                if (!((ob3) q84Var).c(i18Var.a, 0, 9, true)) {
                    return -1;
                }
                i18Var.N(0);
                i18Var.O(4);
                int A = i18Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new z30(this.f.e0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new gkc(this.f.e0(9, 2));
                } else {
                    b = 2;
                }
                this.f.C();
                this.j = i18Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((ob3) q84Var).m(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                i18 i18Var2 = this.c;
                if (!((ob3) q84Var).c(i18Var2.a, 0, 11, true)) {
                    return -1;
                }
                i18Var2.N(0);
                this.k = i18Var2.A();
                this.l = i18Var2.D();
                this.m = i18Var2.D();
                this.m = ((i18Var2.A() << 24) | this.m) * 1000;
                i18Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    llb.c();
                    return 0;
                }
                boolean z6 = this.h;
                ey9 ey9Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (ey9Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((ob3) q84Var).m(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                i18 g = g((ob3) q84Var);
                                if (g.A() == 2 && "onMetaData".equals(ey9.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = ey9.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            ey9Var.b = (long) (doubleValue * 1000000.0d);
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
                                            ey9Var.c = new long[size];
                                            ey9Var.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    ey9Var.c = new long[0];
                                                    ey9Var.d = new long[0];
                                                    break;
                                                }
                                                ey9Var.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                ey9Var.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = ey9Var.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.m0(new or5(j4, ey9Var.d, ey9Var.c));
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
                            gkc gkcVar = this.p;
                            i18 g2 = g((ob3) q84Var);
                            gkcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new qnb(jl9.j(i5, "Video format not supported: "));
                            }
                            gkcVar.g = i4;
                            if (i4 != 5) {
                                i18 i18Var3 = gkcVar.b;
                                v5c v5cVar = (v5c) gkcVar.a;
                                i18 i18Var4 = gkcVar.c;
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
                                if (A3 == 0 && !gkcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    i18 i18Var5 = new i18(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    mc0 a = mc0.a(i18Var5);
                                    gkcVar.d = a.b;
                                    mp4 mp4Var = new mp4();
                                    mp4Var.r = oi7.n("video/x-flv");
                                    mp4Var.s = oi7.n("video/avc");
                                    mp4Var.k = a.l;
                                    mp4Var.z = a.c;
                                    mp4Var.A = a.d;
                                    mp4Var.H = a.k;
                                    mp4Var.v = a.a;
                                    irb.w(mp4Var, v5cVar);
                                    gkcVar.e = true;
                                } else if (A3 == 1 && gkcVar.e) {
                                    int i10 = gkcVar.g == 1 ? 1 : 0;
                                    if (gkcVar.f || i10 != 0) {
                                        byte[] bArr3 = i18Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - gkcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, gkcVar.d, i18Var4.a);
                                            i18Var4.N(0);
                                            int E = i18Var4.E();
                                            i18Var3.N(0);
                                            v5cVar.e(i, i18Var3);
                                            v5cVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((v5c) gkcVar.a).a(j5, i10, i12, 0, null);
                                        gkcVar.f = true;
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
                        i18 g3 = g((ob3) q84Var);
                        v5c v5cVar2 = (v5c) z30Var.a;
                        if (z30Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            z30Var.d = i13;
                            if (i13 == 2) {
                                int i14 = z30.e[(A4 >> 2) & 3];
                                mp4 mp4Var2 = new mp4();
                                mp4Var2.r = oi7.n("video/x-flv");
                                mp4Var2.s = oi7.n("audio/mpeg");
                                mp4Var2.M = 1;
                                mp4Var2.O = i14;
                                irb.w(mp4Var2, v5cVar2);
                                z30Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new qnb("Audio format not supported: " + z30Var.d);
                                }
                                mp4 mp4Var3 = new mp4();
                                mp4Var3.r = oi7.n("video/x-flv");
                                mp4Var3.s = oi7.n(str);
                                mp4Var3.M = 1;
                                mp4Var3.O = 8000;
                                irb.w(mp4Var3, v5cVar2);
                                z30Var.c = true;
                            }
                            z30Var.b = true;
                        }
                        v5c v5cVar3 = (v5c) z30Var.a;
                        if (z30Var.d == 2) {
                            int a2 = g3.a();
                            v5cVar3.e(a2, g3);
                            ((v5c) z30Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !z30Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = tn2.j(new ae1(a3, bArr4), false);
                                mp4 mp4Var4 = new mp4();
                                mp4Var4.r = oi7.n("video/x-flv");
                                mp4Var4.s = oi7.n("audio/mp4a-latm");
                                mp4Var4.k = j6.c;
                                mp4Var4.M = j6.b;
                                mp4Var4.O = j6.a;
                                mp4Var4.v = Collections.singletonList(bArr4);
                                irb.w(mp4Var4, v5cVar3);
                                z30Var.c = true;
                            } else if (z30Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                v5cVar3.e(a4, g3);
                                ((v5c) z30Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = ey9Var.b != j3 ? -this.m : 0L;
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
                ((ob3) q84Var).m(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = ey9Var.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        i18 i18Var = this.a;
        ob3 ob3Var = (ob3) q84Var;
        ob3Var.d(i18Var.a, 0, 3, false);
        i18Var.N(0);
        if (i18Var.D() == 4607062) {
            ob3Var.d(i18Var.a, 0, 2, false);
            i18Var.N(0);
            if ((i18Var.H() & lq7.Y3) == 0) {
                ob3Var.d(i18Var.a, 0, 4, false);
                i18Var.N(0);
                int m = i18Var.m();
                ob3Var.f = 0;
                ob3Var.a(m, false);
                ob3Var.d(i18Var.a, 0, 4, false);
                i18Var.N(0);
                if (i18Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p84
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.f = r84Var;
    }

    public final i18 g(ob3 ob3Var) {
        int i = this.l;
        i18 i18Var = this.d;
        byte[] bArr = i18Var.a;
        if (i > bArr.length) {
            i18Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            i18Var.N(0);
        }
        i18Var.M(this.l);
        ob3Var.c(i18Var.a, 0, this.l, false);
        return i18Var;
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
