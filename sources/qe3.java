// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qe3 extends se3 implements Comparable {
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

    public qe3(int i, u4c u4cVar, int i2, pe3 pe3Var, int i3, String str, String str2) {
        super(i, u4cVar, i2);
        int i4;
        boolean z = false;
        this.f = ow6.c(i3, false);
        int i5 = this.d.e;
        int i6 = pe3Var.C;
        bc9 bc9Var = pe3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        bc9 u = str2 != null ? kq5.u(str2) : bc9Var.isEmpty() ? kq5.u("") : bc9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = ue3.g(this.d, (String) u.get(i8), pe3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : pe3Var.A;
        int i10 = this.d.f;
        jw7 jw7Var = ue3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        np4 np4Var = this.d;
        this.E = (np4Var.f & 1088) != 0;
        int f = ue3.f(np4Var, pe3Var.z);
        this.x = f;
        int g = ue3.g(this.d, str, ue3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (bc9Var.isEmpty() && bitCount > 0) || ((bc9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || pe3Var.x));
        if (ow6.c(i3, pe3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // se3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // se3
    public final boolean b(se3 se3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(qe3 qe3Var) {
        vq2 c = vq2.a.c(this.f, qe3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(qe3Var.r);
        vm7 vm7Var = vm7.b;
        vm7 vm7Var2 = vm7.c;
        vq2 b = c.b(valueOf, valueOf2, vm7Var2);
        int i = qe3Var.s;
        int i2 = this.s;
        vq2 a = b.a(i2, i);
        int i3 = qe3Var.w;
        int i4 = this.w;
        vq2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(qe3Var.x), vm7Var2).c(this.h, qe3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(qe3Var.n);
        if (i2 != 0) {
            vm7Var = vm7Var2;
        }
        vq2 a2 = c2.b(valueOf3, valueOf4, vm7Var).a(this.y, qe3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, qe3Var.E);
        }
        return a2.e();
    }
}
