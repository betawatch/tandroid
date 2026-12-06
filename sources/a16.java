// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class a16 implements ia4 {
    public ka4 b;
    public byte c;
    public int d;
    public int e;
    public hm7 g;
    public hd3 h;
    public ti2 i;
    public sm7 j;
    public final r48 a = new r48(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0189  */
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ja4 ja4Var, z21 z21Var) {
        String v;
        ti2 ti2Var;
        ig9 ig9Var;
        int i;
        hm7 hm7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        r48 r48Var = this.a;
        if (b == 0) {
            r48Var.K(2);
            ((hd3) ja4Var).c(r48Var.a, 0, 2, false);
            int H = r48Var.H();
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
            r48Var.K(2);
            ((hd3) ja4Var).d(r48Var.a, 0, 2, false);
            this.e = r48Var.H() - 2;
            ((hd3) ja4Var).l(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    fpb.b();
                    return 0;
                }
                if (this.i == null || ja4Var != this.h) {
                    hd3 hd3Var = (hd3) ja4Var;
                    this.h = hd3Var;
                    this.i = new ti2(hd3Var, this.f);
                }
                sm7 sm7Var = this.j;
                sm7Var.getClass();
                int b2 = sm7Var.b(this.i, z21Var);
                if (b2 == 1) {
                    z21Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((hd3) ja4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                z21Var.a = j4;
                return 1;
            }
            hd3 hd3Var2 = (hd3) ja4Var;
            if (!hd3Var2.d(r48Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            hd3Var2.f = 0;
            if (this.j == null) {
                this.j = new sm7(hmb.B, 8);
            }
            ti2 ti2Var2 = new ti2(hd3Var2, this.f);
            this.i = ti2Var2;
            if (!this.j.c(ti2Var2)) {
                g();
                return 0;
            }
            sm7 sm7Var2 = this.j;
            long j5 = this.f;
            ka4 ka4Var = this.b;
            ka4Var.getClass();
            sm7Var2.f(new ti2(j5, ka4Var, (byte) 8));
            hm7 hm7Var2 = this.g;
            hm7Var2.getClass();
            ka4 ka4Var2 = this.b;
            ka4Var2.getClass();
            p9c a0 = ka4Var2.a0(1024, 4);
            nr4 nr4Var = new nr4();
            nr4Var.r = al7.n("image/jpeg");
            nr4Var.l = new rk7(hm7Var2);
            pvb.v(nr4Var, a0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            r48 r48Var2 = new r48(this.e);
            ((hd3) ja4Var).c(r48Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(r48Var2.v()) && (v = r48Var2.v()) != null) {
                long j6 = ((hd3) ja4Var).c;
                if (j6 != -1) {
                    try {
                        ti2Var = zqd.a(v);
                    } catch (NumberFormatException | XmlPullParserException | u48 unused) {
                        vnd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ti2Var = null;
                    }
                    if (ti2Var != null && (i = (ig9Var = (ig9) ti2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            fm7 fm7Var = (fm7) ig9Var.get(i2);
                            String str = fm7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= fm7Var.d;
                                j = 0;
                            } else {
                                j = j6 - fm7Var.c;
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
                            hm7Var = new hm7(j7, j8, ti2Var.b, j9, j10);
                            this.g = hm7Var;
                            if (hm7Var != null) {
                                this.f = hm7Var.d;
                            }
                        }
                    }
                }
                hm7Var = null;
                this.g = hm7Var;
                if (hm7Var != null) {
                }
            }
        } else {
            ((hd3) ja4Var).l(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        String v;
        r48 r48Var = this.a;
        r48Var.K(2);
        ((hd3) ja4Var).d(r48Var.a, 0, 2, false);
        if (r48Var.H() == 65496) {
            while (true) {
                hd3 hd3Var = (hd3) ja4Var;
                r48Var.K(2);
                hd3Var.d(r48Var.a, 0, 2, false);
                int H = r48Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                r48Var.K(2);
                hd3Var.d(r48Var.a, 0, 2, false);
                int H2 = r48Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    hd3Var.a(H2, false);
                } else {
                    r48Var.K(H2);
                    hd3Var.d(r48Var.a, 0, H2, false);
                    if (Objects.equals(r48Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = r48Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(zqd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // ia4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            sm7 sm7Var = this.j;
            sm7Var.getClass();
            sm7Var.d(j, j2);
        }
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.b = ka4Var;
    }

    public final void g() {
        ka4 ka4Var = this.b;
        ka4Var.getClass();
        ka4Var.B();
        this.b.l0(new td0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // ia4
    public final void release() {
        sm7 sm7Var = this.j;
        if (sm7Var != null) {
            sm7Var.getClass();
        }
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }
}
