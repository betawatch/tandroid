// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class v06 implements ea4 {
    public ga4 b;
    public byte c;
    public int d;
    public int e;
    public bm7 g;
    public bd3 h;
    public oi2 i;
    public mm7 j;
    public final l48 a = new l48(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0189  */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, u21 u21Var) {
        String v;
        oi2 oi2Var;
        yf9 yf9Var;
        int i;
        bm7 bm7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        l48 l48Var = this.a;
        if (b == 0) {
            l48Var.K(2);
            ((bd3) fa4Var).c(l48Var.a, 0, 2, false);
            int H = l48Var.H();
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
            l48Var.K(2);
            ((bd3) fa4Var).d(l48Var.a, 0, 2, false);
            this.e = l48Var.H() - 2;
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
                    xob.b();
                    return 0;
                }
                if (this.i == null || fa4Var != this.h) {
                    bd3 bd3Var = (bd3) fa4Var;
                    this.h = bd3Var;
                    this.i = new oi2(bd3Var, this.f);
                }
                mm7 mm7Var = this.j;
                mm7Var.getClass();
                int b2 = mm7Var.b(this.i, u21Var);
                if (b2 == 1) {
                    u21Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((bd3) fa4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                u21Var.a = j4;
                return 1;
            }
            bd3 bd3Var2 = (bd3) fa4Var;
            if (!bd3Var2.d(l48Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            bd3Var2.f = 0;
            if (this.j == null) {
                this.j = new mm7(zlb.B, 8);
            }
            oi2 oi2Var2 = new oi2(bd3Var2, this.f);
            this.i = oi2Var2;
            if (!this.j.c(oi2Var2)) {
                g();
                return 0;
            }
            mm7 mm7Var2 = this.j;
            long j5 = this.f;
            ga4 ga4Var = this.b;
            ga4Var.getClass();
            mm7Var2.f(new oi2(j5, ga4Var, (byte) 8));
            bm7 bm7Var2 = this.g;
            bm7Var2.getClass();
            ga4 ga4Var2 = this.b;
            ga4Var2.getClass();
            j9c e0 = ga4Var2.e0(1024, 4);
            lr4 lr4Var = new lr4();
            lr4Var.r = uk7.n("image/jpeg");
            lr4Var.l = new lk7(bm7Var2);
            wub.w(lr4Var, e0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            l48 l48Var2 = new l48(this.e);
            ((bd3) fa4Var).c(l48Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(l48Var2.v()) && (v = l48Var2.v()) != null) {
                long j6 = ((bd3) fa4Var).c;
                if (j6 != -1) {
                    try {
                        oi2Var = vqd.a(v);
                    } catch (NumberFormatException | o48 | XmlPullParserException unused) {
                        qnd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        oi2Var = null;
                    }
                    if (oi2Var != null && (i = (yf9Var = (yf9) oi2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            zl7 zl7Var = (zl7) yf9Var.get(i2);
                            String str = zl7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= zl7Var.d;
                                j = 0;
                            } else {
                                j = j6 - zl7Var.c;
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
                            bm7Var = new bm7(j7, j8, oi2Var.b, j9, j10);
                            this.g = bm7Var;
                            if (bm7Var != null) {
                                this.f = bm7Var.d;
                            }
                        }
                    }
                }
                bm7Var = null;
                this.g = bm7Var;
                if (bm7Var != null) {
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
        l48 l48Var = this.a;
        l48Var.K(2);
        ((bd3) fa4Var).d(l48Var.a, 0, 2, false);
        if (l48Var.H() == 65496) {
            while (true) {
                bd3 bd3Var = (bd3) fa4Var;
                l48Var.K(2);
                bd3Var.d(l48Var.a, 0, 2, false);
                int H = l48Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                l48Var.K(2);
                bd3Var.d(l48Var.a, 0, 2, false);
                int H2 = l48Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    bd3Var.a(H2, false);
                } else {
                    l48Var.K(H2);
                    bd3Var.d(l48Var.a, 0, H2, false);
                    if (Objects.equals(l48Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = l48Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(vqd.a[i] + "=\"1\"")) {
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
            mm7 mm7Var = this.j;
            mm7Var.getClass();
            mm7Var.d(j, j2);
        }
    }

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.b = ga4Var;
    }

    public final void g() {
        ga4 ga4Var = this.b;
        ga4Var.getClass();
        ga4Var.B();
        this.b.m0(new od0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // ea4
    public final void release() {
        mm7 mm7Var = this.j;
        if (mm7Var != null) {
            mm7Var.getClass();
        }
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }
}
