// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l36 implements wb4 {
    public yb4 b;
    public byte c;
    public int d;
    public int e;
    public zn7 g;
    public sd3 h;
    public ti2 i;
    public ko7 j;
    public final z68 a = new z68(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
        String v;
        ti2 ti2Var;
        oh9 oh9Var;
        int i;
        zn7 zn7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        z68 z68Var = this.a;
        if (b == 0) {
            z68Var.K(2);
            ((sd3) xb4Var).g(z68Var.a, 0, 2, false);
            int H = z68Var.H();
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
            z68Var.K(2);
            ((sd3) xb4Var).i(z68Var.a, 0, 2, false);
            this.e = z68Var.H() - 2;
            ((sd3) xb4Var).h(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    vce.a();
                    return 0;
                }
                if (this.i == null || xb4Var != this.h) {
                    sd3 sd3Var = (sd3) xb4Var;
                    this.h = sd3Var;
                    this.i = new ti2(sd3Var, this.f);
                }
                ko7 ko7Var = this.j;
                ko7Var.getClass();
                int b2 = ko7Var.b(this.i, o31Var);
                if (b2 == 1) {
                    o31Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((sd3) xb4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                o31Var.a = j4;
                return 1;
            }
            sd3 sd3Var2 = (sd3) xb4Var;
            if (!sd3Var2.i(z68Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            sd3Var2.f = 0;
            if (this.j == null) {
                this.j = new ko7(vmb.E, 8);
            }
            ti2 ti2Var2 = new ti2(sd3Var2, this.f);
            this.i = ti2Var2;
            if (!this.j.c(ti2Var2)) {
                g();
                return 0;
            }
            ko7 ko7Var2 = this.j;
            long j5 = this.f;
            yb4 yb4Var = this.b;
            yb4Var.getClass();
            ko7Var2.f(new ti2(j5, yb4Var, (byte) 10));
            zn7 zn7Var2 = this.g;
            zn7Var2.getClass();
            yb4 yb4Var2 = this.b;
            yb4Var2.getClass();
            axe X0 = yb4Var2.X0(1024, 4);
            ct4 ct4Var = new ct4();
            ct4Var.r = sm7.n("image/jpeg");
            ct4Var.l = new jm7(zn7Var2);
            emb.u(ct4Var, X0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            z68 z68Var2 = new z68(this.e);
            ((sd3) xb4Var).g(z68Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(z68Var2.v()) && (v = z68Var2.v()) != null) {
                long j6 = ((sd3) xb4Var).c;
                if (j6 != -1) {
                    try {
                        ti2Var = ggg.a(v);
                    } catch (c78 | NumberFormatException | XmlPullParserException unused) {
                        cdg.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ti2Var = null;
                    }
                    if (ti2Var != null && (i = (oh9Var = (oh9) ti2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            xn7 xn7Var = (xn7) oh9Var.get(i2);
                            String str = xn7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= xn7Var.d;
                                j = 0;
                            } else {
                                j = j6 - xn7Var.c;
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
                            zn7Var = new zn7(j7, j8, ti2Var.b, j9, j10);
                            this.g = zn7Var;
                            if (zn7Var != null) {
                                this.f = zn7Var.d;
                            }
                        }
                    }
                }
                zn7Var = null;
                this.g = zn7Var;
                if (zn7Var != null) {
                }
            }
        } else {
            ((sd3) xb4Var).h(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        String v;
        z68 z68Var = this.a;
        z68Var.K(2);
        ((sd3) xb4Var).i(z68Var.a, 0, 2, false);
        if (z68Var.H() == 65496) {
            while (true) {
                sd3 sd3Var = (sd3) xb4Var;
                z68Var.K(2);
                sd3Var.i(z68Var.a, 0, 2, false);
                int H = z68Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                z68Var.K(2);
                sd3Var.i(z68Var.a, 0, 2, false);
                int H2 = z68Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    sd3Var.a(H2, false);
                } else {
                    z68Var.K(H2);
                    sd3Var.i(z68Var.a, 0, H2, false);
                    if (Objects.equals(z68Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = z68Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(ggg.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // wb4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            ko7 ko7Var = this.j;
            ko7Var.getClass();
            ko7Var.d(j, j2);
        }
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        this.b = yb4Var;
    }

    public final void g() {
        yb4 yb4Var = this.b;
        yb4Var.getClass();
        yb4Var.n0();
        this.b.Z0(new pe0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // wb4
    public final void release() {
        ko7 ko7Var = this.j;
        if (ko7Var != null) {
            ko7Var.getClass();
        }
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }
}
