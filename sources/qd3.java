// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qd3 extends sd3 implements Comparable {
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

    public qd3(int i, k4c k4cVar, int i2, pd3 pd3Var, int i3, String str, String str2) {
        super(i, k4cVar, i2);
        int i4;
        boolean z = false;
        this.f = uv6.c(i3, false);
        int i5 = this.d.e;
        int i6 = pd3Var.C;
        rb9 rb9Var = pd3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        rb9 u = str2 != null ? op5.u(str2) : rb9Var.isEmpty() ? op5.u("") : rb9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = ud3.g(this.d, (String) u.get(i8), pd3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : pd3Var.A;
        int i10 = this.d.f;
        aw7 aw7Var = ud3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        ip4 ip4Var = this.d;
        this.E = (ip4Var.f & 1088) != 0;
        int f = ud3.f(ip4Var, pd3Var.z);
        this.x = f;
        int g = ud3.g(this.d, str, ud3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (rb9Var.isEmpty() && bitCount > 0) || ((rb9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || pd3Var.x));
        if (uv6.c(i3, pd3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // sd3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // sd3
    public final boolean b(sd3 sd3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(qd3 qd3Var) {
        yp2 c = yp2.a.c(this.f, qd3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(qd3Var.r);
        am7 am7Var = am7.b;
        am7 am7Var2 = am7.c;
        yp2 b = c.b(valueOf, valueOf2, am7Var2);
        int i = qd3Var.s;
        int i2 = this.s;
        yp2 a = b.a(i2, i);
        int i3 = qd3Var.w;
        int i4 = this.w;
        yp2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(qd3Var.x), am7Var2).c(this.h, qd3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(qd3Var.n);
        if (i2 != 0) {
            am7Var = am7Var2;
        }
        yp2 a2 = c2.b(valueOf3, valueOf4, am7Var).a(this.y, qd3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, qd3Var.E);
        }
        return a2.e();
    }
}
