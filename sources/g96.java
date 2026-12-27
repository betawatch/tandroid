// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g96 implements lf4 {
    public nf4 b;
    public byte c;
    public int d;
    public int e;
    public ou7 g;
    public og3 h;
    public fl2 i;
    public zu7 j;
    public final td8 a = new td8(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(mf4 mf4Var, p41 p41Var) {
        String v;
        fl2 fl2Var;
        up9 up9Var;
        int i;
        ou7 ou7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        td8 td8Var = this.a;
        if (b == 0) {
            td8Var.K(2);
            ((og3) mf4Var).d(td8Var.a, 0, 2, false);
            int H = td8Var.H();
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
            td8Var.K(2);
            ((og3) mf4Var).e(td8Var.a, 0, 2, false);
            this.e = td8Var.H() - 2;
            ((og3) mf4Var).j(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    ujd.a();
                    return 0;
                }
                if (this.i == null || mf4Var != this.h) {
                    og3 og3Var = (og3) mf4Var;
                    this.h = og3Var;
                    this.i = new fl2(og3Var, this.f);
                }
                zu7 zu7Var = this.j;
                zu7Var.getClass();
                int b2 = zu7Var.b(this.i, p41Var);
                if (b2 == 1) {
                    p41Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((og3) mf4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                p41Var.a = j4;
                return 1;
            }
            og3 og3Var2 = (og3) mf4Var;
            if (!og3Var2.e(td8Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            og3Var2.f = 0;
            if (this.j == null) {
                this.j = new zu7(lxb.E, 8);
            }
            fl2 fl2Var2 = new fl2(og3Var2, this.f);
            this.i = fl2Var2;
            if (!this.j.c(fl2Var2)) {
                g();
                return 0;
            }
            zu7 zu7Var2 = this.j;
            long j5 = this.f;
            nf4 nf4Var = this.b;
            nf4Var.getClass();
            zu7Var2.f(new fl2(j5, nf4Var, (byte) 10));
            ou7 ou7Var2 = this.g;
            ou7Var2.getClass();
            nf4 nf4Var2 = this.b;
            nf4Var2.getClass();
            m4e D0 = nf4Var2.D0(1024, 4);
            ax4 ax4Var = new ax4();
            ax4Var.r = ht7.n("image/jpeg");
            ax4Var.l = new ys7(ou7Var2);
            uwb.t(ax4Var, D0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            td8 td8Var2 = new td8(this.e);
            ((og3) mf4Var).d(td8Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(td8Var2.v()) && (v = td8Var2.v()) != null) {
                long j6 = ((og3) mf4Var).c;
                if (j6 != -1) {
                    try {
                        fl2Var = kof.a(v);
                    } catch (NumberFormatException | XmlPullParserException | wd8 unused) {
                        flf.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        fl2Var = null;
                    }
                    if (fl2Var != null && (i = (up9Var = (up9) fl2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            mu7 mu7Var = (mu7) up9Var.get(i2);
                            String str = mu7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= mu7Var.d;
                                j = 0;
                            } else {
                                j = j6 - mu7Var.c;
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
                            ou7Var = new ou7(j7, j8, fl2Var.b, j9, j10);
                            this.g = ou7Var;
                            if (ou7Var != null) {
                                this.f = ou7Var.d;
                            }
                        }
                    }
                }
                ou7Var = null;
                this.g = ou7Var;
                if (ou7Var != null) {
                }
            }
        } else {
            ((og3) mf4Var).j(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        String v;
        td8 td8Var = this.a;
        td8Var.K(2);
        ((og3) mf4Var).e(td8Var.a, 0, 2, false);
        if (td8Var.H() == 65496) {
            while (true) {
                og3 og3Var = (og3) mf4Var;
                td8Var.K(2);
                og3Var.e(td8Var.a, 0, 2, false);
                int H = td8Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                td8Var.K(2);
                og3Var.e(td8Var.a, 0, 2, false);
                int H2 = td8Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    og3Var.a(H2, false);
                } else {
                    td8Var.K(H2);
                    og3Var.e(td8Var.a, 0, H2, false);
                    if (Objects.equals(td8Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = td8Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(kof.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // lf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            zu7 zu7Var = this.j;
            zu7Var.getClass();
            zu7Var.d(j, j2);
        }
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.b = nf4Var;
    }

    public final void g() {
        nf4 nf4Var = this.b;
        nf4Var.getClass();
        nf4Var.S();
        this.b.E0(new if0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // lf4
    public final void release() {
        zu7 zu7Var = this.j;
        if (zu7Var != null) {
            zu7Var.getClass();
        }
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }
}
