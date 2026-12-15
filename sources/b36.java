// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b36 implements bb4 {
    public db4 b;
    public byte c;
    public int d;
    public int e;
    public ao7 g;
    public yd3 h;
    public jj2 i;
    public lo7 j;
    public final s68 a = new s68(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // bb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(cb4 cb4Var, e31 e31Var) {
        String v;
        jj2 jj2Var;
        ii9 ii9Var;
        int i;
        ao7 ao7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        s68 s68Var = this.a;
        if (b == 0) {
            s68Var.K(2);
            ((yd3) cb4Var).d(s68Var.a, 0, 2, false);
            int H = s68Var.H();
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
            s68Var.K(2);
            ((yd3) cb4Var).f(s68Var.a, 0, 2, false);
            this.e = s68Var.H() - 2;
            ((yd3) cb4Var).l(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    prb.a();
                    return 0;
                }
                if (this.i == null || cb4Var != this.h) {
                    yd3 yd3Var = (yd3) cb4Var;
                    this.h = yd3Var;
                    this.i = new jj2(yd3Var, this.f);
                }
                lo7 lo7Var = this.j;
                lo7Var.getClass();
                int b2 = lo7Var.b(this.i, e31Var);
                if (b2 == 1) {
                    e31Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((yd3) cb4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                e31Var.a = j4;
                return 1;
            }
            yd3 yd3Var2 = (yd3) cb4Var;
            if (!yd3Var2.f(s68Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            yd3Var2.f = 0;
            if (this.j == null) {
                this.j = new lo7(rob.B, 8);
            }
            jj2 jj2Var2 = new jj2(yd3Var2, this.f);
            this.i = jj2Var2;
            if (!this.j.c(jj2Var2)) {
                g();
                return 0;
            }
            lo7 lo7Var2 = this.j;
            long j5 = this.f;
            db4 db4Var = this.b;
            db4Var.getClass();
            lo7Var2.f(new jj2(j5, db4Var, (byte) 9));
            ao7 ao7Var2 = this.g;
            ao7Var2.getClass();
            db4 db4Var2 = this.b;
            db4Var2.getClass();
            dcc m0 = db4Var2.m0(1024, 4);
            gs4 gs4Var = new gs4();
            gs4Var.r = tm7.n("image/jpeg");
            gs4Var.l = new km7(ao7Var2);
            j4c.v(gs4Var, m0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            s68 s68Var2 = new s68(this.e);
            ((yd3) cb4Var).d(s68Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(s68Var2.v()) && (v = s68Var2.v()) != null) {
                long j6 = ((yd3) cb4Var).c;
                if (j6 != -1) {
                    try {
                        jj2Var = ntd.a(v);
                    } catch (NumberFormatException | XmlPullParserException | v68 unused) {
                        jqd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        jj2Var = null;
                    }
                    if (jj2Var != null && (i = (ii9Var = (ii9) jj2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            yn7 yn7Var = (yn7) ii9Var.get(i2);
                            String str = yn7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= yn7Var.d;
                                j = 0;
                            } else {
                                j = j6 - yn7Var.c;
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
                            ao7Var = new ao7(j7, j8, jj2Var.b, j9, j10);
                            this.g = ao7Var;
                            if (ao7Var != null) {
                                this.f = ao7Var.d;
                            }
                        }
                    }
                }
                ao7Var = null;
                this.g = ao7Var;
                if (ao7Var != null) {
                }
            }
        } else {
            ((yd3) cb4Var).l(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        String v;
        s68 s68Var = this.a;
        s68Var.K(2);
        ((yd3) cb4Var).f(s68Var.a, 0, 2, false);
        if (s68Var.H() == 65496) {
            while (true) {
                yd3 yd3Var = (yd3) cb4Var;
                s68Var.K(2);
                yd3Var.f(s68Var.a, 0, 2, false);
                int H = s68Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                s68Var.K(2);
                yd3Var.f(s68Var.a, 0, 2, false);
                int H2 = s68Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    yd3Var.a(H2, false);
                } else {
                    s68Var.K(H2);
                    yd3Var.f(s68Var.a, 0, H2, false);
                    if (Objects.equals(s68Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = s68Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(ntd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // bb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            lo7 lo7Var = this.j;
            lo7Var.getClass();
            lo7Var.d(j, j2);
        }
    }

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        this.b = db4Var;
    }

    public final void g() {
        db4 db4Var = this.b;
        db4Var.getClass();
        db4Var.C();
        this.b.w0(new zd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // bb4
    public final void release() {
        lo7 lo7Var = this.j;
        if (lo7Var != null) {
            lo7Var.getClass();
        }
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }
}
