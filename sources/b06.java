// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b06 implements w94 {
    public y94 b;
    public byte c;
    public int d;
    public int e;
    public yk7 g;
    public ec3 h;
    public hh2 i;
    public jl7 j;
    public final h48 a = new h48(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
        String v;
        hh2 hh2Var;
        wd9 wd9Var;
        int i;
        yk7 yk7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        h48 h48Var = this.a;
        if (b == 0) {
            h48Var.K(2);
            ((ec3) x94Var).e(h48Var.a, 0, 2, false);
            int H = h48Var.H();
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
            h48Var.K(2);
            ((ec3) x94Var).f(h48Var.a, 0, 2, false);
            this.e = h48Var.H() - 2;
            ((ec3) x94Var).j(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    une.a();
                    return 0;
                }
                if (this.i == null || x94Var != this.h) {
                    ec3 ec3Var = (ec3) x94Var;
                    this.h = ec3Var;
                    this.i = new hh2(ec3Var, this.f);
                }
                jl7 jl7Var = this.j;
                jl7Var.getClass();
                int b2 = jl7Var.b(this.i, d31Var);
                if (b2 == 1) {
                    d31Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((ec3) x94Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                d31Var.a = j4;
                return 1;
            }
            ec3 ec3Var2 = (ec3) x94Var;
            if (!ec3Var2.f(h48Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            ec3Var2.f = 0;
            if (this.j == null) {
                this.j = new jl7(shb.E, 8);
            }
            hh2 hh2Var2 = new hh2(ec3Var2, this.f);
            this.i = hh2Var2;
            if (!this.j.c(hh2Var2)) {
                g();
                return 0;
            }
            jl7 jl7Var2 = this.j;
            long j5 = this.f;
            y94 y94Var = this.b;
            y94Var.getClass();
            jl7Var2.f(new hh2(j5, y94Var, (byte) 10));
            yk7 yk7Var2 = this.g;
            yk7Var2.getClass();
            y94 y94Var2 = this.b;
            y94Var2.getClass();
            m8f D1 = y94Var2.D1(1024, 4);
            pq4 pq4Var = new pq4();
            pq4Var.r = rj7.n("image/jpeg");
            pq4Var.l = new ij7(yk7Var2);
            loa.t(pq4Var, D1);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            h48 h48Var2 = new h48(this.e);
            ((ec3) x94Var).e(h48Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(h48Var2.v()) && (v = h48Var2.v()) != null) {
                long j6 = ((ec3) x94Var).c;
                if (j6 != -1) {
                    try {
                        hh2Var = qrg.a(v);
                    } catch (NumberFormatException | k48 | XmlPullParserException unused) {
                        log.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        hh2Var = null;
                    }
                    if (hh2Var != null && (i = (wd9Var = (wd9) hh2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            wk7 wk7Var = (wk7) wd9Var.get(i2);
                            String str = wk7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= wk7Var.d;
                                j = 0;
                            } else {
                                j = j6 - wk7Var.c;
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
                            yk7Var = new yk7(j7, j8, hh2Var.b, j9, j10);
                            this.g = yk7Var;
                            if (yk7Var != null) {
                                this.f = yk7Var.d;
                            }
                        }
                    }
                }
                yk7Var = null;
                this.g = yk7Var;
                if (yk7Var != null) {
                }
            }
        } else {
            ((ec3) x94Var).j(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        String v;
        h48 h48Var = this.a;
        h48Var.K(2);
        ((ec3) x94Var).f(h48Var.a, 0, 2, false);
        if (h48Var.H() == 65496) {
            while (true) {
                ec3 ec3Var = (ec3) x94Var;
                h48Var.K(2);
                ec3Var.f(h48Var.a, 0, 2, false);
                int H = h48Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                h48Var.K(2);
                ec3Var.f(h48Var.a, 0, 2, false);
                int H2 = h48Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    ec3Var.a(H2, false);
                } else {
                    h48Var.K(H2);
                    ec3Var.f(h48Var.a, 0, H2, false);
                    if (Objects.equals(h48Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = h48Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(qrg.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // w94
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            jl7 jl7Var = this.j;
            jl7Var.getClass();
            jl7Var.d(j, j2);
        }
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.b = y94Var;
    }

    public final void g() {
        y94 y94Var = this.b;
        y94Var.getClass();
        y94Var.O0();
        this.b.S1(new ke0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // w94
    public final void release() {
        jl7 jl7Var = this.j;
        if (jl7Var != null) {
            jl7Var.getClass();
        }
    }

    @Override // w94
    public final w94 a() {
        return this;
    }
}
