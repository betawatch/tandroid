// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ly5 implements h94 {
    public j94 b;
    public byte c;
    public int d;
    public int e;
    public sj7 g;
    public kc3 h;
    public gi2 i;
    public dk7 j;
    public final n08 a = new n08(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018a  */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
        String v;
        gi2 gi2Var;
        bc9 bc9Var;
        int i;
        sj7 sj7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        n08 n08Var = this.a;
        if (b == 0) {
            n08Var.K(2);
            ((kc3) i94Var).c(n08Var.a, 0, 2, false);
            int H = n08Var.H();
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
            n08Var.K(2);
            ((kc3) i94Var).d(n08Var.a, 0, 2, false);
            this.e = n08Var.H() - 2;
            ((kc3) i94Var).m(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    okb.c();
                    return 0;
                }
                if (this.i == null || i94Var != this.h) {
                    kc3 kc3Var = (kc3) i94Var;
                    this.h = kc3Var;
                    this.i = new gi2(kc3Var, this.f);
                }
                dk7 dk7Var = this.j;
                dk7Var.getClass();
                int b2 = dk7Var.b(this.i, v21Var);
                if (b2 == 1) {
                    v21Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((kc3) i94Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                v21Var.a = j4;
                return 1;
            }
            kc3 kc3Var2 = (kc3) i94Var;
            if (!kc3Var2.d(n08Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            kc3Var2.f = 0;
            if (this.j == null) {
                this.j = new dk7(qhb.B, 8);
            }
            gi2 gi2Var2 = new gi2(kc3Var2, this.f);
            this.i = gi2Var2;
            if (!this.j.c(gi2Var2)) {
                g();
                return 0;
            }
            dk7 dk7Var2 = this.j;
            long j5 = this.f;
            j94 j94Var = this.b;
            j94Var.getClass();
            dk7Var2.f(new gi2(j5, j94Var, (byte) 7));
            sj7 sj7Var2 = this.g;
            sj7Var2.getClass();
            j94 j94Var2 = this.b;
            j94Var2.getClass();
            y4c e0 = j94Var2.e0(1024, 4);
            mp4 mp4Var = new mp4();
            mp4Var.r = hi7.n("image/jpeg");
            mp4Var.l = new yh7(sj7Var2);
            yqb.v(mp4Var, e0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            n08 n08Var2 = new n08(this.e);
            ((kc3) i94Var).c(n08Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(n08Var2.v()) && (v = n08Var2.v()) != null) {
                long j6 = ((kc3) i94Var).c;
                if (j6 != -1) {
                    try {
                        gi2Var = tld.a(v);
                    } catch (NumberFormatException | XmlPullParserException | q08 unused) {
                        rid.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        gi2Var = null;
                    }
                    if (gi2Var != null && (i = (bc9Var = (bc9) gi2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            qj7 qj7Var = (qj7) bc9Var.get(i2);
                            String str = qj7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= qj7Var.d;
                                j = 0;
                            } else {
                                j = j6 - qj7Var.c;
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
                            sj7Var = new sj7(j7, j8, gi2Var.b, j9, j10);
                            this.g = sj7Var;
                            if (sj7Var != null) {
                                this.f = sj7Var.d;
                            }
                        }
                    }
                }
                sj7Var = null;
                this.g = sj7Var;
                if (sj7Var != null) {
                }
            }
        } else {
            ((kc3) i94Var).m(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        String v;
        n08 n08Var = this.a;
        n08Var.K(2);
        ((kc3) i94Var).d(n08Var.a, 0, 2, false);
        if (n08Var.H() == 65496) {
            while (true) {
                kc3 kc3Var = (kc3) i94Var;
                n08Var.K(2);
                kc3Var.d(n08Var.a, 0, 2, false);
                int H = n08Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                n08Var.K(2);
                kc3Var.d(n08Var.a, 0, 2, false);
                int H2 = n08Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    kc3Var.a(H2, false);
                } else {
                    n08Var.K(H2);
                    kc3Var.d(n08Var.a, 0, H2, false);
                    if (Objects.equals(n08Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = n08Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(tld.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // h94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            dk7 dk7Var = this.j;
            dk7Var.getClass();
            dk7Var.d(j, j2);
        }
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.b = j94Var;
    }

    public final void g() {
        j94 j94Var = this.b;
        j94Var.getClass();
        j94Var.B();
        this.b.m0(new qd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // h94
    public final void release() {
        dk7 dk7Var = this.j;
        if (dk7Var != null) {
            dk7Var.getClass();
        }
    }

    @Override // h94
    public final h94 a() {
        return this;
    }
}
