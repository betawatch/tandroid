// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n96 implements rf4 {
    public tf4 b;
    public byte c;
    public int d;
    public int e;
    public su7 g;
    public vg3 h;
    public nl2 i;
    public dv7 j;
    public final yd8 a = new yd8(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(sf4 sf4Var, u41 u41Var) {
        String v;
        nl2 nl2Var;
        zp9 zp9Var;
        int i;
        su7 su7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        yd8 yd8Var = this.a;
        if (b == 0) {
            yd8Var.K(2);
            ((vg3) sf4Var).f(yd8Var.a, 0, 2, false);
            int H = yd8Var.H();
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
            yd8Var.K(2);
            ((vg3) sf4Var).h(yd8Var.a, 0, 2, false);
            this.e = yd8Var.H() - 2;
            ((vg3) sf4Var).i(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    qac.e();
                    return 0;
                }
                if (this.i == null || sf4Var != this.h) {
                    vg3 vg3Var = (vg3) sf4Var;
                    this.h = vg3Var;
                    this.i = new nl2(vg3Var, this.f);
                }
                dv7 dv7Var = this.j;
                dv7Var.getClass();
                int b2 = dv7Var.b(this.i, u41Var);
                if (b2 == 1) {
                    u41Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((vg3) sf4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                u41Var.a = j4;
                return 1;
            }
            vg3 vg3Var2 = (vg3) sf4Var;
            if (!vg3Var2.h(yd8Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            vg3Var2.f = 0;
            if (this.j == null) {
                this.j = new dv7(sxb.E, 8);
            }
            nl2 nl2Var2 = new nl2(vg3Var2, this.f);
            this.i = nl2Var2;
            if (!this.j.c(nl2Var2)) {
                g();
                return 0;
            }
            dv7 dv7Var2 = this.j;
            long j5 = this.f;
            tf4 tf4Var = this.b;
            tf4Var.getClass();
            dv7Var2.f(new nl2(j5, tf4Var, (byte) 10));
            su7 su7Var2 = this.g;
            su7Var2.getClass();
            tf4 tf4Var2 = this.b;
            tf4Var2.getClass();
            llc m1 = tf4Var2.m1(1024, 4);
            fx4 fx4Var = new fx4();
            fx4Var.r = lt7.n("image/jpeg");
            fx4Var.l = new ct7(su7Var2);
            bxb.t(fx4Var, m1);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            yd8 yd8Var2 = new yd8(this.e);
            ((vg3) sf4Var).f(yd8Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(yd8Var2.v()) && (v = yd8Var2.v()) != null) {
                long j6 = ((vg3) sf4Var).c;
                if (j6 != -1) {
                    try {
                        nl2Var = i5e.a(v);
                    } catch (be8 | NumberFormatException | XmlPullParserException unused) {
                        b2e.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        nl2Var = null;
                    }
                    if (nl2Var != null && (i = (zp9Var = (zp9) nl2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            qu7 qu7Var = (qu7) zp9Var.get(i2);
                            String str = qu7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= qu7Var.d;
                                j = 0;
                            } else {
                                j = j6 - qu7Var.c;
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
                            su7Var = new su7(j7, j8, nl2Var.b, j9, j10);
                            this.g = su7Var;
                            if (su7Var != null) {
                                this.f = su7Var.d;
                            }
                        }
                    }
                }
                su7Var = null;
                this.g = su7Var;
                if (su7Var != null) {
                }
            }
        } else {
            ((vg3) sf4Var).i(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        String v;
        yd8 yd8Var = this.a;
        yd8Var.K(2);
        ((vg3) sf4Var).h(yd8Var.a, 0, 2, false);
        if (yd8Var.H() == 65496) {
            while (true) {
                vg3 vg3Var = (vg3) sf4Var;
                yd8Var.K(2);
                vg3Var.h(yd8Var.a, 0, 2, false);
                int H = yd8Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                yd8Var.K(2);
                vg3Var.h(yd8Var.a, 0, 2, false);
                int H2 = yd8Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    vg3Var.a(H2, false);
                } else {
                    yd8Var.K(H2);
                    vg3Var.h(yd8Var.a, 0, H2, false);
                    if (Objects.equals(yd8Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = yd8Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(i5e.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // rf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            dv7 dv7Var = this.j;
            dv7Var.getClass();
            dv7Var.d(j, j2);
        }
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        this.b = tf4Var;
    }

    public final void g() {
        tf4 tf4Var = this.b;
        tf4Var.getClass();
        tf4Var.Z();
        this.b.z1(new kf0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // rf4
    public final void release() {
        dv7 dv7Var = this.j;
        if (dv7Var != null) {
            dv7Var.getClass();
        }
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }
}
