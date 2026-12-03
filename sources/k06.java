// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class k06 implements ea4 {
    public ga4 b;
    public byte c;
    public int d;
    public int e;
    public pl7 g;
    public bd3 h;
    public oi2 i;
    public am7 j;
    public final c38 a = new c38(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0189  */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, t21 t21Var) {
        String v;
        oi2 oi2Var;
        se9 se9Var;
        int i;
        pl7 pl7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        c38 c38Var = this.a;
        if (b == 0) {
            c38Var.K(2);
            ((bd3) fa4Var).c(c38Var.a, 0, 2, false);
            int H = c38Var.H();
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
            c38Var.K(2);
            ((bd3) fa4Var).d(c38Var.a, 0, 2, false);
            this.e = c38Var.H() - 2;
            ((bd3) fa4Var).l(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    jnb.c();
                    return 0;
                }
                if (this.i == null || fa4Var != this.h) {
                    bd3 bd3Var = (bd3) fa4Var;
                    this.h = bd3Var;
                    this.i = new oi2(bd3Var, this.f);
                }
                am7 am7Var = this.j;
                am7Var.getClass();
                int b2 = am7Var.b(this.i, t21Var);
                if (b2 == 1) {
                    t21Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((bd3) fa4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                t21Var.a = j4;
                return 1;
            }
            bd3 bd3Var2 = (bd3) fa4Var;
            if (!bd3Var2.d(c38Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            bd3Var2.f = 0;
            if (this.j == null) {
                this.j = new am7(lkb.B, 8);
            }
            oi2 oi2Var2 = new oi2(bd3Var2, this.f);
            this.i = oi2Var2;
            if (!this.j.c(oi2Var2)) {
                g();
                return 0;
            }
            am7 am7Var2 = this.j;
            long j5 = this.f;
            ga4 ga4Var = this.b;
            ga4Var.getClass();
            am7Var2.f(new oi2(j5, ga4Var, (byte) 8));
            pl7 pl7Var2 = this.g;
            pl7Var2.getClass();
            ga4 ga4Var2 = this.b;
            ga4Var2.getClass();
            u7c e0 = ga4Var2.e0(1024, 4);
            br4 br4Var = new br4();
            br4Var.r = ik7.n("image/jpeg");
            br4Var.l = new zj7(pl7Var2);
            ttb.v(br4Var, e0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            c38 c38Var2 = new c38(this.e);
            ((bd3) fa4Var).c(c38Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(c38Var2.v()) && (v = c38Var2.v()) != null) {
                long j6 = ((bd3) fa4Var).c;
                if (j6 != -1) {
                    try {
                        oi2Var = fpd.a(v);
                    } catch (f38 | NumberFormatException | XmlPullParserException unused) {
                        amd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        oi2Var = null;
                    }
                    if (oi2Var != null && (i = (se9Var = (se9) oi2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            nl7 nl7Var = (nl7) se9Var.get(i2);
                            String str = nl7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= nl7Var.d;
                                j = 0;
                            } else {
                                j = j6 - nl7Var.c;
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
                            pl7Var = new pl7(j7, j8, oi2Var.b, j9, j10);
                            this.g = pl7Var;
                            if (pl7Var != null) {
                                this.f = pl7Var.d;
                            }
                        }
                    }
                }
                pl7Var = null;
                this.g = pl7Var;
                if (pl7Var != null) {
                }
            }
        } else {
            ((bd3) fa4Var).l(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        String v;
        c38 c38Var = this.a;
        c38Var.K(2);
        ((bd3) fa4Var).d(c38Var.a, 0, 2, false);
        if (c38Var.H() == 65496) {
            while (true) {
                bd3 bd3Var = (bd3) fa4Var;
                c38Var.K(2);
                bd3Var.d(c38Var.a, 0, 2, false);
                int H = c38Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                c38Var.K(2);
                bd3Var.d(c38Var.a, 0, 2, false);
                int H2 = c38Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    bd3Var.a(H2, false);
                } else {
                    c38Var.K(H2);
                    bd3Var.d(c38Var.a, 0, H2, false);
                    if (Objects.equals(c38Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = c38Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(fpd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // ea4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            am7 am7Var = this.j;
            am7Var.getClass();
            am7Var.d(j, j2);
        }
    }

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.b = ga4Var;
    }

    public final void g() {
        ga4 ga4Var = this.b;
        ga4Var.getClass();
        ga4Var.B();
        this.b.m0(new nd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // ea4
    public final void release() {
        am7 am7Var = this.j;
        if (am7Var != null) {
            am7Var.getClass();
        }
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }
}
