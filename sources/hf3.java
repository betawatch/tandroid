// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hf3 extends jf3 implements Comparable {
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

    public hf3(int i, r7c r7cVar, int i2, gf3 gf3Var, int i3, String str, String str2) {
        super(i, r7cVar, i2);
        int i4;
        boolean z = false;
        this.f = ny6.c(i3, false);
        int i5 = this.d.e;
        int i6 = gf3Var.C;
        te9 te9Var = gf3Var.y;
        int i7 = i5 & (~i6);
        this.h = (i7 & 1) != 0;
        this.n = (i7 & 2) != 0;
        te9 u = str2 != null ? js5.u(str2) : te9Var.isEmpty() ? js5.u("") : te9Var;
        int i8 = 0;
        while (true) {
            if (i8 >= u.d) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = lf3.g(this.d, (String) u.get(i8), gf3Var.D);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.r = i8;
        this.s = i4;
        int i9 = str2 != null ? 1088 : gf3Var.A;
        int i10 = this.d.f;
        cz7 cz7Var = lf3.l;
        int bitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i10 & i9) : Integer.MAX_VALUE;
        this.w = bitCount;
        dr4 dr4Var = this.d;
        this.E = (dr4Var.f & 1088) != 0;
        int f = lf3.f(dr4Var, gf3Var.z);
        this.x = f;
        int g = lf3.g(this.d, str, lf3.h(str) == null);
        this.y = g;
        boolean z2 = i4 > 0 || (te9Var.isEmpty() && bitCount > 0) || ((te9Var.isEmpty() && f != Integer.MAX_VALUE) || this.h || ((this.n && g > 0) || gf3Var.x));
        if (ny6.c(i3, gf3Var.B0) && z2) {
            z = true;
        }
        this.e = z;
    }

    @Override // jf3
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override // jf3
    public final boolean b(jf3 jf3Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(hf3 hf3Var) {
        fr2 c = fr2.a.c(this.f, hf3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(hf3Var.r);
        so7 so7Var = so7.b;
        so7 so7Var2 = so7.c;
        fr2 b = c.b(valueOf, valueOf2, so7Var2);
        int i = hf3Var.s;
        int i2 = this.s;
        fr2 a = b.a(i2, i);
        int i3 = hf3Var.w;
        int i4 = this.w;
        fr2 c2 = a.a(i4, i3).b(Integer.valueOf(this.x), Integer.valueOf(hf3Var.x), so7Var2).c(this.h, hf3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(hf3Var.n);
        if (i2 != 0) {
            so7Var = so7Var2;
        }
        fr2 a2 = c2.b(valueOf3, valueOf4, so7Var).a(this.y, hf3Var.y);
        if (i4 == 0) {
            a2 = a2.d(this.E, hf3Var.E);
        }
        return a2.e();
    }
}
