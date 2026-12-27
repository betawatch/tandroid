// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class q9a {
    public final jx7 a;
    public final int b;
    public final ys7 c;
    public boolean d;

    public q9a(bx4 bx4Var, jx7 jx7Var) {
        this.a = jx7Var;
        this.c = bx4Var.m;
        this.b = j8h.b(bx4Var.t);
    }

    public static String i(bx4 bx4Var, r06 r06Var) {
        String str = bx4Var.t;
        kq2 kq2Var = bx4Var.L;
        str.getClass();
        boolean m = ht7.m(str);
        c16 c16Var = new c16(4);
        c16Var.f(str);
        if (m) {
            c16Var.c("video/hevc");
            c16Var.c("video/avc");
        }
        c16Var.g(r06Var);
        r06 c = c16Var.h().c();
        for (int i = 0; i < c.size(); i++) {
            String str2 = (String) c.get(i);
            if (r06Var.contains(str2)) {
                if (m && kq2.h(kq2Var)) {
                    if (!ja4.f(str2, kq2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!ja4.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract jh5 j(k14 k14Var, bx4 bx4Var, int i);

    public abstract se3 k();

    public abstract bx4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
