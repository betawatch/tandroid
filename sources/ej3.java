// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ej3 extends gj3 implements Comparable {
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

    public ej3(int i, hlc hlcVar, int i2, dj3 dj3Var, int i3, String str, String str2) {
        super(i, hlcVar, i2);
        int i4;
        boolean z = false;
        this.f = hd9.c(i3, false);
        int i5 = this.d.e;
        int i6 = dj3Var.C;
        zp9 zp9Var = dj3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        zp9 u = str2 != null ? x06.u(str2) : zp9Var.isEmpty() ? x06.u("") : zp9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = ij3.g(this.d, (String) u.get(i8), dj3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : dj3Var.A;
        int i10 = this.d.f;
        x98 x98Var = ij3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        gx4 gx4Var = this.d;
        this.H = (gx4Var.f & 1088) != 0;
        int f = ij3.f(gx4Var, dj3Var.z);
        this.x = f;
        int g = ij3.g(this.d, str, ij3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (zp9Var.isEmpty() && bitCount > 0) || ((zp9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || dj3Var.x));
        if (hd9.c(i3, dj3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // gj3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // gj3
    public final boolean b(gj3 gj3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ej3 ej3Var) {
        gu2 d = gu2.a.d(this.f, ej3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(ej3Var.r);
        gy7 gy7Var = gy7.b;
        gy7 gy7Var2 = gy7.c;
        gu2 c = d.c(valueOf, valueOf2, gy7Var2);
        int i = ej3Var.s;
        int i2 = this.s;
        gu2 a = c.a(i2, i);
        int i3 = ej3Var.w;
        int i4 = this.w;
        gu2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(ej3Var.x), gy7Var2).d(this.h, ej3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(ej3Var.n);
        if (i2 != 0) {
            gy7Var = gy7Var2;
        }
        gu2 a2 = d2.c(valueOf3, valueOf4, gy7Var).a(this.y, ej3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, ej3Var.H);
        }
        return a2.f();
    }
}
