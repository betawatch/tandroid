// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class oe3 extends qe3 implements Comparable {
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

    public oe3(int i, y6c y6cVar, int i2, ne3 ne3Var, int i3, String str, String str2) {
        super(i, y6cVar, i2);
        int i4;
        boolean z = false;
        this.f = rw6.c(i3, false);
        int i5 = this.d.e;
        int i6 = ne3Var.C;
        de9 de9Var = ne3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        de9 u = str2 != null ? or5.u(str2) : de9Var.isEmpty() ? or5.u("") : de9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = se3.g(this.d, (String) u.get(i8), ne3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : ne3Var.A;
        int i10 = this.d.f;
        my7 my7Var = se3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        jq4 jq4Var = this.d;
        this.E = (jq4Var.f & 1088) != 0;
        int f = se3.f(jq4Var, ne3Var.z);
        this.x = f;
        int g = se3.g(this.d, str, se3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (de9Var.isEmpty() && bitCount > 0) || ((de9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || ne3Var.x));
        if (rw6.c(i3, ne3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // qe3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // qe3
    public final boolean b(qe3 qe3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(oe3 oe3Var) {
        sq2 c = sq2.a.c(this.f, oe3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(oe3Var.r);
        co7 co7Var = co7.b;
        co7 co7Var2 = co7.c;
        sq2 b = c.b(valueOf, valueOf2, co7Var2);
        int i = oe3Var.s;
        int i2 = this.s;
        sq2 a = b.a(i2, i);
        int i3 = oe3Var.w;
        int i4 = this.w;
        sq2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(oe3Var.x), co7Var2).c(this.h, oe3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(oe3Var.n);
        if (i2 != 0) {
            co7Var = co7Var2;
        }
        sq2 a2 = c2.b(valueOf3, valueOf4, co7Var).a(this.y, oe3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, oe3Var.E);
        }
        return a2.e();
    }
}
