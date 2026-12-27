// default package

import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hq5 implements y14 {
    public final rga a;
    public String b;
    public m4e c;
    public gq5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final kx7 g = new kx7(32);
    public final kx7 h = new kx7(33);
    public final kx7 i = new kx7(34);
    public final kx7 j = new kx7(39);
    public final kx7 k = new kx7(40);
    public long m = -9223372036854775807L;
    public final td8 n = new td8();

    public hq5(rga rgaVar) {
        this.a = rgaVar;
    }

    @Override // y14
    public final void a(td8 td8Var) {
        int i;
        this.c.getClass();
        String str = ufe.a;
        while (td8Var.a() > 0) {
            int i2 = td8Var.b;
            int i3 = td8Var.c;
            byte[] bArr = td8Var.a;
            this.l += td8Var.a();
            this.c.e(td8Var.a(), td8Var);
            while (i2 < i3) {
                int b = dmf.b(bArr, i2, i3, this.f);
                if (b == i3) {
                    h(i2, i3, bArr);
                    return;
                }
                int i4 = (bArr[b + 3] & 126) >> 1;
                if (b <= 0 || bArr[b - 1] != 0) {
                    i = 3;
                } else {
                    b--;
                    i = 4;
                }
                int i5 = b;
                int i6 = i;
                int i7 = i5 - i2;
                if (i7 > 0) {
                    h(i2, i5, bArr);
                }
                int i8 = i3 - i5;
                long j = this.l - i8;
                b(i8, i7 < 0 ? -i7 : 0, j, this.m);
                i(i8, i4, j, this.m);
                i2 = i5 + i6;
            }
        }
    }

    public final void b(int i, int i2, long j, long j2) {
        s35 s35Var = this.a.d;
        gq5 gq5Var = this.d;
        boolean z = this.e;
        if (gq5Var.j && gq5Var.g) {
            gq5Var.m = gq5Var.c;
            gq5Var.j = false;
        } else if (gq5Var.h || gq5Var.g) {
            if (z && gq5Var.i) {
                gq5Var.a(i + ((int) (j - gq5Var.b)));
            }
            gq5Var.k = gq5Var.b;
            gq5Var.l = gq5Var.e;
            gq5Var.m = gq5Var.c;
            gq5Var.i = true;
        }
        if (!this.e) {
            kx7 kx7Var = this.g;
            kx7Var.b(i2);
            kx7 kx7Var2 = this.h;
            kx7Var2.b(i2);
            kx7 kx7Var3 = this.i;
            kx7Var3.b(i2);
            if (kx7Var.c && kx7Var2.c && kx7Var3.c) {
                String str = this.b;
                int i3 = kx7Var.e;
                byte[] bArr = new byte[kx7Var2.e + i3 + kx7Var3.e];
                System.arraycopy(kx7Var.d, 0, bArr, 0, i3);
                System.arraycopy(kx7Var2.d, 0, bArr, kx7Var.e, kx7Var2.e);
                System.arraycopy(kx7Var3.d, 0, bArr, kx7Var.e + kx7Var2.e, kx7Var3.e);
                String str2 = null;
                px7 i4 = dmf.i(kx7Var2.d, 3, kx7Var2.e, null);
                mx7 mx7Var = i4.b;
                if (mx7Var != null) {
                    str2 = zo2.a(mx7Var.a, mx7Var.c, mx7Var.d, mx7Var.f, mx7Var.b, mx7Var.e);
                }
                ax4 ax4Var = new ax4();
                ax4Var.a = str;
                ax4Var.r = ht7.n("video/mp2t");
                ax4Var.s = ht7.n("video/hevc");
                ax4Var.k = str2;
                ax4Var.z = i4.f;
                ax4Var.A = i4.g;
                ax4Var.C = i4.h;
                ax4Var.D = i4.i;
                ax4Var.K = new kq2(i4.l, i4.m, i4.n, null, i4.d + 8, i4.e + 8);
                ax4Var.H = i4.j;
                ax4Var.u = i4.k;
                ax4Var.L = i4.a + 1;
                ax4Var.v = Collections.singletonList(bArr);
                bx4 bx4Var = new bx4(ax4Var);
                this.c.g(bx4Var);
                int i5 = bx4Var.v;
                v2h.q(i5 != -1);
                s35Var.o(i5);
                this.e = true;
            }
        }
        kx7 kx7Var4 = this.j;
        boolean b = kx7Var4.b(i2);
        td8 td8Var = this.n;
        if (b) {
            td8Var.L(dmf.m(kx7Var4.e, kx7Var4.d), kx7Var4.d);
            td8Var.O(5);
            s35Var.a(j2, td8Var);
        }
        kx7 kx7Var5 = this.k;
        if (kx7Var5.b(i2)) {
            td8Var.L(dmf.m(kx7Var5.e, kx7Var5.d), kx7Var5.d);
            td8Var.O(5);
            s35Var.a(j2, td8Var);
        }
    }

    @Override // y14
    public final void c() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        dmf.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        gq5 gq5Var = this.d;
        if (gq5Var != null) {
            gq5Var.f = false;
            gq5Var.g = false;
            gq5Var.h = false;
            gq5Var.i = false;
            gq5Var.j = false;
        }
    }

    @Override // y14
    public final void e() {
        this.c.getClass();
        String str = ufe.a;
        this.a.d.d(0);
        b(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override // y14
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // y14
    public final void g(nf4 nf4Var, j9e j9eVar) {
        j9eVar.a();
        j9eVar.b();
        this.b = j9eVar.e;
        j9eVar.b();
        m4e D0 = nf4Var.D0(j9eVar.d, 2);
        this.c = D0;
        this.d = new gq5(D0);
        this.a.b(nf4Var, j9eVar);
    }

    public final void h(int i, int i2, byte[] bArr) {
        gq5 gq5Var = this.d;
        if (gq5Var.f) {
            int i3 = gq5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                gq5Var.g = (bArr[i4] & 128) != 0;
                gq5Var.f = false;
            } else {
                gq5Var.d = (i2 - i) + i3;
            }
        }
        if (!this.e) {
            this.g.a(i, i2, bArr);
            this.h.a(i, i2, bArr);
            this.i.a(i, i2, bArr);
        }
        this.j.a(i, i2, bArr);
        this.k.a(i, i2, bArr);
    }

    public final void i(int i, int i2, long j, long j2) {
        gq5 gq5Var = this.d;
        boolean z = this.e;
        gq5Var.g = false;
        gq5Var.h = false;
        gq5Var.e = j2;
        gq5Var.d = 0;
        gq5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (gq5Var.i && !gq5Var.j) {
                if (z) {
                    gq5Var.a(i);
                }
                gq5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                gq5Var.h = !gq5Var.j;
                gq5Var.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        gq5Var.c = z2;
        gq5Var.f = z2 || i2 <= 9;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }

    @Override // y14
    public final void d() {
    }
}
