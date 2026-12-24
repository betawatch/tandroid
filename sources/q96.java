// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q96 implements tf4 {
    public vf4 b;
    public byte c;
    public int d;
    public int e;
    public gv7 g;
    public xg3 h;
    public pl2 i;
    public rv7 j;
    public final ye8 a = new ye8(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
        String v;
        pl2 pl2Var;
        zq9 zq9Var;
        int i;
        gv7 gv7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        ye8 ye8Var = this.a;
        if (b == 0) {
            ye8Var.K(2);
            ((xg3) uf4Var).f(ye8Var.a, 0, 2, false);
            int H = ye8Var.H();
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
            ye8Var.K(2);
            ((xg3) uf4Var).h(ye8Var.a, 0, 2, false);
            this.e = ye8Var.H() - 2;
            ((xg3) uf4Var).i(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    w5c.e();
                    return 0;
                }
                if (this.i == null || uf4Var != this.h) {
                    xg3 xg3Var = (xg3) uf4Var;
                    this.h = xg3Var;
                    this.i = new pl2(xg3Var, this.f);
                }
                rv7 rv7Var = this.j;
                rv7Var.getClass();
                int b2 = rv7Var.b(this.i, w41Var);
                if (b2 == 1) {
                    w41Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((xg3) uf4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                w41Var.a = j4;
                return 1;
            }
            xg3 xg3Var2 = (xg3) uf4Var;
            if (!xg3Var2.h(ye8Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            xg3Var2.f = 0;
            if (this.j == null) {
                this.j = new rv7(yyb.E, 8);
            }
            pl2 pl2Var2 = new pl2(xg3Var2, this.f);
            this.i = pl2Var2;
            if (!this.j.c(pl2Var2)) {
                g();
                return 0;
            }
            rv7 rv7Var2 = this.j;
            long j5 = this.f;
            vf4 vf4Var = this.b;
            vf4Var.getClass();
            rv7Var2.f(new pl2(j5, vf4Var, (byte) 10));
            gv7 gv7Var2 = this.g;
            gv7Var2.getClass();
            vf4 vf4Var2 = this.b;
            vf4Var2.getClass();
            vmc n1 = vf4Var2.n1(1024, 4);
            hx4 hx4Var = new hx4();
            hx4Var.r = zt7.n("image/jpeg");
            hx4Var.l = new qt7(gv7Var2);
            xyb.t(hx4Var, n1);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            ye8 ye8Var2 = new ye8(this.e);
            ((xg3) uf4Var).f(ye8Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(ye8Var2.v()) && (v = ye8Var2.v()) != null) {
                long j6 = ((xg3) uf4Var).c;
                if (j6 != -1) {
                    try {
                        pl2Var = n6e.a(v);
                    } catch (bf8 | NumberFormatException | XmlPullParserException unused) {
                        j3e.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        pl2Var = null;
                    }
                    if (pl2Var != null && (i = (zq9Var = (zq9) pl2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            ev7 ev7Var = (ev7) zq9Var.get(i2);
                            String str = ev7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= ev7Var.d;
                                j = 0;
                            } else {
                                j = j6 - ev7Var.c;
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
                            gv7Var = new gv7(j7, j8, pl2Var.b, j9, j10);
                            this.g = gv7Var;
                            if (gv7Var != null) {
                                this.f = gv7Var.d;
                            }
                        }
                    }
                }
                gv7Var = null;
                this.g = gv7Var;
                if (gv7Var != null) {
                }
            }
        } else {
            ((xg3) uf4Var).i(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        String v;
        ye8 ye8Var = this.a;
        ye8Var.K(2);
        ((xg3) uf4Var).h(ye8Var.a, 0, 2, false);
        if (ye8Var.H() == 65496) {
            while (true) {
                xg3 xg3Var = (xg3) uf4Var;
                ye8Var.K(2);
                xg3Var.h(ye8Var.a, 0, 2, false);
                int H = ye8Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                ye8Var.K(2);
                xg3Var.h(ye8Var.a, 0, 2, false);
                int H2 = ye8Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    xg3Var.a(H2, false);
                } else {
                    ye8Var.K(H2);
                    xg3Var.h(ye8Var.a, 0, H2, false);
                    if (Objects.equals(ye8Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = ye8Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(n6e.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // tf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            rv7 rv7Var = this.j;
            rv7Var.getClass();
            rv7Var.d(j, j2);
        }
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.b = vf4Var;
    }

    public final void g() {
        vf4 vf4Var = this.b;
        vf4Var.getClass();
        vf4Var.a0();
        this.b.A1(new kf0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // tf4
    public final void release() {
        rv7 rv7Var = this.j;
        if (rv7Var != null) {
            rv7Var.getClass();
        }
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }
}
