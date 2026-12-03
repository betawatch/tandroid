// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hf3 extends jf3 implements Comparable {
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

    public hf3(int i, q7c q7cVar, int i2, gf3 gf3Var, int i3, String str, String str2) {
        super(i, q7cVar, i2);
        int i4;
        boolean z = false;
        this.f = my6.c(i3, false);
        int i5 = this.d.e;
        int i6 = gf3Var.C;
        se9 se9Var = gf3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        se9 u = str2 != null ? is5.u(str2) : se9Var.isEmpty() ? is5.u("") : se9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = lf3.g(this.d, (String) u.get(i8), gf3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : gf3Var.A;
        int i10 = this.d.f;
        bz7 bz7Var = lf3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        cr4 cr4Var = this.d;
        this.E = (cr4Var.f & 1088) != 0;
        int f = lf3.f(cr4Var, gf3Var.z);
        this.x = f;
        int g = lf3.g(this.d, str, lf3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (se9Var.isEmpty() && bitCount > 0) || ((se9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || gf3Var.x));
        if (my6.c(i3, gf3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // jf3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // jf3
    public final boolean b(jf3 jf3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(hf3 hf3Var) {
        fr2 c = fr2.a.c(this.f, hf3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(hf3Var.r);
        ro7 ro7Var = ro7.b;
        ro7 ro7Var2 = ro7.c;
        fr2 b = c.b(valueOf, valueOf2, ro7Var2);
        int i = hf3Var.s;
        int i2 = this.s;
        fr2 a = b.a(i2, i);
        int i3 = hf3Var.w;
        int i4 = this.w;
        fr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(hf3Var.x), ro7Var2).c(this.h, hf3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(hf3Var.n);
        if (i2 != 0) {
            ro7Var = ro7Var2;
        }
        fr2 a2 = c2.b(valueOf3, valueOf4, ro7Var).a(this.y, hf3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, hf3Var.E);
        }
        return a2.e();
    }
}
