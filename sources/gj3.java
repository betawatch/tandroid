// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gj3 extends ij3 implements Comparable {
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

    public gj3(int i, rmc rmcVar, int i2, fj3 fj3Var, int i3, String str, String str2) {
        super(i, rmcVar, i2);
        int i4;
        boolean z = false;
        this.f = dg9.c(i3, false);
        int i5 = this.d.e;
        int i6 = fj3Var.C;
        zq9 zq9Var = fj3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        zq9 u = str2 != null ? b16.u(str2) : zq9Var.isEmpty() ? b16.u("") : zq9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = kj3.g(this.d, (String) u.get(i8), fj3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : fj3Var.A;
        int i10 = this.d.f;
        ua8 ua8Var = kj3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        ix4 ix4Var = this.d;
        this.H = (ix4Var.f & 1088) != 0;
        int f = kj3.f(ix4Var, fj3Var.z);
        this.x = f;
        int g = kj3.g(this.d, str, kj3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (zq9Var.isEmpty() && bitCount > 0) || ((zq9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || fj3Var.x));
        if (dg9.c(i3, fj3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // ij3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // ij3
    public final boolean b(ij3 ij3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(gj3 gj3Var) {
        iu2 d = iu2.a.d(this.f, gj3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(gj3Var.r);
        uy7 uy7Var = uy7.b;
        uy7 uy7Var2 = uy7.c;
        iu2 c = d.c(valueOf, valueOf2, uy7Var2);
        int i = gj3Var.s;
        int i2 = this.s;
        iu2 a = c.a(i2, i);
        int i3 = gj3Var.w;
        int i4 = this.w;
        iu2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(gj3Var.x), uy7Var2).d(this.h, gj3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(gj3Var.n);
        if (i2 != 0) {
            uy7Var = uy7Var2;
        }
        iu2 a2 = d2.c(valueOf3, valueOf4, uy7Var).a(this.y, gj3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, gj3Var.H);
        }
        return a2.f();
    }
}
