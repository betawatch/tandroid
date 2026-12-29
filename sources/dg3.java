// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dg3 extends fg3 implements Comparable {
    public final boolean H;
    public final boolean e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public dg3(int i, a0f a0fVar, int i2, cg3 cg3Var, int i3, String str, String str2) {
        super(i, a0fVar, i2);
        int i4;
        boolean z = false;
        this.f = y69.c(i3, false);
        int i5 = this.d.e;
        int i6 = cg3Var.C;
        gj9 gj9Var = cg3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        gj9 u = str2 != null ? fv5.u(str2) : gj9Var.isEmpty() ? fv5.u("") : gj9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = hg3.g(this.d, (String) u.get(i8), cg3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : cg3Var.A;
        int i10 = this.d.f;
        q48 q48Var = hg3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        et4 et4Var = this.d;
        this.H = (et4Var.f & 1088) != 0;
        int f = hg3.f(et4Var, cg3Var.z);
        this.x = f;
        int g = hg3.g(this.d, str, hg3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (gj9Var.isEmpty() && bitCount > 0) || ((gj9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || cg3Var.x));
        if (y69.c(i3, cg3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // fg3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // fg3
    public final boolean b(fg3 fg3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(dg3 dg3Var) {
        mr2 d = mr2.a.d(this.f, dg3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(dg3Var.r);
        qs7 qs7Var = qs7.b;
        qs7 qs7Var2 = qs7.c;
        mr2 c = d.c(valueOf, valueOf2, qs7Var2);
        int i = dg3Var.s;
        int i2 = this.s;
        mr2 a = c.a(i2, i);
        int i3 = dg3Var.w;
        int i4 = this.w;
        mr2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(dg3Var.x), qs7Var2).d(this.h, dg3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(dg3Var.n);
        if (i2 != 0) {
            qs7Var = qs7Var2;
        }
        mr2 a2 = d2.c(valueOf3, valueOf4, qs7Var).a(this.y, dg3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, dg3Var.H);
        }
        return a2.f();
    }
}
