// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class l06 implements fa4 {
    public ha4 b;
    public byte c;
    public int d;
    public int e;
    public ql7 g;
    public bd3 h;
    public oi2 i;
    public bm7 j;
    public final d38 a = new d38(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0189  */
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, t21 t21Var) {
        String v;
        oi2 oi2Var;
        te9 te9Var;
        int i;
        ql7 ql7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        d38 d38Var = this.a;
        if (b == 0) {
            d38Var.K(2);
            ((bd3) ga4Var).c(d38Var.a, 0, 2, false);
            int H = d38Var.H();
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
            d38Var.K(2);
            ((bd3) ga4Var).d(d38Var.a, 0, 2, false);
            this.e = d38Var.H() - 2;
            ((bd3) ga4Var).l(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    knb.c();
                    return 0;
                }
                if (this.i == null || ga4Var != this.h) {
                    bd3 bd3Var = (bd3) ga4Var;
                    this.h = bd3Var;
                    this.i = new oi2(bd3Var, this.f);
                }
                bm7 bm7Var = this.j;
                bm7Var.getClass();
                int b2 = bm7Var.b(this.i, t21Var);
                if (b2 == 1) {
                    t21Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((bd3) ga4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                t21Var.a = j4;
                return 1;
            }
            bd3 bd3Var2 = (bd3) ga4Var;
            if (!bd3Var2.d(d38Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            bd3Var2.f = 0;
            if (this.j == null) {
                this.j = new bm7(mkb.B, 8);
            }
            oi2 oi2Var2 = new oi2(bd3Var2, this.f);
            this.i = oi2Var2;
            if (!this.j.c(oi2Var2)) {
                g();
                return 0;
            }
            bm7 bm7Var2 = this.j;
            long j5 = this.f;
            ha4 ha4Var = this.b;
            ha4Var.getClass();
            bm7Var2.f(new oi2(j5, ha4Var, (byte) 8));
            ql7 ql7Var2 = this.g;
            ql7Var2.getClass();
            ha4 ha4Var2 = this.b;
            ha4Var2.getClass();
            v7c e0 = ha4Var2.e0(1024, 4);
            cr4 cr4Var = new cr4();
            cr4Var.r = jk7.n("image/jpeg");
            cr4Var.l = new ak7(ql7Var2);
            utb.v(cr4Var, e0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            d38 d38Var2 = new d38(this.e);
            ((bd3) ga4Var).c(d38Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(d38Var2.v()) && (v = d38Var2.v()) != null) {
                long j6 = ((bd3) ga4Var).c;
                if (j6 != -1) {
                    try {
                        oi2Var = gpd.a(v);
                    } catch (g38 | NumberFormatException | XmlPullParserException unused) {
                        bmd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        oi2Var = null;
                    }
                    if (oi2Var != null && (i = (te9Var = (te9) oi2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            ol7 ol7Var = (ol7) te9Var.get(i2);
                            String str = ol7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= ol7Var.d;
                                j = 0;
                            } else {
                                j = j6 - ol7Var.c;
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
                            ql7Var = new ql7(j7, j8, oi2Var.b, j9, j10);
                            this.g = ql7Var;
                            if (ql7Var != null) {
                                this.f = ql7Var.d;
                            }
                        }
                    }
                }
                ql7Var = null;
                this.g = ql7Var;
                if (ql7Var != null) {
                }
            }
        } else {
            ((bd3) ga4Var).l(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        String v;
        d38 d38Var = this.a;
        d38Var.K(2);
        ((bd3) ga4Var).d(d38Var.a, 0, 2, false);
        if (d38Var.H() == 65496) {
            while (true) {
                bd3 bd3Var = (bd3) ga4Var;
                d38Var.K(2);
                bd3Var.d(d38Var.a, 0, 2, false);
                int H = d38Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                d38Var.K(2);
                bd3Var.d(d38Var.a, 0, 2, false);
                int H2 = d38Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    bd3Var.a(H2, false);
                } else {
                    d38Var.K(H2);
                    bd3Var.d(d38Var.a, 0, H2, false);
                    if (Objects.equals(d38Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = d38Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(gpd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // fa4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            bm7 bm7Var = this.j;
            bm7Var.getClass();
            bm7Var.d(j, j2);
        }
    }

    @Override // fa4
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.b = ha4Var;
    }

    public final void g() {
        ha4 ha4Var = this.b;
        ha4Var.getClass();
        ha4Var.B();
        this.b.m0(new nd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // fa4
    public final void release() {
        bm7 bm7Var = this.j;
        if (bm7Var != null) {
            bm7Var.getClass();
        }
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }
}
