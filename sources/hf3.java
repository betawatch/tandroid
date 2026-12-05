// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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

    public hf3(int i, f9c f9cVar, int i2, gf3 gf3Var, int i3, String str, String str2) {
        super(i, f9cVar, i2);
        int i4;
        boolean z = false;
        this.f = wx6.c(i3, false);
        int i5 = this.d.e;
        int i6 = gf3Var.C;
        yf9 yf9Var = gf3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        yf9 u = str2 != null ? rs5.u(str2) : yf9Var.isEmpty() ? rs5.u("") : yf9Var;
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
        k08 k08Var = lf3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        mr4 mr4Var = this.d;
        this.E = (mr4Var.f & 1088) != 0;
        int f = lf3.f(mr4Var, gf3Var.z);
        this.x = f;
        int g = lf3.g(this.d, str, lf3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (yf9Var.isEmpty() && bitCount > 0) || ((yf9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || gf3Var.x));
        if (wx6.c(i3, gf3Var.B0) && z2) {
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
        gr2 c = gr2.a.c(this.f, hf3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(hf3Var.r);
        dp7 dp7Var = dp7.b;
        dp7 dp7Var2 = dp7.c;
        gr2 b = c.b(valueOf, valueOf2, dp7Var2);
        int i = hf3Var.s;
        int i2 = this.s;
        gr2 a = b.a(i2, i);
        int i3 = hf3Var.w;
        int i4 = this.w;
        gr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(hf3Var.x), dp7Var2).c(this.h, hf3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(hf3Var.n);
        if (i2 != 0) {
            dp7Var = dp7Var2;
        }
        gr2 a2 = c2.b(valueOf3, valueOf4, dp7Var).a(this.y, hf3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, hf3Var.E);
        }
        return a2.e();
    }
}
