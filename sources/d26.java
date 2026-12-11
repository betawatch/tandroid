// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class d26 implements la4 {
    public na4 b;
    public byte c;
    public int d;
    public int e;
    public an7 g;
    public kd3 h;
    public xi2 i;
    public ln7 j;
    public final o58 a = new o58(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0189  */
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ma4 ma4Var, e31 e31Var) {
        String v;
        xi2 xi2Var;
        dh9 dh9Var;
        int i;
        an7 an7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        o58 o58Var = this.a;
        if (b == 0) {
            o58Var.K(2);
            ((kd3) ma4Var).c(o58Var.a, 0, 2, false);
            int H = o58Var.H();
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
            o58Var.K(2);
            ((kd3) ma4Var).d(o58Var.a, 0, 2, false);
            this.e = o58Var.H() - 2;
            ((kd3) ma4Var).l(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    xpb.b();
                    return 0;
                }
                if (this.i == null || ma4Var != this.h) {
                    kd3 kd3Var = (kd3) ma4Var;
                    this.h = kd3Var;
                    this.i = new xi2(kd3Var, this.f);
                }
                ln7 ln7Var = this.j;
                ln7Var.getClass();
                int b2 = ln7Var.b(this.i, e31Var);
                if (b2 == 1) {
                    e31Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((kd3) ma4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                e31Var.a = j4;
                return 1;
            }
            kd3 kd3Var2 = (kd3) ma4Var;
            if (!kd3Var2.d(o58Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            kd3Var2.f = 0;
            if (this.j == null) {
                this.j = new ln7(zmb.B, 8);
            }
            xi2 xi2Var2 = new xi2(kd3Var2, this.f);
            this.i = xi2Var2;
            if (!this.j.c(xi2Var2)) {
                g();
                return 0;
            }
            ln7 ln7Var2 = this.j;
            long j5 = this.f;
            na4 na4Var = this.b;
            na4Var.getClass();
            ln7Var2.f(new xi2(j5, na4Var, (byte) 8));
            an7 an7Var2 = this.g;
            an7Var2.getClass();
            na4 na4Var2 = this.b;
            na4Var2.getClass();
            dac o0 = na4Var2.o0(1024, 4);
            rr4 rr4Var = new rr4();
            rr4Var.r = tl7.n("image/jpeg");
            rr4Var.l = new kl7(an7Var2);
            gwb.v(rr4Var, o0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            o58 o58Var2 = new o58(this.e);
            ((kd3) ma4Var).c(o58Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(o58Var2.v()) && (v = o58Var2.v()) != null) {
                long j6 = ((kd3) ma4Var).c;
                if (j6 != -1) {
                    try {
                        xi2Var = mrd.a(v);
                    } catch (NumberFormatException | XmlPullParserException | r58 unused) {
                        hod.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        xi2Var = null;
                    }
                    if (xi2Var != null && (i = (dh9Var = (dh9) xi2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            ym7 ym7Var = (ym7) dh9Var.get(i2);
                            String str = ym7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= ym7Var.d;
                                j = 0;
                            } else {
                                j = j6 - ym7Var.c;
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
                            an7Var = new an7(j7, j8, xi2Var.b, j9, j10);
                            this.g = an7Var;
                            if (an7Var != null) {
                                this.f = an7Var.d;
                            }
                        }
                    }
                }
                an7Var = null;
                this.g = an7Var;
                if (an7Var != null) {
                }
            }
        } else {
            ((kd3) ma4Var).l(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        String v;
        o58 o58Var = this.a;
        o58Var.K(2);
        ((kd3) ma4Var).d(o58Var.a, 0, 2, false);
        if (o58Var.H() == 65496) {
            while (true) {
                kd3 kd3Var = (kd3) ma4Var;
                o58Var.K(2);
                kd3Var.d(o58Var.a, 0, 2, false);
                int H = o58Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                o58Var.K(2);
                kd3Var.d(o58Var.a, 0, 2, false);
                int H2 = o58Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    kd3Var.a(H2, false);
                } else {
                    o58Var.K(H2);
                    kd3Var.d(o58Var.a, 0, H2, false);
                    if (Objects.equals(o58Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = o58Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(mrd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // la4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            ln7 ln7Var = this.j;
            ln7Var.getClass();
            ln7Var.d(j, j2);
        }
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.b = na4Var;
    }

    public final void g() {
        na4 na4Var = this.b;
        na4Var.getClass();
        na4Var.B();
        this.b.Q0(new yd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // la4
    public final void release() {
        ln7 ln7Var = this.j;
        if (ln7Var != null) {
            ln7Var.getClass();
        }
    }

    @Override // la4
    public final la4 a() {
        return this;
    }
}
