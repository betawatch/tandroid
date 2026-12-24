// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ag3 extends cg3 implements Comparable {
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

    public ag3(int i, sec secVar, int i2, zf3 zf3Var, int i3, String str, String str2) {
        super(i, secVar, i2);
        int i4;
        boolean z = false;
        this.f = j47.c(i3, false);
        int i5 = this.d.e;
        int i6 = zf3Var.C;
        gk9 gk9Var = zf3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        gk9 u = str2 != null ? lv5.u(str2) : gk9Var.isEmpty() ? lv5.u("") : gk9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = eg3.g(this.d, (String) u.get(i8), zf3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : zf3Var.A;
        int i10 = this.d.f;
        h48 h48Var = eg3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        is4 is4Var = this.d;
        this.E = (is4Var.f & 1088) != 0;
        int f = eg3.f(is4Var, zf3Var.z);
        this.x = f;
        int g = eg3.g(this.d, str, eg3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (gk9Var.isEmpty() && bitCount > 0) || ((gk9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || zf3Var.x));
        if (j47.c(i3, zf3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // cg3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // cg3
    public final boolean b(cg3 cg3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ag3 ag3Var) {
        yr2 c = yr2.a.c(this.f, ag3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(ag3Var.r);
        is7 is7Var = is7.b;
        is7 is7Var2 = is7.c;
        yr2 b = c.b(valueOf, valueOf2, is7Var2);
        int i = ag3Var.s;
        int i2 = this.s;
        yr2 a = b.a(i2, i);
        int i3 = ag3Var.w;
        int i4 = this.w;
        yr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(ag3Var.x), is7Var2).c(this.h, ag3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(ag3Var.n);
        if (i2 != 0) {
            is7Var = is7Var2;
        }
        yr2 a2 = c2.b(valueOf3, valueOf4, is7Var).a(this.y, ag3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, ag3Var.E);
        }
        return a2.e();
    }
}
