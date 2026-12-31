// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class me3 extends oe3 implements Comparable {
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

    public me3(int i, i8f i8fVar, int i2, le3 le3Var, int i3, String str, String str2) {
        super(i, i8fVar, i2);
        int i4;
        boolean z = false;
        this.f = dd8.c(i3, false);
        int i5 = this.d.e;
        int i6 = le3Var.C;
        wd9 wd9Var = le3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        wd9 u = str2 != null ? vr5.u(str2) : wd9Var.isEmpty() ? vr5.u("") : wd9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = qe3.g(this.d, (String) u.get(i8), le3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : le3Var.A;
        int i10 = this.d.f;
        g08 g08Var = qe3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        qq4 qq4Var = this.d;
        this.H = (qq4Var.f & 1088) != 0;
        int f = qe3.f(qq4Var, le3Var.z);
        this.x = f;
        int g = qe3.g(this.d, str, qe3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (wd9Var.isEmpty() && bitCount > 0) || ((wd9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || le3Var.x));
        if (dd8.c(i3, le3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // oe3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // oe3
    public final boolean b(oe3 oe3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(me3 me3Var) {
        wp2 d = wp2.a.d(this.f, me3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(me3Var.r);
        ko7 ko7Var = ko7.b;
        ko7 ko7Var2 = ko7.c;
        wp2 c = d.c(valueOf, valueOf2, ko7Var2);
        int i = me3Var.s;
        int i2 = this.s;
        wp2 a = c.a(i2, i);
        int i3 = me3Var.w;
        int i4 = this.w;
        wp2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(me3Var.x), ko7Var2).d(this.h, me3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(me3Var.n);
        if (i2 != 0) {
            ko7Var = ko7Var2;
        }
        wp2 a2 = d2.c(valueOf3, valueOf4, ko7Var).a(this.y, me3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, me3Var.H);
        }
        return a2.f();
    }
}
