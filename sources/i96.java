// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class i96 implements mf4 {
    public of4 b;
    public byte c;
    public int d;
    public int e;
    public cv7 g;
    public pg3 h;
    public gl2 i;
    public nv7 j;
    public final te8 a = new te8(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
        String v;
        gl2 gl2Var;
        tq9 tq9Var;
        int i;
        cv7 cv7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        te8 te8Var = this.a;
        if (b == 0) {
            te8Var.K(2);
            ((pg3) nf4Var).d(te8Var.a, 0, 2, false);
            int H = te8Var.H();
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
            te8Var.K(2);
            ((pg3) nf4Var).e(te8Var.a, 0, 2, false);
            this.e = te8Var.H() - 2;
            ((pg3) nf4Var).j(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    dld.a();
                    return 0;
                }
                if (this.i == null || nf4Var != this.h) {
                    pg3 pg3Var = (pg3) nf4Var;
                    this.h = pg3Var;
                    this.i = new gl2(pg3Var, this.f);
                }
                nv7 nv7Var = this.j;
                nv7Var.getClass();
                int b2 = nv7Var.b(this.i, q41Var);
                if (b2 == 1) {
                    q41Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((pg3) nf4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                q41Var.a = j4;
                return 1;
            }
            pg3 pg3Var2 = (pg3) nf4Var;
            if (!pg3Var2.e(te8Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            pg3Var2.f = 0;
            if (this.j == null) {
                this.j = new nv7(syb.E, 8);
            }
            gl2 gl2Var2 = new gl2(pg3Var2, this.f);
            this.i = gl2Var2;
            if (!this.j.c(gl2Var2)) {
                g();
                return 0;
            }
            nv7 nv7Var2 = this.j;
            long j5 = this.f;
            of4 of4Var = this.b;
            of4Var.getClass();
            nv7Var2.f(new gl2(j5, of4Var, (byte) 10));
            cv7 cv7Var2 = this.g;
            cv7Var2.getClass();
            of4 of4Var2 = this.b;
            of4Var2.getClass();
            z5e E0 = of4Var2.E0(1024, 4);
            bx4 bx4Var = new bx4();
            bx4Var.r = vt7.n("image/jpeg");
            bx4Var.l = new mt7(cv7Var2);
            ayb.t(bx4Var, E0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            te8 te8Var2 = new te8(this.e);
            ((pg3) nf4Var).d(te8Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(te8Var2.v()) && (v = te8Var2.v()) != null) {
                long j6 = ((pg3) nf4Var).c;
                if (j6 != -1) {
                    try {
                        gl2Var = ypf.a(v);
                    } catch (NumberFormatException | XmlPullParserException | we8 unused) {
                        rmf.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        gl2Var = null;
                    }
                    if (gl2Var != null && (i = (tq9Var = (tq9) gl2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            av7 av7Var = (av7) tq9Var.get(i2);
                            String str = av7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= av7Var.d;
                                j = 0;
                            } else {
                                j = j6 - av7Var.c;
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
                            cv7Var = new cv7(j7, j8, gl2Var.b, j9, j10);
                            this.g = cv7Var;
                            if (cv7Var != null) {
                                this.f = cv7Var.d;
                            }
                        }
                    }
                }
                cv7Var = null;
                this.g = cv7Var;
                if (cv7Var != null) {
                }
            }
        } else {
            ((pg3) nf4Var).j(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        String v;
        te8 te8Var = this.a;
        te8Var.K(2);
        ((pg3) nf4Var).e(te8Var.a, 0, 2, false);
        if (te8Var.H() == 65496) {
            while (true) {
                pg3 pg3Var = (pg3) nf4Var;
                te8Var.K(2);
                pg3Var.e(te8Var.a, 0, 2, false);
                int H = te8Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                te8Var.K(2);
                pg3Var.e(te8Var.a, 0, 2, false);
                int H2 = te8Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    pg3Var.a(H2, false);
                } else {
                    te8Var.K(H2);
                    pg3Var.e(te8Var.a, 0, H2, false);
                    if (Objects.equals(te8Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = te8Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(ypf.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // mf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            nv7 nv7Var = this.j;
            nv7Var.getClass();
            nv7Var.d(j, j2);
        }
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        this.b = of4Var;
    }

    public final void g() {
        of4 of4Var = this.b;
        of4Var.getClass();
        of4Var.S();
        this.b.F0(new if0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // mf4
    public final void release() {
        nv7 nv7Var = this.j;
        if (nv7Var != null) {
            nv7Var.getClass();
        }
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }
}
