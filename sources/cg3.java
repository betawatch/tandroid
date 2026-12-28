// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cg3 extends eg3 implements Comparable {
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

    public cg3(int i, wwe wweVar, int i2, bg3 bg3Var, int i3, String str, String str2) {
        super(i, wweVar, i2);
        int i4;
        boolean z = false;
        this.f = g59.c(i3, false);
        int i5 = this.d.e;
        int i6 = bg3Var.C;
        oh9 oh9Var = bg3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        oh9 u = str2 != null ? dv5.u(str2) : oh9Var.isEmpty() ? dv5.u("") : oh9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = gg3.g(this.d, (String) u.get(i8), bg3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : bg3Var.A;
        int i10 = this.d.f;
        z28 z28Var = gg3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        dt4 dt4Var = this.d;
        this.H = (dt4Var.f & 1088) != 0;
        int f = gg3.f(dt4Var, bg3Var.z);
        this.x = f;
        int g = gg3.g(this.d, str, gg3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (oh9Var.isEmpty() && bitCount > 0) || ((oh9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || bg3Var.x));
        if (g59.c(i3, bg3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // eg3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // eg3
    public final boolean b(eg3 eg3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(cg3 cg3Var) {
        lr2 d = lr2.a.d(this.f, cg3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(cg3Var.r);
        lr7 lr7Var = lr7.b;
        lr7 lr7Var2 = lr7.c;
        lr2 c = d.c(valueOf, valueOf2, lr7Var2);
        int i = cg3Var.s;
        int i2 = this.s;
        lr2 a = c.a(i2, i);
        int i3 = cg3Var.w;
        int i4 = this.w;
        lr2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(cg3Var.x), lr7Var2).d(this.h, cg3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(cg3Var.n);
        if (i2 != 0) {
            lr7Var = lr7Var2;
        }
        lr2 a2 = d2.c(valueOf3, valueOf4, lr7Var).a(this.y, cg3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, cg3Var.H);
        }
        return a2.f();
    }
}
