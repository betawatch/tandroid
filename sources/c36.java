// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class c36 implements cb4 {
    public eb4 b;
    public byte c;
    public int d;
    public int e;
    public bo7 g;
    public yd3 h;
    public jj2 i;
    public mo7 j;
    public final t68 a = new t68(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
        String v;
        jj2 jj2Var;
        ji9 ji9Var;
        int i;
        bo7 bo7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        t68 t68Var = this.a;
        if (b == 0) {
            t68Var.K(2);
            ((yd3) db4Var).d(t68Var.a, 0, 2, false);
            int H = t68Var.H();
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
            t68Var.K(2);
            ((yd3) db4Var).f(t68Var.a, 0, 2, false);
            this.e = t68Var.H() - 2;
            ((yd3) db4Var).l(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    trb.a();
                    return 0;
                }
                if (this.i == null || db4Var != this.h) {
                    yd3 yd3Var = (yd3) db4Var;
                    this.h = yd3Var;
                    this.i = new jj2(yd3Var, this.f);
                }
                mo7 mo7Var = this.j;
                mo7Var.getClass();
                int b2 = mo7Var.b(this.i, e31Var);
                if (b2 == 1) {
                    e31Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((yd3) db4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                e31Var.a = j4;
                return 1;
            }
            yd3 yd3Var2 = (yd3) db4Var;
            if (!yd3Var2.f(t68Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            yd3Var2.f = 0;
            if (this.j == null) {
                this.j = new mo7(uob.B, 8);
            }
            jj2 jj2Var2 = new jj2(yd3Var2, this.f);
            this.i = jj2Var2;
            if (!this.j.c(jj2Var2)) {
                g();
                return 0;
            }
            mo7 mo7Var2 = this.j;
            long j5 = this.f;
            eb4 eb4Var = this.b;
            eb4Var.getClass();
            mo7Var2.f(new jj2(j5, eb4Var, (byte) 9));
            bo7 bo7Var2 = this.g;
            bo7Var2.getClass();
            eb4 eb4Var2 = this.b;
            eb4Var2.getClass();
            fcc m0 = eb4Var2.m0(1024, 4);
            hs4 hs4Var = new hs4();
            hs4Var.r = um7.n("image/jpeg");
            hs4Var.l = new lm7(bo7Var2);
            l4c.v(hs4Var, m0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            t68 t68Var2 = new t68(this.e);
            ((yd3) db4Var).d(t68Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(t68Var2.v()) && (v = t68Var2.v()) != null) {
                long j6 = ((yd3) db4Var).c;
                if (j6 != -1) {
                    try {
                        jj2Var = ptd.a(v);
                    } catch (NumberFormatException | XmlPullParserException | w68 unused) {
                        lqd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        jj2Var = null;
                    }
                    if (jj2Var != null && (i = (ji9Var = (ji9) jj2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            zn7 zn7Var = (zn7) ji9Var.get(i2);
                            String str = zn7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= zn7Var.d;
                                j = 0;
                            } else {
                                j = j6 - zn7Var.c;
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
                            bo7Var = new bo7(j7, j8, jj2Var.b, j9, j10);
                            this.g = bo7Var;
                            if (bo7Var != null) {
                                this.f = bo7Var.d;
                            }
                        }
                    }
                }
                bo7Var = null;
                this.g = bo7Var;
                if (bo7Var != null) {
                }
            }
        } else {
            ((yd3) db4Var).l(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        String v;
        t68 t68Var = this.a;
        t68Var.K(2);
        ((yd3) db4Var).f(t68Var.a, 0, 2, false);
        if (t68Var.H() == 65496) {
            while (true) {
                yd3 yd3Var = (yd3) db4Var;
                t68Var.K(2);
                yd3Var.f(t68Var.a, 0, 2, false);
                int H = t68Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                t68Var.K(2);
                yd3Var.f(t68Var.a, 0, 2, false);
                int H2 = t68Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    yd3Var.a(H2, false);
                } else {
                    t68Var.K(H2);
                    yd3Var.f(t68Var.a, 0, H2, false);
                    if (Objects.equals(t68Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = t68Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(ptd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // cb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            mo7 mo7Var = this.j;
            mo7Var.getClass();
            mo7Var.d(j, j2);
        }
    }

    @Override // cb4
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.b = eb4Var;
    }

    public final void g() {
        eb4 eb4Var = this.b;
        eb4Var.getClass();
        eb4Var.C();
        this.b.w0(new zd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // cb4
    public final void release() {
        mo7 mo7Var = this.j;
        if (mo7Var != null) {
            mo7Var.getClass();
        }
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }
}
