// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class f26 implements ma4 {
    public oa4 b;
    public byte c;
    public int d;
    public int e;
    public nn7 g;
    public md3 h;
    public xi2 i;
    public yn7 j;
    public final z58 a = new z58(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0189  */
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(na4 na4Var, e31 e31Var) {
        String v;
        xi2 xi2Var;
        mh9 mh9Var;
        int i;
        nn7 nn7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        z58 z58Var = this.a;
        if (b == 0) {
            z58Var.K(2);
            ((md3) na4Var).c(z58Var.a, 0, 2, false);
            int H = z58Var.H();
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
            z58Var.K(2);
            ((md3) na4Var).d(z58Var.a, 0, 2, false);
            this.e = z58Var.H() - 2;
            ((md3) na4Var).l(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    bqb.b();
                    return 0;
                }
                if (this.i == null || na4Var != this.h) {
                    md3 md3Var = (md3) na4Var;
                    this.h = md3Var;
                    this.i = new xi2(md3Var, this.f);
                }
                yn7 yn7Var = this.j;
                yn7Var.getClass();
                int b2 = yn7Var.b(this.i, e31Var);
                if (b2 == 1) {
                    e31Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((md3) na4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                e31Var.a = j4;
                return 1;
            }
            md3 md3Var2 = (md3) na4Var;
            if (!md3Var2.d(z58Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            md3Var2.f = 0;
            if (this.j == null) {
                this.j = new yn7(dnb.B, 8);
            }
            xi2 xi2Var2 = new xi2(md3Var2, this.f);
            this.i = xi2Var2;
            if (!this.j.c(xi2Var2)) {
                g();
                return 0;
            }
            yn7 yn7Var2 = this.j;
            long j5 = this.f;
            oa4 oa4Var = this.b;
            oa4Var.getClass();
            yn7Var2.f(new xi2(j5, oa4Var, (byte) 8));
            nn7 nn7Var2 = this.g;
            nn7Var2.getClass();
            oa4 oa4Var2 = this.b;
            oa4Var2.getClass();
            jac m0 = oa4Var2.m0(1024, 4);
            tr4 tr4Var = new tr4();
            tr4Var.r = gm7.n("image/jpeg");
            tr4Var.l = new xl7(nn7Var2);
            kwb.v(tr4Var, m0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            z58 z58Var2 = new z58(this.e);
            ((md3) na4Var).c(z58Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(z58Var2.v()) && (v = z58Var2.v()) != null) {
                long j6 = ((md3) na4Var).c;
                if (j6 != -1) {
                    try {
                        xi2Var = srd.a(v);
                    } catch (c68 | NumberFormatException | XmlPullParserException unused) {
                        ood.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        xi2Var = null;
                    }
                    if (xi2Var != null && (i = (mh9Var = (mh9) xi2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            ln7 ln7Var = (ln7) mh9Var.get(i2);
                            String str = ln7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= ln7Var.d;
                                j = 0;
                            } else {
                                j = j6 - ln7Var.c;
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
                            nn7Var = new nn7(j7, j8, xi2Var.b, j9, j10);
                            this.g = nn7Var;
                            if (nn7Var != null) {
                                this.f = nn7Var.d;
                            }
                        }
                    }
                }
                nn7Var = null;
                this.g = nn7Var;
                if (nn7Var != null) {
                }
            }
        } else {
            ((md3) na4Var).l(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        String v;
        z58 z58Var = this.a;
        z58Var.K(2);
        ((md3) na4Var).d(z58Var.a, 0, 2, false);
        if (z58Var.H() == 65496) {
            while (true) {
                md3 md3Var = (md3) na4Var;
                z58Var.K(2);
                md3Var.d(z58Var.a, 0, 2, false);
                int H = z58Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                z58Var.K(2);
                md3Var.d(z58Var.a, 0, 2, false);
                int H2 = z58Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    md3Var.a(H2, false);
                } else {
                    z58Var.K(H2);
                    md3Var.d(z58Var.a, 0, H2, false);
                    if (Objects.equals(z58Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = z58Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(srd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // ma4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            yn7 yn7Var = this.j;
            yn7Var.getClass();
            yn7Var.d(j, j2);
        }
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.b = oa4Var;
    }

    public final void g() {
        oa4 oa4Var = this.b;
        oa4Var.getClass();
        oa4Var.A();
        this.b.x0(new yd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // ma4
    public final void release() {
        yn7 yn7Var = this.j;
        if (yn7Var != null) {
            yn7Var.getClass();
        }
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }
}
