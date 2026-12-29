// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class t2a {
    public final yr7 a;
    public final int b;
    public final on7 c;
    public boolean d;

    public t2a(et4 et4Var, yr7 yr7Var) {
        this.a = yr7Var;
        this.c = et4Var.m;
        this.b = l4i.b(et4Var.t);
    }

    public static String i(et4 et4Var, fv5 fv5Var) {
        String str = et4Var.t;
        xn2 xn2Var = et4Var.L;
        str.getClass();
        boolean m = xn7.m(str);
        qv5 qv5Var = new qv5(4);
        qv5Var.f(str);
        if (m) {
            qv5Var.c("video/hevc");
            qv5Var.c("video/avc");
        }
        qv5Var.g(fv5Var);
        fv5 c = qv5Var.h().c();
        for (int i = 0; i < c.size(); i++) {
            String str2 = (String) c.get(i);
            if (fv5Var.contains(str2)) {
                if (m && xn2.h(xn2Var)) {
                    if (!v64.f(str2, xn2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!v64.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract jd5 j(ky3 ky3Var, et4 et4Var, int i);

    public abstract xb3 k();

    public abstract et4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
