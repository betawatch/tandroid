// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class id3 extends kd3 implements Comparable {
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

    public id3(int i, l8f l8fVar, int i2, hd3 hd3Var, int i3, String str, String str2) {
        super(i, l8fVar, i2);
        int i4;
        boolean z = false;
        this.f = s98.c(i3, false);
        int i5 = this.d.e;
        int i6 = hd3Var.C;
        da9 da9Var = hd3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        da9 u = str2 != null ? xp5.u(str2) : da9Var.isEmpty() ? xp5.u("") : da9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = md3.g(this.d, (String) u.get(i8), hd3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : hd3Var.A;
        int i10 = this.d.f;
        qx7 qx7Var = md3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        wo4 wo4Var = this.d;
        this.H = (wo4Var.f & 1088) != 0;
        int f = md3.f(wo4Var, hd3Var.z);
        this.x = f;
        int g = md3.g(this.d, str, md3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (da9Var.isEmpty() && bitCount > 0) || ((da9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || hd3Var.x));
        if (s98.c(i3, hd3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // kd3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // kd3
    public final boolean b(kd3 kd3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(id3 id3Var) {
        ap2 d = ap2.a.d(this.f, id3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(id3Var.r);
        wl7 wl7Var = wl7.b;
        wl7 wl7Var2 = wl7.c;
        ap2 c = d.c(valueOf, valueOf2, wl7Var2);
        int i = id3Var.s;
        int i2 = this.s;
        ap2 a = c.a(i2, i);
        int i3 = id3Var.w;
        int i4 = this.w;
        ap2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(id3Var.x), wl7Var2).d(this.h, id3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(id3Var.n);
        if (i2 != 0) {
            wl7Var = wl7Var2;
        }
        ap2 a2 = d2.c(valueOf3, valueOf4, wl7Var).a(this.y, id3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, id3Var.H);
        }
        return a2.f();
    }
}
