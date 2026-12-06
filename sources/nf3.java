// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nf3 extends pf3 implements Comparable {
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

    public nf3(int i, l9c l9cVar, int i2, mf3 mf3Var, int i3, String str, String str2) {
        super(i, l9cVar, i2);
        int i4;
        boolean z = false;
        this.f = ez6.c(i3, false);
        int i5 = this.d.e;
        int i6 = mf3Var.C;
        ig9 ig9Var = mf3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        ig9 u = str2 != null ? ys5.u(str2) : ig9Var.isEmpty() ? ys5.u("") : ig9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = rf3.g(this.d, (String) u.get(i8), mf3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : mf3Var.A;
        int i10 = this.d.f;
        r08 r08Var = rf3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        or4 or4Var = this.d;
        this.E = (or4Var.f & 1088) != 0;
        int f = rf3.f(or4Var, mf3Var.z);
        this.x = f;
        int g = rf3.g(this.d, str, rf3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (ig9Var.isEmpty() && bitCount > 0) || ((ig9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || mf3Var.x));
        if (ez6.c(i3, mf3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // pf3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // pf3
    public final boolean b(pf3 pf3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(nf3 nf3Var) {
        kr2 c = kr2.a.c(this.f, nf3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(nf3Var.r);
        jp7 jp7Var = jp7.b;
        jp7 jp7Var2 = jp7.c;
        kr2 b = c.b(valueOf, valueOf2, jp7Var2);
        int i = nf3Var.s;
        int i2 = this.s;
        kr2 a = b.a(i2, i);
        int i3 = nf3Var.w;
        int i4 = this.w;
        kr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(nf3Var.x), jp7Var2).c(this.h, nf3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(nf3Var.n);
        if (i2 != 0) {
            jp7Var = jp7Var2;
        }
        kr2 a2 = c2.b(valueOf3, valueOf4, jp7Var).a(this.y, nf3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, nf3Var.E);
        }
        return a2.e();
    }
}
