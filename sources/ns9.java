// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ns9 {
    public final el7 a;
    public final int b;
    public final tg7 c;
    public boolean d;

    public ns9(wo4 wo4Var, el7 el7Var) {
        this.a = el7Var;
        this.c = wo4Var.m;
        this.b = nei.b(wo4Var.t);
    }

    public static String i(wo4 wo4Var, xp5 xp5Var) {
        String str = wo4Var.t;
        nl2 nl2Var = wo4Var.L;
        str.getClass();
        boolean m = ch7.m(str);
        iq5 iq5Var = new iq5(4);
        iq5Var.f(str);
        if (m) {
            iq5Var.f("video/hevc");
            iq5Var.f("video/avc");
        }
        iq5Var.g(xp5Var);
        xp5 c = iq5Var.h().c();
        for (int i = 0; i < c.size(); i++) {
            String str2 = (String) c.get(i);
            if (xp5Var.contains(str2)) {
                if (m && nl2.h(nl2Var)) {
                    if (!f34.f(str2, nl2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!f34.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract t85 j(iv3 iv3Var, wo4 wo4Var, int i);

    public abstract d93 k();

    public abstract wo4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
