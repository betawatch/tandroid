// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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

    public dg3(int i, sbc sbcVar, int i2, cg3 cg3Var, int i3, String str, String str2) {
        super(i, sbcVar, i2);
        int i4;
        boolean z = false;
        this.f = a37.c(i3, false);
        int i5 = this.d.e;
        int i6 = cg3Var.C;
        fi9 fi9Var = cg3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        fi9 u = str2 != null ? wu5.u(str2) : fi9Var.isEmpty() ? wu5.u("") : fi9Var;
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
        n28 n28Var = hg3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        fs4 fs4Var = this.d;
        this.E = (fs4Var.f & 1088) != 0;
        int f = hg3.f(fs4Var, cg3Var.z);
        this.x = f;
        int g = hg3.g(this.d, str, hg3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (fi9Var.isEmpty() && bitCount > 0) || ((fi9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || cg3Var.x));
        if (a37.c(i3, cg3Var.B0) && z2) {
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
        ar7 ar7Var = ar7.b;
        ar7 ar7Var2 = ar7.c;
        as2 b = c.b(valueOf, valueOf2, ar7Var2);
        int i = dg3Var.s;
        int i2 = this.s;
        as2 a = b.a(i2, i);
        int i3 = dg3Var.w;
        int i4 = this.w;
        as2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(dg3Var.x), ar7Var2).c(this.h, dg3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(dg3Var.n);
        if (i2 != 0) {
            ar7Var = ar7Var2;
        }
        as2 a2 = c2.b(valueOf3, valueOf4, ar7Var).a(this.y, dg3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, dg3Var.E);
        }
        return a2.e();
    }
}
