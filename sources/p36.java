// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class p36 implements za4 {
    public bb4 b;
    public byte c;
    public int d;
    public int e;
    public fp7 g;
    public sd3 h;
    public jj2 i;
    public qp7 j;
    public final m88 a = new m88(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, b31 b31Var) {
        String v;
        jj2 jj2Var;
        gk9 gk9Var;
        int i;
        fp7 fp7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        m88 m88Var = this.a;
        if (b == 0) {
            m88Var.K(2);
            ((sd3) ab4Var).c(m88Var.a, 0, 2, false);
            int H = m88Var.H();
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
            m88Var.K(2);
            ((sd3) ab4Var).d(m88Var.a, 0, 2, false);
            this.e = m88Var.H() - 2;
            ((sd3) ab4Var).m(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    cub.a();
                    return 0;
                }
                if (this.i == null || ab4Var != this.h) {
                    sd3 sd3Var = (sd3) ab4Var;
                    this.h = sd3Var;
                    this.i = new jj2(sd3Var, this.f);
                }
                qp7 qp7Var = this.j;
                qp7Var.getClass();
                int b2 = qp7Var.b(this.i, b31Var);
                if (b2 == 1) {
                    b31Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((sd3) ab4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                b31Var.a = j4;
                return 1;
            }
            sd3 sd3Var2 = (sd3) ab4Var;
            if (!sd3Var2.d(m88Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            sd3Var2.f = 0;
            if (this.j == null) {
                this.j = new qp7(drb.B, 8);
            }
            jj2 jj2Var2 = new jj2(sd3Var2, this.f);
            this.i = jj2Var2;
            if (!this.j.c(jj2Var2)) {
                g();
                return 0;
            }
            qp7 qp7Var2 = this.j;
            long j5 = this.f;
            bb4 bb4Var = this.b;
            bb4Var.getClass();
            qp7Var2.f(new jj2(j5, bb4Var, (byte) 9));
            fp7 fp7Var2 = this.g;
            fp7Var2.getClass();
            bb4 bb4Var2 = this.b;
            bb4Var2.getClass();
            wec r0 = bb4Var2.r0(1024, 4);
            hs4 hs4Var = new hs4();
            hs4Var.r = yn7.n("image/jpeg");
            hs4Var.l = new pn7(fp7Var2);
            m0c.v(hs4Var, r0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            m88 m88Var2 = new m88(this.e);
            ((sd3) ab4Var).c(m88Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(m88Var2.v()) && (v = m88Var2.v()) != null) {
                long j6 = ((sd3) ab4Var).c;
                if (j6 != -1) {
                    try {
                        jj2Var = ywd.a(v);
                    } catch (NumberFormatException | XmlPullParserException | p88 unused) {
                        rtd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        jj2Var = null;
                    }
                    if (jj2Var != null && (i = (gk9Var = (gk9) jj2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            dp7 dp7Var = (dp7) gk9Var.get(i2);
                            String str = dp7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= dp7Var.d;
                                j = 0;
                            } else {
                                j = j6 - dp7Var.c;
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
                            fp7Var = new fp7(j7, j8, jj2Var.b, j9, j10);
                            this.g = fp7Var;
                            if (fp7Var != null) {
                                this.f = fp7Var.d;
                            }
                        }
                    }
                }
                fp7Var = null;
                this.g = fp7Var;
                if (fp7Var != null) {
                }
            }
        } else {
            ((sd3) ab4Var).m(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        String v;
        m88 m88Var = this.a;
        m88Var.K(2);
        ((sd3) ab4Var).d(m88Var.a, 0, 2, false);
        if (m88Var.H() == 65496) {
            while (true) {
                sd3 sd3Var = (sd3) ab4Var;
                m88Var.K(2);
                sd3Var.d(m88Var.a, 0, 2, false);
                int H = m88Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                m88Var.K(2);
                sd3Var.d(m88Var.a, 0, 2, false);
                int H2 = m88Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    sd3Var.a(H2, false);
                } else {
                    m88Var.K(H2);
                    sd3Var.d(m88Var.a, 0, H2, false);
                    if (Objects.equals(m88Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = m88Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(ywd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // za4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            qp7 qp7Var = this.j;
            qp7Var.getClass();
            qp7Var.d(j, j2);
        }
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.b = bb4Var;
    }

    public final void g() {
        bb4 bb4Var = this.b;
        bb4Var.getClass();
        bb4Var.j0();
        this.b.u0(new zd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // za4
    public final void release() {
        qp7 qp7Var = this.j;
        if (qp7Var != null) {
            qp7Var.getClass();
        }
    }

    @Override // za4
    public final za4 a() {
        return this;
    }
}
