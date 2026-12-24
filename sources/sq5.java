// default package

import java.util.Collections;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sq5 implements e24 {
    public final yha a;
    public String b;
    public vmc c;
    public rq5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final cy7 g = new cy7(32);
    public final cy7 h = new cy7(33);
    public final cy7 i = new cy7(34);
    public final cy7 j = new cy7(39);
    public final cy7 k = new cy7(40);
    public long m = -9223372036854775807L;
    public final ye8 n = new ye8();

    public sq5(yha yhaVar) {
        this.a = yhaVar;
    }

    @Override // e24
    public final void a(ye8 ye8Var) {
        int i;
        this.c.getClass();
        String str = ayc.a;
        while (ye8Var.a() > 0) {
            int i2 = ye8Var.b;
            int i3 = ye8Var.c;
            byte[] bArr = ye8Var.a;
            this.l += ye8Var.a();
            this.c.e(ye8Var.a(), ye8Var);
            while (i2 < i3) {
                int b = v3e.b(bArr, i2, i3, this.f);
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
        y35 y35Var = this.a.d;
        rq5 rq5Var = this.d;
        boolean z = this.e;
        if (rq5Var.j && rq5Var.g) {
            rq5Var.m = rq5Var.c;
            rq5Var.j = false;
        } else if (rq5Var.h || rq5Var.g) {
            if (z && rq5Var.i) {
                rq5Var.a(i + ((int) (j - rq5Var.b)));
            }
            rq5Var.k = rq5Var.b;
            rq5Var.l = rq5Var.e;
            rq5Var.m = rq5Var.c;
            rq5Var.i = true;
        }
        if (!this.e) {
            cy7 cy7Var = this.g;
            cy7Var.b(i2);
            cy7 cy7Var2 = this.h;
            cy7Var2.b(i2);
            cy7 cy7Var3 = this.i;
            cy7Var3.b(i2);
            if (cy7Var.c && cy7Var2.c && cy7Var3.c) {
                String str = this.b;
                int i3 = cy7Var.e;
                byte[] bArr = new byte[cy7Var2.e + i3 + cy7Var3.e];
                System.arraycopy(cy7Var.d, 0, bArr, 0, i3);
                System.arraycopy(cy7Var2.d, 0, bArr, cy7Var.e, cy7Var2.e);
                System.arraycopy(cy7Var3.d, 0, bArr, cy7Var.e + cy7Var2.e, cy7Var3.e);
                String str2 = null;
                hy7 i4 = v3e.i(cy7Var2.d, 3, cy7Var2.e, null);
                ey7 ey7Var = i4.b;
                if (ey7Var != null) {
                    str2 = ip2.a(ey7Var.a, ey7Var.c, ey7Var.d, ey7Var.f, ey7Var.b, ey7Var.e);
                }
                hx4 hx4Var = new hx4();
                hx4Var.a = str;
                hx4Var.r = zt7.n("video/mp2t");
                hx4Var.s = zt7.n("video/hevc");
                hx4Var.k = str2;
                hx4Var.z = i4.f;
                hx4Var.A = i4.g;
                hx4Var.C = i4.h;
                hx4Var.D = i4.i;
                hx4Var.K = new tq2(i4.l, i4.m, i4.n, null, i4.d + 8, i4.e + 8);
                hx4Var.H = i4.j;
                hx4Var.u = i4.k;
                hx4Var.L = i4.a + 1;
                hx4Var.v = Collections.singletonList(bArr);
                ix4 ix4Var = new ix4(hx4Var);
                this.c.g(ix4Var);
                int i5 = ix4Var.v;
                alf.q(i5 != -1);
                y35Var.o(i5);
                this.e = true;
            }
        }
        cy7 cy7Var4 = this.j;
        boolean b = cy7Var4.b(i2);
        ye8 ye8Var = this.n;
        if (b) {
            ye8Var.L(v3e.m(cy7Var4.e, cy7Var4.d), cy7Var4.d);
            ye8Var.O(5);
            y35Var.a(j2, ye8Var);
        }
        cy7 cy7Var5 = this.k;
        if (cy7Var5.b(i2)) {
            ye8Var.L(v3e.m(cy7Var5.e, cy7Var5.d), cy7Var5.d);
            ye8Var.O(5);
            y35Var.a(j2, ye8Var);
        }
    }

    @Override // e24
    public final void c() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        v3e.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        rq5 rq5Var = this.d;
        if (rq5Var != null) {
            rq5Var.f = false;
            rq5Var.g = false;
            rq5Var.h = false;
            rq5Var.i = false;
            rq5Var.j = false;
        }
    }

    @Override // e24
    public final void e() {
        this.c.getClass();
        String str = ayc.a;
        this.a.d.d(0);
        b(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override // e24
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // e24
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.b = rrcVar.e;
        rrcVar.b();
        vmc n1 = vf4Var.n1(rrcVar.d, 2);
        this.c = n1;
        this.d = new rq5(n1);
        this.a.b(vf4Var, rrcVar);
    }

    public final void h(int i, int i2, byte[] bArr) {
        rq5 rq5Var = this.d;
        if (rq5Var.f) {
            int i3 = rq5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                rq5Var.g = (bArr[i4] & 128) != 0;
                rq5Var.f = false;
            } else {
                rq5Var.d = (i2 - i) + i3;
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
        rq5 rq5Var = this.d;
        boolean z = this.e;
        rq5Var.g = false;
        rq5Var.h = false;
        rq5Var.e = j2;
        rq5Var.d = 0;
        rq5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (rq5Var.i && !rq5Var.j) {
                if (z) {
                    rq5Var.a(i);
                }
                rq5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                rq5Var.h = !rq5Var.j;
                rq5Var.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        rq5Var.c = z2;
        rq5Var.f = z2 || i2 <= 9;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }

    @Override // e24
    public final void d() {
    }
}
