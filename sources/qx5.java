// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qx5 implements n84 {
    public p84 b;
    public byte c;
    public int d;
    public int e;
    public xi7 g;
    public lb3 h;
    public hh2 i;
    public ij7 j;
    public final b08 a = new b08(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0189  */
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o84 o84Var, w11 w11Var) {
        String v;
        hh2 hh2Var;
        rb9 rb9Var;
        int i;
        xi7 xi7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        b08 b08Var = this.a;
        if (b == 0) {
            b08Var.K(2);
            ((lb3) o84Var).c(b08Var.a, 0, 2, false);
            int H = b08Var.H();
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
            b08Var.K(2);
            ((lb3) o84Var).d(b08Var.a, 0, 2, false);
            this.e = b08Var.H() - 2;
            ((lb3) o84Var).m(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    wtb.g();
                    return 0;
                }
                if (this.i == null || o84Var != this.h) {
                    lb3 lb3Var = (lb3) o84Var;
                    this.h = lb3Var;
                    this.i = new hh2(lb3Var, this.f);
                }
                ij7 ij7Var = this.j;
                ij7Var.getClass();
                int b2 = ij7Var.b(this.i, w11Var);
                if (b2 == 1) {
                    w11Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((lb3) o84Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                w11Var.a = j4;
                return 1;
            }
            lb3 lb3Var2 = (lb3) o84Var;
            if (!lb3Var2.d(b08Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            lb3Var2.f = 0;
            if (this.j == null) {
                this.j = new ij7(ghb.B, 8);
            }
            hh2 hh2Var2 = new hh2(lb3Var2, this.f);
            this.i = hh2Var2;
            if (!this.j.c(hh2Var2)) {
                g();
                return 0;
            }
            ij7 ij7Var2 = this.j;
            long j5 = this.f;
            p84 p84Var = this.b;
            p84Var.getClass();
            ij7Var2.f(new hh2(j5, p84Var, (byte) 8));
            xi7 xi7Var2 = this.g;
            xi7Var2.getClass();
            p84 p84Var2 = this.b;
            p84Var2.getClass();
            o4c e0 = p84Var2.e0(1024, 4);
            hp4 hp4Var = new hp4();
            hp4Var.r = lh7.n("image/jpeg");
            hp4Var.l = new ch7(xi7Var2);
            mqb.v(hp4Var, e0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            b08 b08Var2 = new b08(this.e);
            ((lb3) o84Var).c(b08Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(b08Var2.v()) && (v = b08Var2.v()) != null) {
                long j6 = ((lb3) o84Var).c;
                if (j6 != -1) {
                    try {
                        hh2Var = gld.a(v);
                    } catch (e08 | NumberFormatException | XmlPullParserException unused) {
                        bid.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        hh2Var = null;
                    }
                    if (hh2Var != null && (i = (rb9Var = (rb9) hh2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            ui7 ui7Var = (ui7) rb9Var.get(i2);
                            String str = ui7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= ui7Var.d;
                                j = 0;
                            } else {
                                j = j6 - ui7Var.c;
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
                            xi7Var = new xi7(j7, j8, hh2Var.b, j9, j10);
                            this.g = xi7Var;
                            if (xi7Var != null) {
                                this.f = xi7Var.d;
                            }
                        }
                    }
                }
                xi7Var = null;
                this.g = xi7Var;
                if (xi7Var != null) {
                }
            }
        } else {
            ((lb3) o84Var).m(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        String v;
        b08 b08Var = this.a;
        b08Var.K(2);
        ((lb3) o84Var).d(b08Var.a, 0, 2, false);
        if (b08Var.H() == 65496) {
            while (true) {
                lb3 lb3Var = (lb3) o84Var;
                b08Var.K(2);
                lb3Var.d(b08Var.a, 0, 2, false);
                int H = b08Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                b08Var.K(2);
                lb3Var.d(b08Var.a, 0, 2, false);
                int H2 = b08Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    lb3Var.a(H2, false);
                } else {
                    b08Var.K(H2);
                    lb3Var.d(b08Var.a, 0, H2, false);
                    if (Objects.equals(b08Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = b08Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(gld.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // n84
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            ij7 ij7Var = this.j;
            ij7Var.getClass();
            ij7Var.d(j, j2);
        }
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.b = p84Var;
    }

    public final void g() {
        p84 p84Var = this.b;
        p84Var.getClass();
        p84Var.D();
        this.b.m0(new qc0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // n84
    public final void release() {
        ij7 ij7Var = this.j;
        if (ij7Var != null) {
            ij7Var.getClass();
        }
    }

    @Override // n84
    public final n84 a() {
        return this;
    }
}
