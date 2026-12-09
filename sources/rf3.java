// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rf3 extends tf3 implements Comparable {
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

    public rf3(int i, fac facVar, int i2, qf3 qf3Var, int i3, String str, String str2) {
        super(i, facVar, i2);
        int i4;
        boolean z = false;
        this.f = j07.c(i3, false);
        int i5 = this.d.e;
        int i6 = qf3Var.C;
        mh9 mh9Var = qf3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        mh9 u = str2 != null ? cu5.u(str2) : mh9Var.isEmpty() ? cu5.u("") : mh9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = vf3.g(this.d, (String) u.get(i8), qf3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : qf3Var.A;
        int i10 = this.d.f;
        w18 w18Var = vf3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        ur4 ur4Var = this.d;
        this.E = (ur4Var.f & 1088) != 0;
        int f = vf3.f(ur4Var, qf3Var.z);
        this.x = f;
        int g = vf3.g(this.d, str, vf3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (mh9Var.isEmpty() && bitCount > 0) || ((mh9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || qf3Var.x));
        if (j07.c(i3, qf3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // tf3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // tf3
    public final boolean b(tf3 tf3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(rf3 rf3Var) {
        pr2 c = pr2.a.c(this.f, rf3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(rf3Var.r);
        rq7 rq7Var = rq7.b;
        rq7 rq7Var2 = rq7.c;
        pr2 b = c.b(valueOf, valueOf2, rq7Var2);
        int i = rf3Var.s;
        int i2 = this.s;
        pr2 a = b.a(i2, i);
        int i3 = rf3Var.w;
        int i4 = this.w;
        pr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(rf3Var.x), rq7Var2).c(this.h, rf3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(rf3Var.n);
        if (i2 != 0) {
            rq7Var = rq7Var2;
        }
        pr2 a2 = c2.b(valueOf3, valueOf4, rq7Var).a(this.y, rf3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, rf3Var.E);
        }
        return a2.e();
    }
}
