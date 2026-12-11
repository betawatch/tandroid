// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qf3 extends sf3 implements Comparable {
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

    public qf3(int i, z9c z9cVar, int i2, pf3 pf3Var, int i3, String str, String str2) {
        super(i, z9cVar, i2);
        int i4;
        boolean z = false;
        this.f = xz6.c(i3, false);
        int i5 = this.d.e;
        int i6 = pf3Var.C;
        dh9 dh9Var = pf3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        dh9 u = str2 != null ? bu5.u(str2) : dh9Var.isEmpty() ? bu5.u("") : dh9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = uf3.g(this.d, (String) u.get(i8), pf3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : pf3Var.A;
        int i10 = this.d.f;
        l18 l18Var = uf3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        sr4 sr4Var = this.d;
        this.E = (sr4Var.f & 1088) != 0;
        int f = uf3.f(sr4Var, pf3Var.z);
        this.x = f;
        int g = uf3.g(this.d, str, uf3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (dh9Var.isEmpty() && bitCount > 0) || ((dh9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || pf3Var.x));
        if (xz6.c(i3, pf3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // sf3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // sf3
    public final boolean b(sf3 sf3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(qf3 qf3Var) {
        or2 c = or2.a.c(this.f, qf3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(qf3Var.r);
        eq7 eq7Var = eq7.b;
        eq7 eq7Var2 = eq7.c;
        or2 b = c.b(valueOf, valueOf2, eq7Var2);
        int i = qf3Var.s;
        int i2 = this.s;
        or2 a = b.a(i2, i);
        int i3 = qf3Var.w;
        int i4 = this.w;
        or2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(qf3Var.x), eq7Var2).c(this.h, qf3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(qf3Var.n);
        if (i2 != 0) {
            eq7Var = eq7Var2;
        }
        or2 a2 = c2.b(valueOf3, valueOf4, eq7Var).a(this.y, qf3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, qf3Var.E);
        }
        return a2.e();
    }
}
