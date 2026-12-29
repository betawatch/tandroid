// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m36 implements xb4 {
    public zb4 b;
    public byte c;
    public int d;
    public int e;
    public ep7 g;
    public td3 h;
    public ui2 i;
    public pp7 j;
    public final r88 a = new r88(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
        String v;
        ui2 ui2Var;
        gj9 gj9Var;
        int i;
        ep7 ep7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        r88 r88Var = this.a;
        if (b == 0) {
            r88Var.K(2);
            ((td3) yb4Var).g(r88Var.a, 0, 2, false);
            int H = r88Var.H();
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
            r88Var.K(2);
            ((td3) yb4Var).i(r88Var.a, 0, 2, false);
            this.e = r88Var.H() - 2;
            ((td3) yb4Var).h(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    rfe.a();
                    return 0;
                }
                if (this.i == null || yb4Var != this.h) {
                    td3 td3Var = (td3) yb4Var;
                    this.h = td3Var;
                    this.i = new ui2(td3Var, this.f);
                }
                pp7 pp7Var = this.j;
                pp7Var.getClass();
                int b2 = pp7Var.b(this.i, p31Var);
                if (b2 == 1) {
                    p31Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((td3) yb4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                p31Var.a = j4;
                return 1;
            }
            td3 td3Var2 = (td3) yb4Var;
            if (!td3Var2.i(r88Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            td3Var2.f = 0;
            if (this.j == null) {
                this.j = new pp7(dpb.E, 8);
            }
            ui2 ui2Var2 = new ui2(td3Var2, this.f);
            this.i = ui2Var2;
            if (!this.j.c(ui2Var2)) {
                g();
                return 0;
            }
            pp7 pp7Var2 = this.j;
            long j5 = this.f;
            zb4 zb4Var = this.b;
            zb4Var.getClass();
            pp7Var2.f(new ui2(j5, zb4Var, (byte) 10));
            ep7 ep7Var2 = this.g;
            ep7Var2.getClass();
            zb4 zb4Var2 = this.b;
            zb4Var2.getClass();
            e0f Z0 = zb4Var2.Z0(1024, 4);
            dt4 dt4Var = new dt4();
            dt4Var.r = xn7.n("image/jpeg");
            dt4Var.l = new on7(ep7Var2);
            mob.u(dt4Var, Z0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            r88 r88Var2 = new r88(this.e);
            ((td3) yb4Var).g(r88Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(r88Var2.v()) && (v = r88Var2.v()) != null) {
                long j6 = ((td3) yb4Var).c;
                if (j6 != -1) {
                    try {
                        ui2Var = zjg.a(v);
                    } catch (NumberFormatException | XmlPullParserException | u88 unused) {
                        tgg.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ui2Var = null;
                    }
                    if (ui2Var != null && (i = (gj9Var = (gj9) ui2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            cp7 cp7Var = (cp7) gj9Var.get(i2);
                            String str = cp7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= cp7Var.d;
                                j = 0;
                            } else {
                                j = j6 - cp7Var.c;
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
                            ep7Var = new ep7(j7, j8, ui2Var.b, j9, j10);
                            this.g = ep7Var;
                            if (ep7Var != null) {
                                this.f = ep7Var.d;
                            }
                        }
                    }
                }
                ep7Var = null;
                this.g = ep7Var;
                if (ep7Var != null) {
                }
            }
        } else {
            ((td3) yb4Var).h(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        String v;
        r88 r88Var = this.a;
        r88Var.K(2);
        ((td3) yb4Var).i(r88Var.a, 0, 2, false);
        if (r88Var.H() == 65496) {
            while (true) {
                td3 td3Var = (td3) yb4Var;
                r88Var.K(2);
                td3Var.i(r88Var.a, 0, 2, false);
                int H = r88Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                r88Var.K(2);
                td3Var.i(r88Var.a, 0, 2, false);
                int H2 = r88Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    td3Var.a(H2, false);
                } else {
                    r88Var.K(H2);
                    td3Var.i(r88Var.a, 0, H2, false);
                    if (Objects.equals(r88Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = r88Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(zjg.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // xb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            pp7 pp7Var = this.j;
            pp7Var.getClass();
            pp7Var.d(j, j2);
        }
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.b = zb4Var;
    }

    public final void g() {
        zb4 zb4Var = this.b;
        zb4Var.getClass();
        zb4Var.z0();
        this.b.h1(new pe0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // xb4
    public final void release() {
        pp7 pp7Var = this.j;
        if (pp7Var != null) {
            pp7Var.getClass();
        }
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }
}
