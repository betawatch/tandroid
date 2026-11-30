// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class td3 extends vd3 implements Comparable {
    public final boolean E;
    public final boolean e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public td3(int i, r5c r5cVar, int i2, sd3 sd3Var, int i3, String str, String str2) {
        super(i, r5cVar, i2);
        int i4;
        boolean z = false;
        this.f = uv6.c(i3, false);
        int i5 = this.d.e;
        int i6 = sd3Var.C;
        yc9 yc9Var = sd3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        yc9 u = str2 != null ? sq5.u(str2) : yc9Var.isEmpty() ? sq5.u("") : yc9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = xd3.g(this.d, (String) u.get(i8), sd3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : sd3Var.A;
        int i10 = this.d.f;
        hx7 hx7Var = xd3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        np4 np4Var = this.d;
        this.E = (np4Var.f & 1088) != 0;
        int f = xd3.f(np4Var, sd3Var.z);
        this.x = f;
        int g = xd3.g(this.d, str, xd3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (yc9Var.isEmpty() && bitCount > 0) || ((yc9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || sd3Var.x));
        if (uv6.c(i3, sd3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // vd3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // vd3
    public final boolean b(vd3 vd3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(td3 td3Var) {
        zp2 c = zp2.a.c(this.f, td3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(td3Var.r);
        cn7 cn7Var = cn7.b;
        cn7 cn7Var2 = cn7.c;
        zp2 b = c.b(valueOf, valueOf2, cn7Var2);
        int i = td3Var.s;
        int i2 = this.s;
        zp2 a = b.a(i2, i);
        int i3 = td3Var.w;
        int i4 = this.w;
        zp2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(td3Var.x), cn7Var2).c(this.h, td3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(td3Var.n);
        if (i2 != 0) {
            cn7Var = cn7Var2;
        }
        zp2 a2 = c2.b(valueOf3, valueOf4, cn7Var).a(this.y, td3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, td3Var.E);
        }
        return a2.e();
    }
}
