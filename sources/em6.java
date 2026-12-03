// default package

import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class em6 extends bad {
    public final HashMap l;
    public final HashMap m;

    public em6(ph0 ph0Var) {
        super(new lp6(ph0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // ph0
    public final ux6 c(s37 s37Var, o17 o17Var, long j) {
        return this.k.c(s37Var, o17Var, j);
    }

    @Override // bad, ph0
    public final xxb h() {
        return new dm6(((lp6) this.k).o, (byte) 0);
    }

    @Override // bad, ph0
    public final boolean j() {
        return false;
    }

    @Override // ph0
    public final void o(ux6 ux6Var) {
        this.k.o(ux6Var);
        s37 s37Var = (s37) this.m.remove(ux6Var);
        if (s37Var != null) {
            this.l.remove(s37Var);
        }
    }

    @Override // bad
    public final s37 z(s37 s37Var) {
        return s37Var;
    }
}
