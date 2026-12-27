// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class paa {
    public final xx7 a;
    public final int b;
    public final mt7 c;
    public boolean d;

    public paa(cx4 cx4Var, xx7 xx7Var) {
        this.a = xx7Var;
        this.c = cx4Var.m;
        this.b = x9h.b(cx4Var.t);
    }

    public static String i(cx4 cx4Var, t06 t06Var) {
        String str = cx4Var.t;
        lq2 lq2Var = cx4Var.L;
        str.getClass();
        boolean m = vt7.m(str);
        e16 e16Var = new e16(4);
        e16Var.f(str);
        if (m) {
            e16Var.c("video/hevc");
            e16Var.c("video/avc");
        }
        e16Var.g(t06Var);
        t06 c = e16Var.h().c();
        for (int i = 0; i < c.size(); i++) {
            String str2 = (String) c.get(i);
            if (t06Var.contains(str2)) {
                if (m && lq2.h(lq2Var)) {
                    if (!ka4.f(str2, lq2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!ka4.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract lh5 j(l14 l14Var, cx4 cx4Var, int i);

    public abstract te3 k();

    public abstract cx4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
