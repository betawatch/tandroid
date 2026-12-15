// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dg3 extends fg3 implements Comparable {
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

    public dg3(int i, dcc dccVar, int i2, cg3 cg3Var, int i3, String str, String str2) {
        super(i, dccVar, i2);
        int i4;
        boolean z = false;
        this.f = g37.c(i3, false);
        int i5 = this.d.e;
        int i6 = cg3Var.C;
        li9 li9Var = cg3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        li9 u = str2 != null ? bv5.u(str2) : li9Var.isEmpty() ? bv5.u("") : li9Var;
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
        v28 v28Var = hg3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        is4 is4Var = this.d;
        this.E = (is4Var.f & 1088) != 0;
        int f = hg3.f(is4Var, cg3Var.z);
        this.x = f;
        int g = hg3.g(this.d, str, hg3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (li9Var.isEmpty() && bitCount > 0) || ((li9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || cg3Var.x));
        if (g37.c(i3, cg3Var.B0) && z2) {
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
        as2 c = as2.a.c(this.f, dg3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(dg3Var.r);
        gr7 gr7Var = gr7.b;
        gr7 gr7Var2 = gr7.c;
        as2 b = c.b(valueOf, valueOf2, gr7Var2);
        int i = dg3Var.s;
        int i2 = this.s;
        as2 a = b.a(i2, i);
        int i3 = dg3Var.w;
        int i4 = this.w;
        as2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(dg3Var.x), gr7Var2).c(this.h, dg3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(dg3Var.n);
        if (i2 != 0) {
            gr7Var = gr7Var2;
        }
        as2 a2 = c2.b(valueOf3, valueOf4, gr7Var).a(this.y, dg3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, dg3Var.E);
        }
        return a2.e();
    }
}
