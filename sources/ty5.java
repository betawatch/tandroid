// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ty5 implements p84 {
    public r84 b;
    public byte c;
    public int d;
    public int e;
    public zj7 g;
    public ob3 h;
    public ih2 i;
    public kk7 j;
    public final i18 a = new i18(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018a  */
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(q84 q84Var, w11 w11Var) {
        String v;
        ih2 ih2Var;
        yc9 yc9Var;
        int i;
        zj7 zj7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        i18 i18Var = this.a;
        if (b == 0) {
            i18Var.K(2);
            ((ob3) q84Var).c(i18Var.a, 0, 2, false);
            int H = i18Var.H();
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
            i18Var.K(2);
            ((ob3) q84Var).d(i18Var.a, 0, 2, false);
            this.e = i18Var.H() - 2;
            ((ob3) q84Var).m(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    llb.c();
                    return 0;
                }
                if (this.i == null || q84Var != this.h) {
                    ob3 ob3Var = (ob3) q84Var;
                    this.h = ob3Var;
                    this.i = new ih2(ob3Var, this.f);
                }
                kk7 kk7Var = this.j;
                kk7Var.getClass();
                int b2 = kk7Var.b(this.i, w11Var);
                if (b2 == 1) {
                    w11Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((ob3) q84Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                w11Var.a = j4;
                return 1;
            }
            ob3 ob3Var2 = (ob3) q84Var;
            if (!ob3Var2.d(i18Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            ob3Var2.f = 0;
            if (this.j == null) {
                this.j = new kk7(nib.B, 8);
            }
            ih2 ih2Var2 = new ih2(ob3Var2, this.f);
            this.i = ih2Var2;
            if (!this.j.c(ih2Var2)) {
                g();
                return 0;
            }
            kk7 kk7Var2 = this.j;
            long j5 = this.f;
            r84 r84Var = this.b;
            r84Var.getClass();
            kk7Var2.f(new ih2(j5, r84Var, (byte) 7));
            zj7 zj7Var2 = this.g;
            zj7Var2.getClass();
            r84 r84Var2 = this.b;
            r84Var2.getClass();
            v5c e0 = r84Var2.e0(1024, 4);
            mp4 mp4Var = new mp4();
            mp4Var.r = oi7.n("image/jpeg");
            mp4Var.l = new fi7(zj7Var2);
            irb.w(mp4Var, e0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            i18 i18Var2 = new i18(this.e);
            ((ob3) q84Var).c(i18Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(i18Var2.v()) && (v = i18Var2.v()) != null) {
                long j6 = ((ob3) q84Var).c;
                if (j6 != -1) {
                    try {
                        ih2Var = bnd.a(v);
                    } catch (NumberFormatException | l18 | XmlPullParserException unused) {
                        xjd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ih2Var = null;
                    }
                    if (ih2Var != null && (i = (yc9Var = (yc9) ih2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            xj7 xj7Var = (xj7) yc9Var.get(i2);
                            String str = xj7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= xj7Var.d;
                                j = 0;
                            } else {
                                j = j6 - xj7Var.c;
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
                            zj7Var = new zj7(j7, j8, ih2Var.b, j9, j10);
                            this.g = zj7Var;
                            if (zj7Var != null) {
                                this.f = zj7Var.d;
                            }
                        }
                    }
                }
                zj7Var = null;
                this.g = zj7Var;
                if (zj7Var != null) {
                }
            }
        } else {
            ((ob3) q84Var).m(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        String v;
        i18 i18Var = this.a;
        i18Var.K(2);
        ((ob3) q84Var).d(i18Var.a, 0, 2, false);
        if (i18Var.H() == 65496) {
            while (true) {
                ob3 ob3Var = (ob3) q84Var;
                i18Var.K(2);
                ob3Var.d(i18Var.a, 0, 2, false);
                int H = i18Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                i18Var.K(2);
                ob3Var.d(i18Var.a, 0, 2, false);
                int H2 = i18Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    ob3Var.a(H2, false);
                } else {
                    i18Var.K(H2);
                    ob3Var.d(i18Var.a, 0, H2, false);
                    if (Objects.equals(i18Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = i18Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(bnd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p84
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            kk7 kk7Var = this.j;
            kk7Var.getClass();
            kk7Var.d(j, j2);
        }
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.b = r84Var;
    }

    public final void g() {
        r84 r84Var = this.b;
        r84Var.getClass();
        r84Var.C();
        this.b.m0(new qc0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // p84
    public final void release() {
        kk7 kk7Var = this.j;
        if (kk7Var != null) {
            kk7Var.getClass();
        }
    }

    @Override // p84
    public final p84 a() {
        return this;
    }
}
