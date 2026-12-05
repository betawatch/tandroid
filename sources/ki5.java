// default package

import java.util.Collections;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ki5 implements fx3 {
    public final h6a a;
    public String b;
    public j9c c;
    public ji5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final lo7 g = new lo7(32);
    public final lo7 h = new lo7(33);
    public final lo7 i = new lo7(34);
    public final lo7 j = new lo7(39);
    public final lo7 k = new lo7(40);
    public long m = -9223372036854775807L;
    public final l48 n = new l48();

    public ki5(h6a h6aVar) {
        this.a = h6aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        sx4 sx4Var = this.a.d;
        ji5 ji5Var = this.d;
        boolean z = this.e;
        if (ji5Var.j && ji5Var.g) {
            ji5Var.m = ji5Var.c;
            ji5Var.j = false;
        } else if (ji5Var.h || ji5Var.g) {
            if (z && ji5Var.i) {
                ji5Var.a(i + ((int) (j - ji5Var.b)));
            }
            ji5Var.k = ji5Var.b;
            ji5Var.l = ji5Var.e;
            ji5Var.m = ji5Var.c;
            ji5Var.i = true;
        }
        if (!this.e) {
            lo7 lo7Var = this.g;
            lo7Var.b(i2);
            lo7 lo7Var2 = this.h;
            lo7Var2.b(i2);
            lo7 lo7Var3 = this.i;
            lo7Var3.b(i2);
            if (lo7Var.c && lo7Var2.c && lo7Var3.c) {
                String str = this.b;
                int i3 = lo7Var.e;
                byte[] bArr = new byte[lo7Var2.e + i3 + lo7Var3.e];
                System.arraycopy(lo7Var.d, 0, bArr, 0, i3);
                System.arraycopy(lo7Var2.d, 0, bArr, lo7Var.e, lo7Var2.e);
                System.arraycopy(lo7Var3.d, 0, bArr, lo7Var.e + lo7Var2.e, lo7Var3.e);
                String str2 = null;
                qo7 i4 = aod.i(lo7Var2.d, 3, lo7Var2.e, null);
                no7 no7Var = i4.b;
                if (no7Var != null) {
                    str2 = im2.a(no7Var.a, no7Var.c, no7Var.d, no7Var.f, no7Var.b, no7Var.e);
                }
                lr4 lr4Var = new lr4();
                lr4Var.a = str;
                lr4Var.r = uk7.n("video/mp2t");
                lr4Var.s = uk7.n("video/hevc");
                lr4Var.k = str2;
                lr4Var.z = i4.e;
                lr4Var.A = i4.f;
                lr4Var.C = i4.g;
                lr4Var.D = i4.h;
                lr4Var.K = new sn2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                lr4Var.H = i4.i;
                lr4Var.u = i4.j;
                lr4Var.L = i4.a + 1;
                lr4Var.v = Collections.singletonList(bArr);
                mr4 mr4Var = new mr4(lr4Var);
                this.c.g(mr4Var);
                int i5 = mr4Var.v;
                q4f.p(i5 != -1);
                sx4Var.o(i5);
                this.e = true;
            }
        }
        lo7 lo7Var4 = this.j;
        boolean b = lo7Var4.b(i2);
        l48 l48Var = this.n;
        if (b) {
            l48Var.L(aod.m(lo7Var4.e, lo7Var4.d), lo7Var4.d);
            l48Var.O(5);
            sx4Var.a(j2, l48Var);
        }
        lo7 lo7Var5 = this.k;
        if (lo7Var5.b(i2)) {
            l48Var.L(aod.m(lo7Var5.e, lo7Var5.d), lo7Var5.d);
            l48Var.O(5);
            sx4Var.a(j2, l48Var);
        }
    }

    @Override // fx3
    public final void b(l48 l48Var) {
        int i;
        this.c.getClass();
        String str = wjc.a;
        while (l48Var.a() > 0) {
            int i2 = l48Var.b;
            int i3 = l48Var.c;
            byte[] bArr = l48Var.a;
            this.l += l48Var.a();
            this.c.e(l48Var.a(), l48Var);
            while (i2 < i3) {
                int b = aod.b(bArr, i2, i3, this.f);
                if (b == i3) {
                    c(i2, i3, bArr);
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
                    c(i2, i5, bArr);
                }
                int i8 = i3 - i5;
                long j = this.l - i8;
                a(i8, i7 < 0 ? -i7 : 0, j, this.m);
                i(i8, i4, j, this.m);
                i2 = i5 + i6;
            }
        }
    }

    public final void c(int i, int i2, byte[] bArr) {
        ji5 ji5Var = this.d;
        if (ji5Var.f) {
            int i3 = ji5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                ji5Var.g = (bArr[i4] & 128) != 0;
                ji5Var.f = false;
            } else {
                ji5Var.d = (i2 - i) + i3;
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

    @Override // fx3
    public final void d() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        aod.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        ji5 ji5Var = this.d;
        if (ji5Var != null) {
            ji5Var.f = false;
            ji5Var.g = false;
            ji5Var.h = false;
            ji5Var.i = false;
            ji5Var.j = false;
        }
    }

    @Override // fx3
    public final void f() {
        this.c.getClass();
        String str = wjc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override // fx3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // fx3
    public final void h(ga4 ga4Var, ydc ydcVar) {
        ydcVar.a();
        ydcVar.b();
        this.b = ydcVar.e;
        ydcVar.b();
        j9c e0 = ga4Var.e0(ydcVar.d, 2);
        this.c = e0;
        this.d = new ji5(e0);
        this.a.b(ga4Var, ydcVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        ji5 ji5Var = this.d;
        boolean z = this.e;
        ji5Var.g = false;
        ji5Var.h = false;
        ji5Var.e = j2;
        ji5Var.d = 0;
        ji5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (ji5Var.i && !ji5Var.j) {
                if (z) {
                    ji5Var.a(i);
                }
                ji5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                ji5Var.h = !ji5Var.j;
                ji5Var.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        ji5Var.c = z2;
        ji5Var.f = z2 || i2 <= 9;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }

    @Override // fx3
    public final void e() {
    }
}
