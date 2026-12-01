// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rz5 implements l94 {
    public n94 b;
    public byte c;
    public int d;
    public int e;
    public al7 g;
    public ic3 h;
    public bi2 i;
    public ll7 j;
    public final m28 a = new m28(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0189  */
    @Override // l94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(m94 m94Var, h21 h21Var) {
        String v;
        bi2 bi2Var;
        ce9 ce9Var;
        int i;
        al7 al7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        m28 m28Var = this.a;
        if (b == 0) {
            m28Var.K(2);
            ((ic3) m94Var).c(m28Var.a, 0, 2, false);
            int H = m28Var.H();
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
            m28Var.K(2);
            ((ic3) m94Var).d(m28Var.a, 0, 2, false);
            this.e = m28Var.H() - 2;
            ((ic3) m94Var).l(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    qmb.c();
                    return 0;
                }
                if (this.i == null || m94Var != this.h) {
                    ic3 ic3Var = (ic3) m94Var;
                    this.h = ic3Var;
                    this.i = new bi2(ic3Var, this.f);
                }
                ll7 ll7Var = this.j;
                ll7Var.getClass();
                int b2 = ll7Var.b(this.i, h21Var);
                if (b2 == 1) {
                    h21Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((ic3) m94Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                h21Var.a = j4;
                return 1;
            }
            ic3 ic3Var2 = (ic3) m94Var;
            if (!ic3Var2.d(m28Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            ic3Var2.f = 0;
            if (this.j == null) {
                this.j = new ll7(sjb.B, 8);
            }
            bi2 bi2Var2 = new bi2(ic3Var2, this.f);
            this.i = bi2Var2;
            if (!this.j.c(bi2Var2)) {
                g();
                return 0;
            }
            ll7 ll7Var2 = this.j;
            long j5 = this.f;
            n94 n94Var = this.b;
            n94Var.getClass();
            ll7Var2.f(new bi2(j5, n94Var, (byte) 8));
            al7 al7Var2 = this.g;
            al7Var2.getClass();
            n94 n94Var2 = this.b;
            n94Var2.getClass();
            a7c c0 = n94Var2.c0(1024, 4);
            jq4 jq4Var = new jq4();
            jq4Var.r = pj7.n("image/jpeg");
            jq4Var.l = new gj7(al7Var2);
            nsb.w(jq4Var, c0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            m28 m28Var2 = new m28(this.e);
            ((ic3) m94Var).c(m28Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(m28Var2.v()) && (v = m28Var2.v()) != null) {
                long j6 = ((ic3) m94Var).c;
                if (j6 != -1) {
                    try {
                        bi2Var = fod.a(v);
                    } catch (NumberFormatException | XmlPullParserException | p28 unused) {
                        ald.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        bi2Var = null;
                    }
                    if (bi2Var != null && (i = (ce9Var = (ce9) bi2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            yk7 yk7Var = (yk7) ce9Var.get(i2);
                            String str = yk7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= yk7Var.d;
                                j = 0;
                            } else {
                                j = j6 - yk7Var.c;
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
                            al7Var = new al7(j7, j8, bi2Var.b, j9, j10);
                            this.g = al7Var;
                            if (al7Var != null) {
                                this.f = al7Var.d;
                            }
                        }
                    }
                }
                al7Var = null;
                this.g = al7Var;
                if (al7Var != null) {
                }
            }
        } else {
            ((ic3) m94Var).l(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        String v;
        m28 m28Var = this.a;
        m28Var.K(2);
        ((ic3) m94Var).d(m28Var.a, 0, 2, false);
        if (m28Var.H() == 65496) {
            while (true) {
                ic3 ic3Var = (ic3) m94Var;
                m28Var.K(2);
                ic3Var.d(m28Var.a, 0, 2, false);
                int H = m28Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                m28Var.K(2);
                ic3Var.d(m28Var.a, 0, 2, false);
                int H2 = m28Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    ic3Var.a(H2, false);
                } else {
                    m28Var.K(H2);
                    ic3Var.d(m28Var.a, 0, H2, false);
                    if (Objects.equals(m28Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = m28Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(fod.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // l94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            ll7 ll7Var = this.j;
            ll7Var.getClass();
            ll7Var.d(j, j2);
        }
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        this.b = n94Var;
    }

    public final void g() {
        n94 n94Var = this.b;
        n94Var.getClass();
        n94Var.B();
        this.b.f0(new ad0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // l94
    public final void release() {
        ll7 ll7Var = this.j;
        if (ll7Var != null) {
            ll7Var.getClass();
        }
    }

    @Override // l94
    public final l94 a() {
        return this;
    }
}
