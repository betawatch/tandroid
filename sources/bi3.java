// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bi3 extends di3 implements Comparable {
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

    public bi3(int i, nkc nkcVar, int i2, ai3 ai3Var, int i3, String str, String str2) {
        super(i, nkcVar, i2);
        int i4;
        boolean z = false;
        this.f = le9.d(i3, false);
        int i5 = this.d.e;
        int i6 = ai3Var.C;
        hp9 hp9Var = ai3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        hp9 u = str2 != null ? uz5.u(str2) : hp9Var.isEmpty() ? uz5.u("") : hp9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = fi3.g(this.d, (String) u.get(i8), ai3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : ai3Var.A;
        int i10 = this.d.f;
        f98 f98Var = fi3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        ew4 ew4Var = this.d;
        this.H = (ew4Var.f & 1088) != 0;
        int f = fi3.f(ew4Var, ai3Var.z);
        this.x = f;
        int g = fi3.g(this.d, str, fi3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (hp9Var.isEmpty() && bitCount > 0) || ((hp9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || ai3Var.x));
        if (le9.d(i3, ai3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // di3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // di3
    public final boolean b(di3 di3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(bi3 bi3Var) {
        ft2 d = ft2.a.d(this.f, bi3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(bi3Var.r);
        jx7 jx7Var = jx7.b;
        jx7 jx7Var2 = jx7.c;
        ft2 c = d.c(valueOf, valueOf2, jx7Var2);
        int i = bi3Var.s;
        int i2 = this.s;
        ft2 a = c.a(i2, i);
        int i3 = bi3Var.w;
        int i4 = this.w;
        ft2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(bi3Var.x), jx7Var2).d(this.h, bi3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(bi3Var.n);
        if (i2 != 0) {
            jx7Var = jx7Var2;
        }
        ft2 a2 = d2.c(valueOf3, valueOf4, jx7Var).a(this.y, bi3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, bi3Var.H);
        }
        return a2.f();
    }
}
