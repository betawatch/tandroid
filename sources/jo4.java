// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jo4 implements h94 {
    public final n08 a = new n08(4);
    public final n08 b = new n08(9);
    public final n08 c = new n08(11);
    public final n08 d = new n08();
    public final fx9 e;
    public j94 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public z40 o;
    public jjc p;

    public jo4() {
        fx9 fx9Var = new fx9(new wp3());
        fx9Var.b = -9223372036854775807L;
        fx9Var.c = new long[0];
        fx9Var.d = new long[0];
        this.e = fx9Var;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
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
                n08 n08Var = this.b;
                if (!((kc3) i94Var).c(n08Var.a, 0, 9, true)) {
                    return -1;
                }
                n08Var.N(0);
                n08Var.O(4);
                int A = n08Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new z40(this.f.e0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new jjc(this.f.e0(9, 2));
                } else {
                    b = 2;
                }
                this.f.B();
                this.j = n08Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((kc3) i94Var).m(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                n08 n08Var2 = this.c;
                if (!((kc3) i94Var).c(n08Var2.a, 0, 11, true)) {
                    return -1;
                }
                n08Var2.N(0);
                this.k = n08Var2.A();
                this.l = n08Var2.D();
                this.m = n08Var2.D();
                this.m = ((n08Var2.A() << 24) | this.m) * 1000;
                n08Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    okb.c();
                    return 0;
                }
                boolean z6 = this.h;
                fx9 fx9Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (fx9Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((kc3) i94Var).m(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                n08 g = g((kc3) i94Var);
                                if (g.A() == 2 && "onMetaData".equals(fx9.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = fx9.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            fx9Var.b = (long) (doubleValue * 1000000.0d);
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
                                            fx9Var.c = new long[size];
                                            fx9Var.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    fx9Var.c = new long[0];
                                                    fx9Var.d = new long[0];
                                                    break;
                                                }
                                                fx9Var.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                fx9Var.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = fx9Var.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.m0(new gr5(j4, fx9Var.d, fx9Var.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.m0(new qd0(-9223372036854775807L));
                                this.n = true;
                            }
                            jjc jjcVar = this.p;
                            n08 g2 = g((kc3) i94Var);
                            jjcVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new umb(mk9.k(i5, "Video format not supported: "));
                            }
                            jjcVar.g = i4;
                            if (i4 != 5) {
                                n08 n08Var3 = jjcVar.b;
                                y4c y4cVar = (y4c) jjcVar.a;
                                n08 n08Var4 = jjcVar.c;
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
                                if (A3 == 0 && !jjcVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    n08 n08Var5 = new n08(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    md0 a = md0.a(n08Var5);
                                    jjcVar.d = a.b;
                                    mp4 mp4Var = new mp4();
                                    mp4Var.r = hi7.n("video/x-flv");
                                    mp4Var.s = hi7.n("video/avc");
                                    mp4Var.k = a.l;
                                    mp4Var.z = a.c;
                                    mp4Var.A = a.d;
                                    mp4Var.H = a.k;
                                    mp4Var.v = a.a;
                                    yqb.v(mp4Var, y4cVar);
                                    jjcVar.e = true;
                                } else if (A3 == 1 && jjcVar.e) {
                                    int i10 = jjcVar.g == 1 ? 1 : 0;
                                    if (jjcVar.f || i10 != 0) {
                                        byte[] bArr3 = n08Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - jjcVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, jjcVar.d, n08Var4.a);
                                            n08Var4.N(0);
                                            int E = n08Var4.E();
                                            n08Var3.N(0);
                                            y4cVar.e(i, n08Var3);
                                            y4cVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((y4c) jjcVar.a).a(j5, i10, i12, 0, null);
                                        jjcVar.f = true;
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
                            this.f.m0(new qd0(-9223372036854775807L));
                            this.n = true;
                        }
                        z40 z40Var = this.o;
                        n08 g3 = g((kc3) i94Var);
                        y4c y4cVar2 = (y4c) z40Var.a;
                        if (z40Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            z40Var.d = i13;
                            if (i13 == 2) {
                                int i14 = z40.e[(A4 >> 2) & 3];
                                mp4 mp4Var2 = new mp4();
                                mp4Var2.r = hi7.n("video/x-flv");
                                mp4Var2.s = hi7.n("audio/mpeg");
                                mp4Var2.M = 1;
                                mp4Var2.O = i14;
                                yqb.v(mp4Var2, y4cVar2);
                                z40Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new umb("Audio format not supported: " + z40Var.d);
                                }
                                mp4 mp4Var3 = new mp4();
                                mp4Var3.r = hi7.n("video/x-flv");
                                mp4Var3.s = hi7.n(str);
                                mp4Var3.M = 1;
                                mp4Var3.O = 8000;
                                yqb.v(mp4Var3, y4cVar2);
                                z40Var.c = true;
                            }
                            z40Var.b = true;
                        }
                        y4c y4cVar3 = (y4c) z40Var.a;
                        if (z40Var.d == 2) {
                            int a2 = g3.a();
                            y4cVar3.e(a2, g3);
                            ((y4c) z40Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !z40Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                h1 j6 = po2.j(new ze1(a3, bArr4), false);
                                mp4 mp4Var4 = new mp4();
                                mp4Var4.r = hi7.n("video/x-flv");
                                mp4Var4.s = hi7.n("audio/mp4a-latm");
                                mp4Var4.k = j6.c;
                                mp4Var4.M = j6.b;
                                mp4Var4.O = j6.a;
                                mp4Var4.v = Collections.singletonList(bArr4);
                                yqb.v(mp4Var4, y4cVar3);
                                z40Var.c = true;
                            } else if (z40Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                y4cVar3.e(a4, g3);
                                ((y4c) z40Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = fx9Var.b != j3 ? -this.m : 0L;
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
                ((kc3) i94Var).m(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = fx9Var.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        n08 n08Var = this.a;
        kc3 kc3Var = (kc3) i94Var;
        kc3Var.d(n08Var.a, 0, 3, false);
        n08Var.N(0);
        if (n08Var.D() == 4607062) {
            kc3Var.d(n08Var.a, 0, 2, false);
            n08Var.N(0);
            if ((n08Var.H() & op7.Y3) == 0) {
                kc3Var.d(n08Var.a, 0, 4, false);
                n08Var.N(0);
                int m = n08Var.m();
                kc3Var.f = 0;
                kc3Var.a(m, false);
                kc3Var.d(n08Var.a, 0, 4, false);
                n08Var.N(0);
                if (n08Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // h94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.f = j94Var;
    }

    public final n08 g(kc3 kc3Var) {
        int i = this.l;
        n08 n08Var = this.d;
        byte[] bArr = n08Var.a;
        if (i > bArr.length) {
            n08Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            n08Var.N(0);
        }
        n08Var.M(this.l);
        kc3Var.c(n08Var.a, 0, this.l, false);
        return n08Var;
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
