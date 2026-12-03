// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class if3 extends kf3 implements Comparable {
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

    public if3(int i, r7c r7cVar, int i2, hf3 hf3Var, int i3, String str, String str2) {
        super(i, r7cVar, i2);
        int i4;
        boolean z = false;
        this.f = x07.c(i3, false);
        int i5 = this.d.e;
        int i6 = hf3Var.C;
        te9 te9Var = hf3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        te9 u = str2 != null ? ks5.u(str2) : te9Var.isEmpty() ? ks5.u("") : te9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = mf3.g(this.d, (String) u.get(i8), hf3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : hf3Var.A;
        int i10 = this.d.f;
        cz7 cz7Var = mf3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        er4 er4Var = this.d;
        this.E = (er4Var.f & 1088) != 0;
        int f = mf3.f(er4Var, hf3Var.z);
        this.x = f;
        int g = mf3.g(this.d, str, mf3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (te9Var.isEmpty() && bitCount > 0) || ((te9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || hf3Var.x));
        if (x07.c(i3, hf3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // kf3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // kf3
    public final boolean b(kf3 kf3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(if3 if3Var) {
        gr2 c = gr2.a.c(this.f, if3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(if3Var.r);
        so7 so7Var = so7.b;
        so7 so7Var2 = so7.c;
        gr2 b = c.b(valueOf, valueOf2, so7Var2);
        int i = if3Var.s;
        int i2 = this.s;
        gr2 a = b.a(i2, i);
        int i3 = if3Var.w;
        int i4 = this.w;
        gr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(if3Var.x), so7Var2).c(this.h, if3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(if3Var.n);
        if (i2 != 0) {
            so7Var = so7Var2;
        }
        gr2 a2 = c2.b(valueOf3, valueOf4, so7Var).a(this.y, if3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, if3Var.E);
        }
        return a2.e();
    }
}
