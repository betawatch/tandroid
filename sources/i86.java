// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i86 implements pe4 {
    public re4 b;
    public byte c;
    public int d;
    public int e;
    public ut7 g;
    public tf3 h;
    public mk2 i;
    public fu7 j;
    public final jd8 a = new jd8(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
        String v;
        mk2 mk2Var;
        hp9 hp9Var;
        int i;
        ut7 ut7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        jd8 jd8Var = this.a;
        if (b == 0) {
            jd8Var.K(2);
            ((tf3) qe4Var).f(jd8Var.a, 0, 2, false);
            int H = jd8Var.H();
            this.d = H;
            if (H == 65498) {
                if (this.f != -1) {
                    this.c = (byte) 4;
                    return 0;
                }
                g();
                return 0;
            }
            if ((H < 65488 || H > 65497) && H != 65281) {
                this.c = (byte) 1;
            }
            return 0;
        }
        if (b == 1) {
            jd8Var.K(2);
            ((tf3) qe4Var).l(jd8Var.a, 0, 2, false);
            this.e = jd8Var.H() - 2;
            ((tf3) qe4Var).h(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    wzb.a();
                    return 0;
                }
                if (this.i == null || qe4Var != this.h) {
                    tf3 tf3Var = (tf3) qe4Var;
                    this.h = tf3Var;
                    this.i = new mk2(tf3Var, this.f);
                }
                fu7 fu7Var = this.j;
                fu7Var.getClass();
                int b2 = fu7Var.b(this.i, w31Var);
                if (b2 == 1) {
                    w31Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((tf3) qe4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                w31Var.a = j4;
                return 1;
            }
            tf3 tf3Var2 = (tf3) qe4Var;
            if (!tf3Var2.l(jd8Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            tf3Var2.f = 0;
            if (this.j == null) {
                this.j = new fu7(wwb.E, 8);
            }
            mk2 mk2Var2 = new mk2(tf3Var2, this.f);
            this.i = mk2Var2;
            if (!this.j.c(mk2Var2)) {
                g();
                return 0;
            }
            fu7 fu7Var2 = this.j;
            long j5 = this.f;
            re4 re4Var = this.b;
            re4Var.getClass();
            fu7Var2.f(new mk2(j5, re4Var, (byte) 10));
            ut7 ut7Var2 = this.g;
            ut7Var2.getClass();
            re4 re4Var2 = this.b;
            re4Var2.getClass();
            rkc I1 = re4Var2.I1(1024, 4);
            dw4 dw4Var = new dw4();
            dw4Var.r = ns7.n("image/jpeg");
            dw4Var.l = new es7(ut7Var2);
            cyb.t(dw4Var, I1);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            jd8 jd8Var2 = new jd8(this.e);
            ((tf3) qe4Var).f(jd8Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(jd8Var2.v()) && (v = jd8Var2.v()) != null) {
                long j6 = ((tf3) qe4Var).c;
                if (j6 != -1) {
                    try {
                        mk2Var = y3e.a(v);
                    } catch (NumberFormatException | md8 | XmlPullParserException unused) {
                        v0e.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        mk2Var = null;
                    }
                    if (mk2Var != null && (i = (hp9Var = (hp9) mk2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            st7 st7Var = (st7) hp9Var.get(i2);
                            String str = st7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= st7Var.d;
                                j = 0;
                            } else {
                                j = j6 - st7Var.c;
                            }
                            long j12 = j6;
                            j6 = j;
                            if (z && j6 != j12) {
                                j10 = j12 - j6;
                                j9 = j6;
                            }
                            if (i2 == 0) {
                                j8 = j12;
                                j7 = j6;
                            }
                            i2--;
                            j2 = j11;
                        }
                        long j13 = j2;
                        if (j9 != j13 && j10 != j13 && j7 != j13 && j8 != j13) {
                            ut7Var = new ut7(j7, j8, mk2Var.b, j9, j10);
                            this.g = ut7Var;
                            if (ut7Var != null) {
                                this.f = ut7Var.d;
                            }
                        }
                    }
                }
                ut7Var = null;
                this.g = ut7Var;
                if (ut7Var != null) {
                }
            }
        } else {
            ((tf3) qe4Var).h(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        String v;
        jd8 jd8Var = this.a;
        jd8Var.K(2);
        ((tf3) qe4Var).l(jd8Var.a, 0, 2, false);
        if (jd8Var.H() == 65496) {
            while (true) {
                tf3 tf3Var = (tf3) qe4Var;
                jd8Var.K(2);
                tf3Var.l(jd8Var.a, 0, 2, false);
                int H = jd8Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                jd8Var.K(2);
                tf3Var.l(jd8Var.a, 0, 2, false);
                int H2 = jd8Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    tf3Var.a(H2, false);
                } else {
                    jd8Var.K(H2);
                    tf3Var.l(jd8Var.a, 0, H2, false);
                    if (Objects.equals(jd8Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = jd8Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(y3e.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // pe4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            fu7 fu7Var = this.j;
            fu7Var.getClass();
            fu7Var.d(j, j2);
        }
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        this.b = re4Var;
    }

    public final void g() {
        re4 re4Var = this.b;
        re4Var.getClass();
        re4Var.E0();
        this.b.S1(new ke0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // pe4
    public final void release() {
        fu7 fu7Var = this.j;
        if (fu7Var != null) {
            fu7Var.getClass();
        }
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }
}
